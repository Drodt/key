/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.key_project.rusty.parser.hir.expr.*;
import org.key_project.rusty.parser.hir.hirty.HirTyKind;
import org.key_project.rusty.parser.hir.hirty.OpaqueTyOrigin;
import org.key_project.rusty.parser.hir.hirty.PrimHirTy;
import org.key_project.rusty.parser.hir.item.ConstItemRhs;
import org.key_project.rusty.parser.hir.item.FnRetTy;
import org.key_project.rusty.parser.hir.item.ImplItemImplKind;
import org.key_project.rusty.parser.hir.item.ImplItemKind;
import org.key_project.rusty.parser.hir.item.ImplPolarity;
import org.key_project.rusty.parser.hir.item.ItemKind;
import org.key_project.rusty.parser.hir.item.TraitFn;
import org.key_project.rusty.parser.hir.item.TraitItemKind;
import org.key_project.rusty.parser.hir.item.UseTree;
import org.key_project.rusty.parser.hir.item.VariantData;
import org.key_project.rusty.parser.hir.item.WherePredicateKind;
import org.key_project.rusty.parser.hir.pat.ByRef;
import org.key_project.rusty.parser.hir.pat.PatExprKind;
import org.key_project.rusty.parser.hir.pat.PatKind;
import org.key_project.rusty.parser.hir.stmt.LocalSource;
import org.key_project.rusty.parser.hir.stmt.StmtKind;
import org.key_project.rusty.parser.hir.ty.*;
import org.key_project.rusty.speclang.spec.TermKind;
import org.key_project.rusty.speclang.spec.TermStmtKind;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.GsonBuilder;

