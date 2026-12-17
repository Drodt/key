/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.stmt;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface LocalSource {
    record Normal() implements LocalSource {
    }

    record AsyncFn() implements LocalSource {
    }

    record AwaitDesugar() implements LocalSource {
    }

    record AssignDesugar() implements LocalSource {
    }

    record Contract() implements LocalSource {
    }

    class Adapter extends HirAdapter<LocalSource> {
        @Override
        public @Nullable Class<? extends LocalSource> getType(String tag) {
            return switch (tag) {
                case "Normal" -> Normal.class;
                case "AsyncFn" -> AsyncFn.class;
                case "AwaitDesugar" -> AwaitDesugar.class;
                case "AssignDesugar" -> AssignDesugar.class;
                case "Contract" -> Contract.class;
                default -> null;
            };
        }
    }
}
