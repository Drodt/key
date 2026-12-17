/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface BoundVarIndexKind {
    /// A De Bruijn index.
    record Bound(int idx) implements BoundVarIndexKind {
    }

    record Canonical() implements BoundVarIndexKind {
    }

    class Adapter extends HirAdapter<BoundVarIndexKind> {
        @Override
        public @Nullable Class<? extends BoundVarIndexKind> getType(String tag) {
            return switch (tag) {
                case "Bound" -> Bound.class;
                case "Canonical" -> Canonical.class;
                default -> null;
            };
        }
    }
}
