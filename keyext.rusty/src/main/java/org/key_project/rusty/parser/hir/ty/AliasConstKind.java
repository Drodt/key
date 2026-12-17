/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface AliasConstKind {
    DefId defId();

    record Projection(DefId defId) implements AliasConstKind {
    }

    record InherentSelf(DefId defId) implements AliasConstKind {
    }

    record InherentImpl(DefId defId) implements AliasConstKind {
    }

    record Free(DefId defId) implements AliasConstKind {
    }

    record Anon(DefId defId) implements AliasConstKind {
    }

    class Adapter extends HirAdapter<AliasConstKind> {
        @Override
        public @Nullable Class<? extends AliasConstKind> getType(String tag) {
            return switch (tag) {
                case "Projection" -> Projection.class;
                case "InherentSelf" -> InherentSelf.class;
                case "InherentImpl" -> InherentImpl.class;
                case "Free" -> Free.class;
                case "Anon" -> Anon.class;
                default -> null;
            };
        }
    }
}
