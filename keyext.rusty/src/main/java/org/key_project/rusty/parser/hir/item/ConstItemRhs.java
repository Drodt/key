/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.ConstArg;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

public interface ConstItemRhs {
    record BodyRhs(Body body) implements ConstItemRhs {
    }
    record Direct(ConstArg arg) implements ConstItemRhs {
    }

    class Adapter extends HirAdapter<ConstItemRhs> {
        @Override
        public @Nullable Class<? extends ConstItemRhs> getType(String tag) {
            return switch (tag) {
                case "Body" -> BodyRhs.class;
                case "Direct" -> Direct.class;
                default -> null;
            };
        }
    }
}
