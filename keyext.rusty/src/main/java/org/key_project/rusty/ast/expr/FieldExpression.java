/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.ast.expr;

import org.key_project.logic.SyntaxElement;
import org.key_project.rusty.Services;
import org.key_project.rusty.ast.abstraction.Struct;
import org.key_project.rusty.ast.abstraction.TupleType;
import org.key_project.rusty.ast.abstraction.Type;
import org.key_project.rusty.ast.visitor.Visitor;

import org.jspecify.annotations.NonNull;

public record FieldExpression(Expr base, IFieldIdentifier field) implements Expr {
    @Override
    public void visit(Visitor v) {
        v.performActionOnFieldExpression(this);
    }

    @Override
    public @NonNull SyntaxElement getChild(int n) {
        if (n == 0) {
            return base;
        }
        if (n == 1) {
            return field;
        }
        throw new IndexOutOfBoundsException("FieldExpression has less than " + n + " children");
    }

    @Override
    public int getChildCount() {
        return 2;
    }

    @Override
    public @NonNull String toString() {
        return base + "." + field;
    }

    @Override
    public Type type(Services services) {
        var baseTy = base.type(services);
        if (baseTy instanceof TupleType tt) {
            var idx = Integer.parseInt(field.name().toString());
            return tt.getTypes().get(idx);
        }
        if (field instanceof FieldIdentifier fi) {
            return fi.field().type();
        }
        if (baseTy instanceof Struct s) {
            for (var f : s.fields()) {
                if (f.name().equals(field.name())) {
                    return f.type();
                }
            }
        }
        throw new UnsupportedOperationException("Type of field expr");
    }
}
