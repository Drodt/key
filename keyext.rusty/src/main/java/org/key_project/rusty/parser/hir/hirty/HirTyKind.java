/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.hirty;

import org.key_project.rusty.parser.hir.ConstArg;
import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.Lifetime;
import org.key_project.rusty.parser.hir.QPath;

import org.jspecify.annotations.Nullable;

public sealed interface HirTyKind {
    record Slice(HirTy ty) implements HirTyKind {
    }

    record Array(HirTy ty, ConstArg len) implements HirTyKind {
    }

    record Ptr(HirTy ty, boolean mut) implements HirTyKind {
    }

    record Ref(Lifetime lifetime, HirTy ty, boolean mut) implements HirTyKind {
    }

    record FnPtr(FnPtrHirTy ty) implements HirTyKind {
    }

    record Never() implements HirTyKind {
    }

    record Tup(HirTy[] tys) implements HirTyKind {
    }

    record Path(QPath path) implements HirTyKind {
    }

    /// An opaque type, i.e., `impl Trait`.
    record OpaqueDef(OpaqueTy ty) implements HirTyKind {
    }

    record Infer() implements HirTyKind {
    }

    // TraitObject?

    class Adapter extends HirAdapter<HirTyKind> {
        @Override
        public @Nullable Class<? extends HirTyKind> getType(String tag) {
            return switch (tag) {
                case "Slice" -> Slice.class;
                case "Array" -> Array.class;
                case "Ptr" -> Ptr.class;
                case "Ref" -> Ref.class;
                case "FnPtr" -> FnPtr.class;
                case "Never" -> Never.class;
                case "Tup" -> Tup.class;
                case "Path" -> Path.class;
                case "OpaqueDef" -> OpaqueDef.class;
                case "Infer" -> Infer.class;
                default -> null;
            };
        }
    }
}
