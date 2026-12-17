/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.hirty.HirTy;
import org.key_project.rusty.parser.hir.ty.TyGenerics;
import org.key_project.rusty.speclang.spec.SpecCase;

import org.jspecify.annotations.Nullable;

public interface ImplItemKind {
    record Fn(FnSig sig, Body body, SpecCase[] specCases, @Nullable TyGenerics tyGenerics)
            implements ImplItemKind {
    }

    record Const(HirTy ty, ConstItemRhs rhs) implements ImplItemKind {
    }

    record Type(HirTy ty) implements ImplItemKind {
    }

    class Adapter extends HirAdapter<ImplItemKind> {

        @Override
        public @Nullable Class<? extends ImplItemKind> getType(String tag) {
            return switch (tag) {
                case "Fn" -> Fn.class;
                case "Const" -> Const.class;
                case "Type" -> Type.class;
                default -> null;
            };
        }

    }

}
