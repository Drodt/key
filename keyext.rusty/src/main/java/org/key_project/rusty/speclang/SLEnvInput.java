/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.speclang;

import java.nio.file.Path;
import java.util.List;

import org.key_project.rusty.proof.init.Profile;
import org.key_project.rusty.proof.init.ProofInputException;
import org.key_project.rusty.proof.io.AbstractEnvInput;
import org.key_project.util.collection.ImmutableSet;

import org.jspecify.annotations.Nullable;

public final class SLEnvInput extends AbstractEnvInput {
    // -------------------------------------------------------------------------
    // constructors
    // -------------------------------------------------------------------------

    public SLEnvInput(Path rustPath, Profile profile,
            List<Path> includes) {
        super(getLanguage() + " specifications", rustPath, profile,
            includes);
    }

    // -------------------------------------------------------------------------
    // public interface
    // -------------------------------------------------------------------------

    @Override
    public @Nullable ImmutableSet<String> read() throws ProofInputException {
        if (initConfig == null) {
            throw new IllegalStateException("InitConfig not set.");
        }

        // TODO
        // return createSpecs(new JMLSpecExtractor(initConfig.getServices()));
        return null;
    }

    // -------------------------------------------------------------------------
    // internal methods
    // -------------------------------------------------------------------------

    public static String getLanguage() {
        return "no";
        /*
         * GeneralSettings gs = ProofIndependentSettings.DEFAULT_INSTANCE.getGeneralSettings();
         * if (gs.isUseJML()) {
         * return "JML";
         * } else {
         * return "no";
         * }
         */
    }

    @Override
    public Path getInitialFile() {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
}
