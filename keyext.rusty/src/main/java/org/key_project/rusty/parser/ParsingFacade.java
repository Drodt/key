/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.nio.file.Path;
import java.util.*;

import org.key_project.rusty.proof.io.RuleSource;
import org.key_project.rusty.settings.Configuration;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class ParsingFacade {
    private ParsingFacade() {
    }

    /// Extracts the choice information from the given the parsed files `ctxs`.
    ///
    /// @param ctxs non-null list
    public static @NonNull ChoiceInformation getChoices(@NonNull List<KeYAst.File> ctxs) {
        ChoiceInformation ci = new ChoiceInformation();
        ChoiceFinder finder = new ChoiceFinder(ci);
        ctxs.forEach(it -> it.accept(finder));
        return ci;
    }

    private static KeYRustyParser createParser(CharStream stream) {
        KeYRustyParser p = new KeYRustyParser(new CommonTokenStream(createLexer(stream)));
        // p.removeErrorListeners();
        // p.addErrorListener(p.getErrorReporter());
        return p;
    }

    public static KeYRustyLexer createLexer(Path file) throws IOException {
        return createLexer(CharStreams.fromPath(file));
    }

    public static KeYRustyLexer createLexer(CharStream stream) {
        return new KeYRustyLexer(stream);
    }

    public static KeYAst.File parseFile(URL url) throws IOException {
        long start = System.currentTimeMillis();
        try (BufferedInputStream is = new BufferedInputStream(url.openStream());
                ReadableByteChannel channel = Channels.newChannel(is)) {
            CodePointCharStream stream = CharStreams.fromChannel(channel, Charset.defaultCharset(),
                4096, CodingErrorAction.REPLACE, url.toString(), -1);
            return parseFile(stream);
        } finally {
            long stop = System.currentTimeMillis();
        }
    }

    public static List<KeYAst.File> parseFiles(URL url) throws IOException {
        List<KeYAst.File> ctxs = new LinkedList<>();
        ArrayDeque<URL> queue = new ArrayDeque<>();
        queue.push(url);
        Set<URL> reached = new HashSet<>();

        while (!queue.isEmpty()) {
            url = queue.pop();
            reached.add(url);
            KeYAst.File ctx = parseFile(url);
            ctxs.add(ctx);
            Path path = null;
            try {
                path = Path.of(url.toURI());
            } catch (URISyntaxException e) {
                throw new IOException(e);
            }
            path = path.getParent();
            Collection<RuleSource> includes = ctx.getIncludes(path).getRuleSets();
            for (RuleSource u : includes) {
                if (!reached.contains(u.url())) {
                    queue.push(u.url());
                }
            }
        }
        return ctxs;
    }

    public static KeYAst.File parseFile(Path file) throws IOException {
        return parseFile(CharStreams.fromPath(file));
    }

    public static KeYAst.File parseFile(File file) throws IOException {
        return parseFile(file.toPath());
    }

    public static KeYAst.File parseFile(CharStream stream) {
        KeYRustyParser p = createParser(stream);

        p.getInterpreter().setPredictionMode(PredictionMode.SLL);
        // p.removeErrorListeners();
        // p.setErrorHandler(new BailErrorStrategy());
        KeYRustyParser.FileContext ctx;
        try {
            ctx = p.file();
        } catch (ParseCancellationException ex) {
            stream.seek(0);
            p = createParser(stream);
            // p.setErrorHandler(new BailErrorStrategy());
            ctx = p.file();
            // if (p.getErrorReporter().hasErrors()) {
            // throw ex;
            // }
        }

        // p.getErrorReporter().throwException();
        return new KeYAst.File(ctx);
    }

    public static KeYAst.Term parseExpression(CharStream stream) {
        KeYRustyParser p = createParser(stream);
        KeYRustyParser.TermContext term = p.termEOF().term();
        // p.getErrorReporter().throwException();
        return new KeYAst.Term(term);
    }

    public static KeYAst.Seq parseSequent(CharStream stream) {
        KeYRustyParser p = createParser(stream);
        var seq = new KeYAst.Seq(p.seqEOF().seq());
        // p.getErrorReporter().throwException();
        return seq;
    }

    /// Parses the configuration determined by the given `file`.
    /// A configuration corresponds to the grammar rule `cfile` in the `KeYParser.g4`.
    ///
    /// @param file non-null [Path] object
    /// @return monad that encapsluate the ParserRuleContext
    /// @throws IOException if the file is not found or not readable.
    /// @throws BuildingException if the file is syntactical broken.
    public static KeYAst.ConfigurationFile parseConfigurationFile(Path file) throws IOException {
        return parseConfigurationFile(CharStreams.fromPath(file));
    }

    /// Parses the configuration determined by the given `stream`.
    /// A configuration corresponds to the grammar rule `cfile` in the `KeYParser.g4`.
    ///
    /// @param stream non-null [CharStream] object
    /// @return monad that encapsluate the ParserRuleContext
    /// @throws BuildingException if the file is syntactical broken.
    public static KeYAst.ConfigurationFile parseConfigurationFile(CharStream stream) {
        KeYRustyParser p = createParser(stream);
        var ctx = p.cfile();
        // p.getErrorReporter().throwException();
        return new KeYAst.ConfigurationFile(ctx);
    }

    /// Parses the configuration determined by the given `stream`.
    /// A configuration corresponds to the grammar rule `cfile` in the `KeYParser.g4`.
    ///
    /// @param input non-null [CharStream] object
    /// @return a configuration object with the data deserialize from the given file
    /// @throws BuildingException if the file is syntactical broken.
    public static Configuration readConfigurationFile(CharStream input) {
        return parseConfigurationFile(input).asConfiguration();
    }

    /// @see #readConfigurationFile(CharStream)
    /// @throws IOException if the file is not found or not readable.
    public static Configuration readConfigurationFile(Path file) throws IOException {
        return readConfigurationFile(CharStreams.fromPath(file));
    }

    public static Configuration getConfiguration(KeYRustyParser.TableContext ctx) {
        final var cfg = new ConfigurationBuilder();
        return cfg.visitTable(ctx);
    }

    public static @NonNull String getValueDocumentation(KeYRustyParser.String_valueContext ctx) {
        return ctx.getText().substring(1, ctx.getText().length() - 1).replace("\\\"", "\"")
                .replace("\\\\", "\\");
    }

    public static @Nullable String getValueDocumentation(
            @Nullable TerminalNode docComment) {
        if (docComment == null) {
            return null;
        }
        String value = docComment.getText();
        return value.substring(3, value.length() - 2);// remove leading "/*!" and trailing "*/"
    }
}
