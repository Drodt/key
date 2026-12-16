/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.ast.expr;

import org.key_project.logic.SyntaxElement;
import org.key_project.rusty.Services;
import org.key_project.rusty.ast.PathSegment;
import org.key_project.rusty.ast.abstraction.Type;
import org.key_project.rusty.ast.ty.RustType;
import org.key_project.rusty.ast.visitor.Visitor;

import org.jspecify.annotations.NonNull;

public class TypeRelative implements Expr {
    private final RustType rustType;
    private final PathSegment pathSegment;
    private final Type type;

    public TypeRelative(RustType ty, PathSegment seg, Type type) {
        rustType = ty;
        pathSegment = seg;
        this.type = type;
    }

    public RustType rustType() {
        return rustType;
    }

    public PathSegment segment() {
        return pathSegment;
    }

    @Override
    public Type type(Services services) {
        return type;
    }

    @Override
    public void visit(Visitor v) { v.performActionOnTypeRelative(this); }

    @Override
    public @NonNull SyntaxElement getChild(int n) {
        if (n == 0)
            return rustType;
        if (n == 1)
            return pathSegment;
        throw new IndexOutOfBoundsException("TypeRelative only has two children");
    }

    @Override
    public int getChildCount() {
        return 2;
    }
}
