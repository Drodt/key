/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.ast.fn;

import org.key_project.logic.Name;
import org.key_project.rusty.ast.ImplItem;
import org.key_project.rusty.ast.expr.BlockExpression;
import org.key_project.rusty.ast.ty.RustType;
import org.key_project.rusty.parser.hir.TraitRef;
import org.key_project.rusty.parser.hir.item.Generics;
import org.key_project.rusty.parser.hir.item.ImplicitSelfKind;
import org.key_project.util.collection.ImmutableList;

import org.checkerframework.checker.nullness.qual.Nullable;

public class ImplFunction extends Function implements ImplItem {
    private Generics implGenerics;
    private RustType selfType;
    private @Nullable TraitRef implTraitRef;

    public ImplFunction(Name name, ImplicitSelfKind selfKind, ImmutableList<FunctionParam> params,
            RustType returnType, BlockExpression body, Generics implGenerics, RustType selfType,
            @Nullable TraitRef implTraitRef) {
        super(name, selfKind, params, returnType, body);

        this.implGenerics = implGenerics;
        this.selfType = selfType;
        this.implTraitRef = implTraitRef;
    }

    public Generics getImplGenerics() {
        return implGenerics;
    }

    public void setImplGenerics(Generics implGenerics) {
        this.implGenerics = implGenerics;
    }

    public RustType getSelfType() {
        return selfType;
    }

    public void setSelfType(RustType selfType) {
        this.selfType = selfType;
    }

    public @Nullable TraitRef getImplTraitRef() {
        return implTraitRef;
    }

    public void setImplTraitRef(@Nullable TraitRef implTraitRef) {
        this.implTraitRef = implTraitRef;
    }
}
