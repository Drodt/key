/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.expr;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.Span;

import org.jspecify.annotations.Nullable;

public sealed interface StructTailExpr {
    record None() implements StructTailExpr {
    }

    record Base(Expr base) implements StructTailExpr {
    }

    record DefaultFields(Span span) implements StructTailExpr {
    }

    record NoneWithError() implements StructTailExpr {
    }

    class Adapter extends HirAdapter<StructTailExpr> {
        @Override
        public @Nullable Class<? extends StructTailExpr> getType(String tag) {
            return switch (tag) {
                case "None" -> None.class;
                case "Base" -> Base.class;
                case "DefaultFields" -> DefaultFields.class;
                case "NoneWithError" -> NoneWithError.class;
                default -> null;
            };
        }
    }
}
