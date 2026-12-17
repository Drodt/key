/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface TyConst {
    record Param(ParamConst pc) implements TyConst {
    }

    record Infer() implements TyConst {
    }

    record Bound(BoundVarIndexKind idx, int boundVar) implements TyConst {
    }

    record Placholder() implements TyConst {
    }

    record Alias(boolean isRigid, AliasConst ac) implements TyConst {
    }

    record ValueConst(Value value) implements TyConst {
    }

    record Error() implements TyConst {
    }

    record Expr(ConstExpr expr) implements TyConst {
    }

    class Adapter extends HirAdapter<TyConst> {
        @Override
        public @Nullable Class<? extends TyConst> getType(String tag) {
            return switch (tag) {
                case "Param" -> Param.class;
                case "Infer" -> Infer.class;
                case "Bound" -> Bound.class;
                case "Placeholder" -> Placholder.class;
                case "Alias" -> Alias.class;
                case "Value" -> ValueConst.class;
                case "Error" -> Error.class;
                case "Expr" -> Expr.class;
                default -> null;
            };
        }
    }
}
