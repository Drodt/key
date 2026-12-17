/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.HirAdapter;

import com.google.gson.annotations.SerializedName;
import org.jspecify.annotations.Nullable;

public sealed interface BoundVarKind {
    record Ty(@SerializedName("kind") BoundTyKind ty) implements BoundVarKind {
    }

    record Region(BoundRegionKind region) implements BoundVarKind {
    }

    record Const() implements BoundVarKind {
    }

    class Adapter extends HirAdapter<BoundVarKind> {
        @Override
        public @Nullable Class<? extends BoundVarKind> getType(String tag) {
            return switch (tag) {
                case "Ty" -> Ty.class;
                case "Region" -> Region.class;
                case "Const" -> Const.class;
                default -> null;
            };
        }
    }
}
