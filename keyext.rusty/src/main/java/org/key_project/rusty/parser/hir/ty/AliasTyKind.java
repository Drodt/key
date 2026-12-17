/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public sealed interface AliasTyKind {
    DefId defId();

    record Projection(DefId defId) implements AliasTyKind {
    }

    record Inherent(DefId defId) implements AliasTyKind {
    }

    record Opaque(DefId defId) implements AliasTyKind {
    }

    record Free(DefId defId) implements AliasTyKind {
    }

    class Adapter extends HirAdapter<AliasTyKind> {
        @Override
        public @Nullable Class<? extends AliasTyKind> getType(String tag) {
            return switch (tag) {
                case "Projection" -> Projection.class;
                case "Inherent" -> Inherent.class;
                case "Opaque" -> Opaque.class;
                case "Free" -> Free.class;
                default -> null;
            };
        }
    }
}
