/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.Defaultness;
import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.Span;

import org.jspecify.annotations.Nullable;

public interface ImplItemImplKind {
    record Inherent(Span visSpan) implements ImplItemImplKind {
    }
    record Trait(Defaultness defaultness,
            /* Item in the trait that this item implements. */
            @Nullable DefId traitItemDefId) implements ImplItemImplKind {
    }

    class Adapter extends HirAdapter<ImplItemImplKind> {
        @Override
        public @Nullable Class<? extends ImplItemImplKind> getType(String tag) {
            return switch (tag) {
                case "Inherent" -> Inherent.class;
                case "Trait" -> Trait.class;
                default -> null;
            };
        }
    }
}