public record Crate(Mod topMod, HirTyMapping[] types, DefIdAdtMapping[] adts,
        FieldTypes[] fieldTypes, ResolutionMapping[] resolutions) {
    public static Crate parseJSON(String json) {
        var gson =
            new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .registerTypeAdapter(ItemKind.class, new ItemKind.Adapter())
                    .registerTypeAdapter(FnRetTy.class, new FnRetTy.Adapter())
                    .registerTypeAdapter(HirTyKind.class, new HirTyKind.Adapter())
                    .registerTypeAdapter(PrimHirTy.class, new PrimHirTy.Adapter())
                    .registerTypeAdapter(QPath.class, new QPath.Adapter())
                    .registerTypeAdapter(Res.class, new Res.Adapter())
                    .registerTypeAdapter(PatKind.class, new PatKind.Adapter())
                    .registerTypeAdapter(LitKind.class, new LitKind.Adapter())
                    .registerTypeAdapter(LitIntTy.class, new LitIntTy.Adapter())
                    .registerTypeAdapter(BlockCheckMode.class, new BlockCheckMode.Adapter())
                    .registerTypeAdapter(LocalSource.class, new LocalSource.Adapter())
                    .registerTypeAdapter(ExprKind.class, new ExprKind.Adapter())
                    .registerTypeAdapter(ByRef.class, new ByRef.Adapter())
                    .registerTypeAdapter(StmtKind.class, new StmtKind.Adapter())
                    .registerTypeAdapter(DefKind.class, new DefKind.Adapter())
                    .registerTypeAdapter(Ty.class, new Ty.Adapter())
                    .registerTypeAdapter(TermKind.class, new TermKind.Adapter())
                    .registerTypeAdapter(PatExprKind.class, new PatExprKind.Adapter())
                    .registerTypeAdapter(ConstArgKind.class, new ConstArgKind.Adapter())
                    .registerTypeAdapter(TyConst.class, new TyConst.Adapter())
                    .registerTypeAdapter(ValTree.class, new ValTree.Adapter())
                    .registerTypeAdapter(StrStyle.class, new StrStyle.Adapter())
                    .registerTypeAdapter(LitFloatTy.class, new LitFloatTy.Adapter())
                    .registerTypeAdapter(ClosureBinder.class, new ClosureBinder.Adapter())
                    .registerTypeAdapter(YieldSource.class, new YieldSource.Adapter())
                    .registerTypeAdapter(CaptureBy.class, new CaptureBy.Adapter())
                    .registerTypeAdapter(GenericTyArgKind.class, new GenericTyArgKind.Adapter())
                    .registerTypeAdapter(TyGenericParamDefKind.class,
                        new TyGenericParamDefKind.Adapter())
                    .registerTypeAdapter(GenericArg.class, new GenericArg.Adapter())
                    .registerTypeAdapter(UseTree.UseKind.class, new UseTree.UseKind.Adapter())
                    .registerTypeAdapter(ConstExprKind.class, new ConstExprKind.Adapter())
                    .registerTypeAdapter(TermStmtKind.class, new TermStmtKind.Adapter())
                    .registerTypeAdapter(ParamName.class, new ParamName.Adapter())
                    .registerTypeAdapter(GenericParamKind.class, new GenericParamKind.Adapter())
                    .registerTypeAdapter(LifetimeParamKind.class, new LifetimeParamKind.Adapter())
                    .registerTypeAdapter(VariantData.class, new VariantData.Adapter())
                    .registerTypeAdapter(AssocItemConstraintKind.class,
                        new AssocItemConstraintKind.Adapter())
                    .registerTypeAdapter(GenericBound.class, new GenericBound.Adapter())
                    .registerTypeAdapter(PreciseCapturingArg.class,
                        new PreciseCapturingArg.Adapter())
                    .registerTypeAdapter(MatchSource.class, new MatchSource.Adapter())
                    .registerTypeAdapter(StructTailExpr.class, new StructTailExpr.Adapter())
                    .registerTypeAdapter(BoundRegionKind.class, new BoundRegionKind.Adapter())
                    .registerTypeAdapter(BoundVarKind.class, new BoundVarKind.Adapter())
                    .registerTypeAdapter(ExistentialPredicate.class,
                        new ExistentialPredicate.Adapter())
                    .registerTypeAdapter(TyTerm.class, new TyTerm.Adapter())
                    .registerTypeAdapter(ImplItemKind.class, new ImplItemKind.Adapter())
                    .registerTypeAdapter(ImplItemImplKind.class, new ImplItemImplKind.Adapter())
                    .registerTypeAdapter(ConstItemRhs.class, new ConstItemRhs.Adapter())
                    .registerTypeAdapter(TraitItemKind.class, new TraitItemKind.Adapter())
                    .registerTypeAdapter(TraitFn.class, new TraitFn.Adapter())
                    .registerTypeAdapter(Defaultness.class, new Defaultness.Adapter())
                    .registerTypeAdapter(ImplPolarity.class, new ImplPolarity.Adapter())
                    .registerTypeAdapter(WherePredicateKind.class,
                        new WherePredicateKind.Adapter())
                    .registerTypeAdapter(NonMacroAttrKind.class, new NonMacroAttrKind.Adapter())
                    .registerTypeAdapter(BoundConstness.class, new BoundConstness.Adapter())
                    .registerTypeAdapter(BoundPolarity.class, new BoundPolarity.Adapter())
                    .registerTypeAdapter(OpaqueTyOrigin.class, new OpaqueTyOrigin.Adapter())
                    .registerTypeAdapter(Region.class, new Region.Adapter())
                    .registerTypeAdapter(LateParamRegionKind.class,
                        new LateParamRegionKind.Adapter())
                    .registerTypeAdapter(BoundVarIndexKind.class, new BoundVarIndexKind.Adapter())
                    .registerTypeAdapter(BoundTyKind.class, new BoundTyKind.Adapter())
                    .registerTypeAdapter(AliasTyKind.class, new AliasTyKind.Adapter())
                    .registerTypeAdapter(AliasConstKind.class, new AliasConstKind.Adapter())
                    .create();
        return gson.fromJson(json, Crate.class);
    }
}
