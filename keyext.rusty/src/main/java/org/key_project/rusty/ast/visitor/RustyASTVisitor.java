/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.ast.visitor;

import org.key_project.logic.op.sv.SchemaVariable;
import org.key_project.rusty.Services;
import org.key_project.rusty.ast.*;
import org.key_project.rusty.ast.expr.*;
import org.key_project.rusty.ast.pat.*;
import org.key_project.rusty.ast.stmt.EmptyStatement;
import org.key_project.rusty.ast.stmt.ExpressionStatement;
import org.key_project.rusty.ast.stmt.LetStatement;
import org.key_project.rusty.ast.ty.*;
import org.key_project.rusty.logic.op.ProgramFunction;
import org.key_project.rusty.logic.op.ProgramVariable;
import org.key_project.rusty.logic.op.sv.ProgramSV;
import org.key_project.rusty.rule.metaconstruct.ProgramTransformer;
import org.key_project.rusty.speclang.LoopSpecification;

/// Extends the RustyASTWalker to use the visitor mechanism. The methods inherited by the Visitor
/// interface are all implemented that they call the method
/// <code> doDefaultAction(ProgramElement) </code>.
public abstract class RustyASTVisitor extends RustyASTWalker implements Visitor {
    protected final Services services;

    /// create the RustyASTVisitor
    ///
    /// @param root the ProgramElement where to begin
    /// @param services the Services object
    protected RustyASTVisitor(RustyProgramElement root, Services services) {
        super(root);
        this.services = services;
    }

    @Override
    protected void walk(RustyProgramElement node) {
        super.walk(node);
        if (node instanceof InfiniteLoopExpression le && services != null) {
            var li = services.getSpecificationRepository().getLoopSpec(le);
            if (li != null) {
                performActionOnLoopInvariant(li);
            }
        }
    }

    /// the action that is performed just before leaving the node the last time
    @Override
    protected void doAction(RustyProgramElement node) {
        node.visit(this);
    }

    /// the action that is performed just before leaving the node the last time
    ///
    /// @param node the node described above
    protected abstract void doDefaultAction(RustyProgramElement node);

    @Override
    public void performActionOnAssignmentExpression(AssignmentExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBlockExpression(BlockExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnGhostBlockExpression(GhostBlockExpression x) {
        doDefaultAction(x);
    }


    @Override
    public void performActionOnBooleanLiteralExpression(BooleanLiteralExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnContextBlockExpression(ContextBlockExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnIntegerLiteralExpression(IntegerLiteralExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnProgramVariable(ProgramVariable x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnSchemaVariable(SchemaVariable x) {
        doDefaultAction((ProgramSV) x);
    }

    @Override
    public void performActionOnEmptyStatement(EmptyStatement x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBorrowExpression(BorrowExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBreakExpression(BreakExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnCallExpression(CallExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnClosureExpression(ClosureExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnCompoundAssignmentExpression(CompoundAssignmentExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnContinueExpression(ContinueExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnDereferenceExpression(DereferenceExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnEnumeratedArrayExpression(ArrayExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnFieldExpression(FieldExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnStructExpression(StructExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnIndexExpression(IndexExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnMethodCall(MethodCallExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPathInExpression(PathInExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnRepeatedArrayExpression(RepeatExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnReturnExpression(ReturnExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnTupleExpression(TupleExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnTypeCastExpression(TypeCastExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnIfExpression(IfExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnInfiniteLoop(InfiniteLoopExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnMatchArm(MatchArm x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnMatchExpression(MatchExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnExpressionStatement(ExpressionStatement x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPrimitiveRustType(PrimitiveRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnSchemaRustType(SchemaRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLetStatement(LetStatement x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnIdentPattern(IdentPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnSchemaVarPattern(SchemaVarPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLiteralPattern(LiteralPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnAltPattern(AltPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnWildCardPattern(WildCardPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnRangepattern(RangePattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnReferenceRustType(ReferenceRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBinaryExpression(BinaryExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBinaryOperator(BinaryExpression.Operator x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnUnaryExpression(UnaryExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnUnaryOperator(UnaryExpression.Operator x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnBindingPattern(BindingPattern x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLetExpression(LetExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnTypeOf(TypeOf x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnProgramFunction(ProgramFunction x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnFunctionBodyExpression(FunctionBodyExpression x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnFunctionFrame(FunctionFrame x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLoopInvariant(LoopSpecification x) {

    }

    @Override
    public void performActionOnProgramMetaConstruct(ProgramTransformer x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLoopScope(LoopScope x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnSortRustType(SortRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnLitPatExpr(LitPatExpr x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnEmptyPanic(EmptyPanic x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnArrayRustType(ArrayRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnNeverRustType(NeverRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPtrRustType(PtrRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnSliceRustType(SliceRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnIdentifier(Identifier x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnInferHirTy(InferHirTy x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnFieldIdentifier(FieldIdentifier x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnTupleRustType(TupleRustType x) {
        doDefaultAction(x);
    }

    @Override
    public <R> void performActionOnPath(Path<R> x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPathExpr(PathExpr x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnResDef(ResDef x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnVariantConstructor(VariantConstructor x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnGenericVariantConstructor(GenericVariantConstructor x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPathSegment(PathSegment x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPathRustType(PathRustType x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnPanicFrame(PanicFrame x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnGhostRustType(GhostRustType x) {
        doDefaultAction(x);
    }

    public void performActionOnSnapshotExpression(SnapshotExpression x) { doDefaultAction(x); }

    @Override
    public void performActionOnStructDef(StructDef x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnEnumDef(EnumDef x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnConstDef(ConstDef x) {
        doDefaultAction(x);
    }

    @Override
    public void performActionOnTypeRelative(TypeRelative x) { doDefaultAction(x); }
}
