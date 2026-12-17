/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.pat;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.HirId;
import org.key_project.rusty.parser.hir.Ident;
import org.key_project.rusty.parser.hir.QPath;
import org.key_project.rusty.parser.hir.Span;

import com.google.gson.annotations.SerializedName;
import org.jspecify.annotations.Nullable;

public sealed interface PatKind
        permits PatField, PatKind.Binding, PatKind.Deref, PatKind.Err, PatKind.Expr,
        PatKind.Guard, PatKind.Missing, PatKind.Never, PatKind.Or, PatKind.Range, PatKind.Ref,
        PatKind.Slice, PatKind.Struct, PatKind.Tuple, PatKind.TupleStruct, PatKind.Wild {
    record Wild() implements PatKind {
    }

    record Missing() implements PatKind {
    }

    record Binding(BindingMode mode, HirId hirId, Ident ident, @Nullable Pat pat)
            implements PatKind {
    }

    /// `rest` is the span of the `..`, if present.
    record Struct(QPath path, PatField[] fields, @Nullable Span rest) implements PatKind {
    }

    record TupleStruct(QPath path, Pat[] pats, int dotDotPos) implements PatKind {
    }

    record Or(Pat[] pats) implements PatKind {
    }

    record Never() implements PatKind {
    }

    record Tuple(Pat[] pats, int dotDotPos) implements PatKind {
    }

    record Deref(Pat pat) implements PatKind {
    }

    record Ref(Pat pat, boolean mut) implements PatKind {
    }

    record Range(@Nullable PatExpr lhs, @Nullable PatExpr rhs, boolean inclusive)
            implements PatKind {
    }

    record Slice(Pat[] start, @Nullable Pat mid, @SerializedName("rest") Pat[] end)
            implements PatKind {
    }

    /// Literals and paths (formerly `PatKind::Lit` and `PatKind::Path`).
    record Expr(PatExpr expr) implements PatKind {
    }

    record Guard(Pat pat, org.key_project.rusty.parser.hir.expr.Expr guard) implements PatKind {
    }

    record Err() implements PatKind {
    }

    class Adapter extends HirAdapter<PatKind> {
        @Override
        public @Nullable Class<? extends PatKind> getType(String tag) {
            return switch (tag) {
                case "Wild" -> Wild.class;
                case "Missing" -> Missing.class;
                case "Binding" -> Binding.class;
                case "Struct" -> Struct.class;
                case "TupleStruct" -> TupleStruct.class;
                case "Or" -> Or.class;
                case "Never" -> Never.class;
                case "Tuple" -> Tuple.class;
                case "Deref" -> Deref.class;
                case "Ref" -> Ref.class;
                case "Range" -> Range.class;
                case "Slice" -> Slice.class;
                case "Expr" -> Expr.class;
                case "Guard" -> Guard.class;
                case "Err" -> Err.class;
                default -> null;
            };
        }
    }
}
