/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.jspecify.annotations.Nullable;

public sealed interface NonMacroAttrKind {
    record Builtin(String name) implements NonMacroAttrKind {
    }

    record Tool() implements NonMacroAttrKind {
    }

    record DeriveHelper() implements NonMacroAttrKind {
    }

    record DeriveHelperCompat() implements NonMacroAttrKind {
    }

    class Adapter extends HirAdapter<NonMacroAttrKind> {
        @Override
        public @Nullable Class<? extends NonMacroAttrKind> getType(String tag) {
            return switch (tag) {
                case "Builtin" -> Builtin.class;
                case "Tool" -> Tool.class;
                case "DeriveHelper" -> DeriveHelper.class;
                case "DeriveHelperCompat" -> DeriveHelperCompat.class;
                default -> null;
            };
        }
    }
}
