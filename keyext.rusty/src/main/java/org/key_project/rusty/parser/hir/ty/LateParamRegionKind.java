/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface LateParamRegionKind {
    record Anon(int index) implements LateParamRegionKind {
    }

    record NamedAnon(int index, String name) implements LateParamRegionKind {
    }

    record Named(DefId defId) implements LateParamRegionKind {
    }

    record ClosureEnv() implements LateParamRegionKind {
    }

    class Adapter extends HirAdapter<LateParamRegionKind> {
        @Override
        public @Nullable Class<? extends LateParamRegionKind> getType(String tag) {
            return switch (tag) {
                case "Anon" -> Anon.class;
                case "NamedAnon" -> NamedAnon.class;
                case "Named" -> Named.class;
                case "ClosureEnv" -> ClosureEnv.class;
                default -> null;
            };
        }
    }
}
