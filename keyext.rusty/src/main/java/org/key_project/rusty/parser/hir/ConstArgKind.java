/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.key_project.rusty.parser.hir.expr.LitKind;

import org.jspecify.annotations.Nullable;

public sealed interface ConstArgKind {
    record Tup(ConstArg[] args) implements ConstArgKind {
    }

    record Path(QPath path) implements ConstArgKind {
    }

    record Anon(AnonConst ac) implements ConstArgKind {
    }

    /// Construction of a struct or struct variant.
    record Struct(QPath path, ConstArgExprField[] fields) implements ConstArgKind {
    }

    /// Call of a tuple constructor.
    record TupleCall(QPath path, ConstArg[] args) implements ConstArgKind {
    }

    record Array(ConstArgArrayExpr array) implements ConstArgKind {
    }

    record Error() implements ConstArgKind {
    }

    record Infer() implements ConstArgKind {
    }

    record Literal(LitKind lit, boolean negated) implements ConstArgKind {
    }

    class Adapter extends HirAdapter<ConstArgKind> {
        @Override
        public @Nullable Class<? extends ConstArgKind> getType(String tag) {
            return switch (tag) {
                case "Tup" -> Tup.class;
                case "Path" -> Path.class;
                case "Anon" -> Anon.class;
                case "Struct" -> Struct.class;
                case "TupleCall" -> TupleCall.class;
                case "Array" -> Array.class;
                case "Error" -> Error.class;
                case "Infer" -> Infer.class;
                case "Literal" -> Literal.class;
                default -> null;
            };
        }
    }
}
