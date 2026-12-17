/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.Ident;
import org.key_project.rusty.parser.hir.Path;

import org.jspecify.annotations.Nullable;

public record UseTree(Path<PerNS> prefix, UseKind kind) {
    public interface UseKind {
        record Single(Ident ident) implements UseKind {
        }
        record Glob() implements UseKind {
        }
        record Nested(NestedUseTree[] items) implements UseKind {
        }

        class Adapter extends HirAdapter<UseKind> {
            @Override
            public @Nullable Class<? extends UseKind> getType(String tag) {
                return switch (tag) {
                    case "Single" -> Single.class;
                    case "Glob" -> Glob.class;
                    case "Nested" -> Nested.class;
                    default -> null;
                };
            }
        }
    }
}
