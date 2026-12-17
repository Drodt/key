/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.jspecify.annotations.Nullable;

public sealed interface BoundPolarity {
    /// `Type: Trait`
    record Positive() implements BoundPolarity {
    }

    /// `Type: !Trait`
    record Negative(Span span) implements BoundPolarity {
    }

    /// `Type: ?Trait`
    record Maybe(Span span) implements BoundPolarity {
    }

    class Adapter extends HirAdapter<BoundPolarity> {
        @Override
        public @Nullable Class<? extends BoundPolarity> getType(String tag) {
            return switch (tag) {
                case "Positive" -> Positive.class;
                case "Negative" -> Negative.class;
                case "Maybe" -> Maybe.class;
                default -> null;
            };
        }
    }
}
