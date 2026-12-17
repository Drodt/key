/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.GenericBound;
import org.key_project.rusty.parser.hir.Ident;

public record Trait(boolean constness, boolean isAuto, boolean safety, Ident ident,
        Generics generics, GenericBound[] bounds, TraitItem[] items) implements ItemKind {
}
