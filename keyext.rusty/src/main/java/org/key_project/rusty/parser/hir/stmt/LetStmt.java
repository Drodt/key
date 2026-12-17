/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.stmt;

import org.key_project.rusty.parser.hir.HirId;
import org.key_project.rusty.parser.hir.Span;
import org.key_project.rusty.parser.hir.expr.Block;
import org.key_project.rusty.parser.hir.expr.Expr;
import org.key_project.rusty.parser.hir.hirty.HirTy;
import org.key_project.rusty.parser.hir.pat.Pat;

import com.google.gson.annotations.SerializedName;
import org.jspecify.annotations.Nullable;

/**
 * @param superSpan span of {@code super} in {@code super let}
 */
public record LetStmt(@SerializedName("super_") @Nullable Span superSpan, Pat pat,
        @Nullable HirTy ty, @Nullable Expr init, @Nullable Block els, HirId hirId, Span span,
        @SerializedName("source") LocalSource src) {
}
