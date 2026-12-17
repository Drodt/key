/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public interface TraitFn {
    record Required(Param[] params) implements TraitFn {
    }
    record Provided(Body body) implements TraitFn {
    }

    class Adapter extends HirAdapter<TraitFn> {
        @Override
        public @Nullable Class<? extends TraitFn> getType(String tag) {
            return switch (tag) {
                case "Required" -> Required.class;
                case "Provided" -> Provided.class;
                default -> null;
            };
        }
    }
}
