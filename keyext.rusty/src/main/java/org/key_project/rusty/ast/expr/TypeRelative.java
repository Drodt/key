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

    public TypeRelative(RustType ty, PathSegment seg) {
        rustType = ty;
        pathSegment = seg;
    }

    public RustType rustType() {
        return rustType;
    }

    public PathSegment segment() {
        return pathSegment;
    }

    @Override
    public Type type(Services services) {
        return null;
    }

    @Override
    public void visit(Visitor v) { v.performActionOnTypeRelative(this); }

    @Override
    public @NonNull SyntaxElement getChild(int n) {
        throw new IndexOutOfBoundsException("Operator has no children");
    }

    @Override
    public int getChildCount() {
        return 0;
    }
}
