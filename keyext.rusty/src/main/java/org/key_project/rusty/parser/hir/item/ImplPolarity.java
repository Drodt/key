/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.HirAdapter;
import org.key_project.rusty.parser.hir.Span;

import org.jspecify.annotations.Nullable;

public sealed interface ImplPolarity {
    record Positive() implements ImplPolarity {
    }

    record Negative(Span span) implements ImplPolarity {
    }

    class Adapter extends HirAdapter<ImplPolarity> {
        @Override
        public @Nullable Class<? extends ImplPolarity> getType(String tag) {
            return switch (tag) {
                case "Positive" -> Positive.class;
                case "Negative" -> Negative.class;
                default -> null;
            };
        }
    }
}
