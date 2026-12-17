/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface Region {
    record EarlyParam(EarlyParamRegion param) implements Region {
    }

    record Bound(BoundVarIndexKind idx, BoundRegion region) implements Region {
    }

    record LateParam(LateParamRegion param) implements Region {
    }

    record Static() implements Region {
    }

    record Var() implements Region {
    }

    record Placeholder(
            org.key_project.rusty.parser.hir.ty.Placeholder<BoundRegion> placeholder)
            implements Region {
    }

    /// The compiler erases the lifetimes of all types inside of bodies.
    record Erased() implements Region {
    }

    record Error() implements Region {
    }

    class Adapter extends HirAdapter<Region> {
        @Override
        public @Nullable Class<? extends Region> getType(String tag) {
            return switch (tag) {
                case "EarlyParam" -> EarlyParam.class;
                case "Bound" -> Bound.class;
                case "LateParam" -> LateParam.class;
                case "Static" -> Static.class;
                case "Var" -> Var.class;
                case "Placeholder" -> Placeholder.class;
                case "Erased" -> Erased.class;
                case "Error" -> Error.class;
                default -> null;
            };
        }
    }
}
