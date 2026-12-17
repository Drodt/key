/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.jspecify.annotations.Nullable;

public sealed interface Defaultness {
    record Default(boolean hasValue) implements Defaultness {
    }

    record Final() implements Defaultness {
    }

    class Adapter extends HirAdapter<Defaultness> {
        @Override
        public @Nullable Class<? extends Defaultness> getType(String tag) {
            return switch (tag) {
                case "Default" -> Default.class;
                case "Final" -> Final.class;
                default -> null;
            };
        }
    }
}
