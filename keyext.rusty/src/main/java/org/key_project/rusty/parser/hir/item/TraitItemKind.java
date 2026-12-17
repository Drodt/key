/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.GenericBound;
import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.hirty.HirTy;
import org.key_project.rusty.parser.hir.ty.TyGenerics;
import org.key_project.rusty.speclang.spec.SpecCase;

import org.jspecify.annotations.Nullable;

public interface TraitItemKind {
    record Const(HirTy ty, @Nullable ConstItemRhs rhs) implements TraitItemKind {
    }
    record Fn(FnSig sig, TraitFn traitFn, SpecCase[] specCases, @Nullable TyGenerics tyGenerics)
            implements TraitItemKind {
    }
    record Type(GenericBound[] bounds, @Nullable HirTy ty) implements TraitItemKind {
    }

    class Adapter extends HirAdapter<TraitItemKind> {
        @Override
        public @Nullable Class<? extends TraitItemKind> getType(String tag) {
            return switch (tag) {
                case "Const" -> Const.class;
                case "Fn" -> Fn.class;
                case "Type" -> Type.class;
                default -> null;
            };
        }
    }
}
