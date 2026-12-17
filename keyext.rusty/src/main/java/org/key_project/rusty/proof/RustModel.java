/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.proof;

import java.nio.file.Path;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.key_project.rusty.proof.init.Includes;

import org.jspecify.annotations.Nullable;

public final class RustModel {
    /// Directory of Rust source files. May be null if the proof doesn't refer to any Rust code.
    private final Path modelDir;
    private final String modelTag;
    private final String descr;
    private final List<Path> includedFiles;
    private final Path initialFile;

    public static final RustModel NO_MODEL = new RustModel();

    public static RustModel create(Path rustPath, Includes includes, Path initialFile) {
        RustModel result = null;
        if (rustPath == null) {
            result = NO_MODEL;
        } else {
            result = new RustModel(rustPath, includes, initialFile);
        }
        return result;
    }

    private RustModel() {
        this.modelDir = null;
        this.modelTag = null;
        this.descr = "no model";
        this.includedFiles = null;
        this.initialFile = null;
    }

    private RustModel(Path rustPath, Includes includes, Path initialFile) {
        modelDir = rustPath;
        Date date = new Date();
        modelTag = "KeY_" + date.getTime();
        descr = "model " + modelDir.getFileName() + "@"
            + DateFormat.getTimeInstance(DateFormat.MEDIUM).format(date);
        this.includedFiles = new ArrayList<>(includes.getFiles());
        this.initialFile = initialFile;
    }

    public @Nullable Path getModelDir() {
        return modelDir;
    }

    public String getModelTag() {
        return modelTag;
    }

    public Path getInitialFile() {
        return initialFile;
    }

    public List<Path> getIncludedFiles() {
        return includedFiles;
    }

    public boolean isEmpty() {
        return this == NO_MODEL;
    }

    public String description() {
        return descr;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final var other = (RustModel) o;
        if (getModelTag() == null) {
            return other.getModelTag() == null;
        }
        return getModelTag().equals(other.getModelTag());
    }

    @Override
    public int hashCode() {
        if (getModelTag() == null) {
            return 42;
        } else {
            return getModelTag().hashCode();
        }
    }

    /// Transform the current state into a string with valid declarations inside a KeY file.
    /// In particular, it uses `\programSource` and `\includes`
    /// directive
    /// if necessary.
    public String asKeYString() {
        return (modelDir != null ? "\n\\programSource \"%s\";".formatted(modelDir)
                : "")
                +
                (includedFiles != null && !includedFiles.isEmpty() ? "\n\\include %s;".formatted(
                    includedFiles)
                        : "");
    }
}
