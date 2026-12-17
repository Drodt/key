/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;

/**
 * Serde serializes the newtype variants {@code Bound(WhereBoundPredicate)} and
 * {@code Region(WhereRegionPredicate)} with the predicate's fields inlined next to the tag, so
 * the predicate records themselves implement this interface.
 */
public sealed interface WherePredicateKind permits WhereBoundPredicate, WhereRegionPredicate {
    class Adapter extends HirAdapter<WherePredicateKind> {
        @Override
        public @Nullable Class<? extends WherePredicateKind> getType(String tag) {
            return switch (tag) {
                case "Bound" -> WhereBoundPredicate.class;
                case "Region" -> WhereRegionPredicate.class;
                default -> null;
            };
        }
    }
}
