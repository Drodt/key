/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface BoundTyKind {
    record Anon() implements BoundTyKind {
    }

    record Param(DefId defId) implements BoundTyKind {
    }

    class Adapter extends HirAdapter<BoundTyKind> {
        @Override
        public @Nullable Class<? extends BoundTyKind> getType(String tag) {
            return switch (tag) {
                case "Anon" -> Anon.class;
                case "Param" -> Param.class;
                default -> null;
            };
        }
    }
}
