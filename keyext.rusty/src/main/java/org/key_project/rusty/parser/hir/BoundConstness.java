/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.jspecify.annotations.Nullable;

public sealed interface BoundConstness {
    /// `Type: Trait`
    record Never() implements BoundConstness {
    }

    /// `Type: const Trait`
    record Always(Span span) implements BoundConstness {
    }

    /// `Type: [const] Trait`
    record Maybe(Span span) implements BoundConstness {
    }

    class Adapter extends HirAdapter<BoundConstness> {
        @Override
        public @Nullable Class<? extends BoundConstness> getType(String tag) {
            return switch (tag) {
                case "Never" -> Never.class;
                case "Always" -> Always.class;
                case "Maybe" -> Maybe.class;
                default -> null;
            };
        }
    }
}
