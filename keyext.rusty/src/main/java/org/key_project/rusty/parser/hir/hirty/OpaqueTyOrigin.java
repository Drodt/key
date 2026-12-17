/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.hirty;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.LocalDefId;

import org.jspecify.annotations.Nullable;

public sealed interface OpaqueTyOrigin {
    /// `-> impl Trait`
    record FnReturn(LocalDefId parent, @Nullable RpitContext inTraitOrImpl)
            implements OpaqueTyOrigin {
    }

    /// `async fn`
    record AsyncFn(LocalDefId parent, @Nullable RpitContext inTraitOrImpl)
            implements OpaqueTyOrigin {
    }

    /// `type Foo = impl Trait;`
    record TyAlias(LocalDefId parent, boolean inAssocTy) implements OpaqueTyOrigin {
    }

    class Adapter extends HirAdapter<OpaqueTyOrigin> {
        @Override
        public @Nullable Class<? extends OpaqueTyOrigin> getType(String tag) {
            return switch (tag) {
                case "FnReturn" -> FnReturn.class;
                case "AsyncFn" -> AsyncFn.class;
                case "TyAlias" -> TyAlias.class;
                default -> null;
            };
        }
    }
}
