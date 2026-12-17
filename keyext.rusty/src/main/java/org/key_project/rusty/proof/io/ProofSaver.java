/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.proof.io;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.key_project.rusty.proof.Proof;

public class ProofSaver extends OutputStreamProofSaver {
    /// Save this proof to a file
    ///
    /// @param file file to save proof in
    /// @param proof the [Proof] to be saved
    /// @throws IOException on any I/O error
    public static void saveToFile(File file, Proof proof) throws IOException {
        ProofSaver saver = new ProofSaver(proof, file.toPath());
        saver.save();
    }

    /// Save this proof to a file whilst omitting all proof steps.
    /// In effect, this only saves the proof obligation.
    ///
    /// @param file file to save proof in
    /// @param proof the [Proof] to be saved
    /// @throws IOException on any I/O error
    public static void saveProofObligationToFile(Path file, Proof proof) throws IOException {
        ProofSaver saver = new ProofSaver(proof, file, false);
        saver.save();
    }


    private final Path file;

    public ProofSaver(Proof proof, String fileName, String internalVersion) {
        this(proof, Paths.get(fileName), internalVersion);
    }

    public ProofSaver(Proof proof, Path file) {
        this(proof, file, "2.13.2 (Rusty)");
    }

    public ProofSaver(Proof proof, Path file, String internalVersion) {
        super(proof, internalVersion);
        this.file = file;
    }

    /// Create a new proof saver.
    ///
    /// @param proof proof to save
    /// @param file file to save proof into
    /// @param saveProofSteps whether to save proof steps (false -> only proof obligation)
    public ProofSaver(Proof proof, Path file, boolean saveProofSteps) {
        this(proof, file, "2.12.3 (Rusty)", saveProofSteps);
    }

    /// Create a new proof saver.
    ///
    /// @param proof proof to save
    /// @param file file to save proof into
    /// @param internalVersion version of KeY to add to the proof log
    /// @param saveProofSteps whether to save proof steps (false -> only proof obligation)
    public ProofSaver(Proof proof, Path file, String internalVersion, boolean saveProofSteps) {
        super(proof, internalVersion, saveProofSteps);
        this.file = file;
    }

    /// Save the proof to file referenced by `file`.
    /// The format in which the proof is stored depends on the class. Thr base class creates a plain
    /// output file. Subclasses may choose to use other formats.
    ///
    /// @param file the file to write to
    /// @throws IOException if I/O fails
    protected void save(Path file) throws IOException {
        save(Files.newOutputStream(file));
    }

    public String save() {
        String errorMsg = null;
        try {
            save(file);
        } catch (IOException ioe) {
            errorMsg = "Could not save \n" + filename() + ".\n";
            errorMsg += ioe.toString();
            // LOGGER.warn("Failed to save ", ioe);
        } catch (NullPointerException npe) {
            errorMsg = "Could not save \n" + filename() + "\n";
            errorMsg += "No proof present?";
            // LOGGER.warn("No proof present? ", npe);
        } catch (RuntimeException e) {
            errorMsg = e.toString();
            // LOGGER.warn("Failed to save ", e);
        }
        // fireProofSaved(new ProofSaverEvent(this, filename(), errorMsg));
        return errorMsg;
    }

    private Path filename() {
        return file.toAbsolutePath();
    }
}
