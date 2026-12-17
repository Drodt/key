/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.builder;

import java.io.File;
import java.net.MalformedURLException;
import java.nio.file.Path;

import org.key_project.rusty.parser.KeYRustyParser;
import org.key_project.rusty.proof.init.Includes;
import org.key_project.rusty.proof.io.RuleSource;
import org.key_project.rusty.proof.io.RuleSourceFactory;
import org.key_project.rusty.util.parsing.BuildingException;
import org.key_project.util.java.StringUtil;

public class IncludeFinder extends AbstractBuilder<Void> {
    private final Path base;
    private final Includes includes = new Includes();
    private boolean ldt = false;

    public IncludeFinder(Path base) {
        this.base = base;
    }

    @Override
    public Void visitOne_include_statement(KeYRustyParser.One_include_statementContext ctx) {
        ldt = ctx.INCLUDELDTS() != null;
        mapOf(ctx.one_include());
        return null;
    }

    @Override
    public Void visitOne_include(KeYRustyParser.One_includeContext ctx) {
        String value = StringUtil.trim(ctx.getText(), "\"'");
        try {
            addInclude(value);
        } catch (MalformedURLException e) {
            throw new BuildingException(ctx, e);
        }
        return null;
    }

    private void addInclude(String filename) throws MalformedURLException {
        RuleSource source;
        if (!filename.endsWith(".key")) {
            filename += ".key";
        }

        filename = filename.replace('/', File.separatorChar); // Not required for Windows, but
        // whatsoever
        filename = filename.replace('\\', File.separatorChar); // Special handling for Linux
        var path = base.resolve(filename).normalize().toAbsolutePath();

        var url = path.toUri().toURL();
        // url = URI.create(path.toString()).toURL();
        source = RuleSourceFactory.initRuleFile(url);
        if (ldt) {
            includes.putLDT(filename, source);
        } else {
            includes.put(filename, source);
        }
    }

    public Includes getIncludes() {
        return includes;
    }
}
