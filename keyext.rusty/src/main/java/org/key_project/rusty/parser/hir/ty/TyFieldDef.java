/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.ty;

import org.key_project.rusty.parser.hir.DefId;

/**
 * @param ty the type as declared, i.e., without inserting any generic arguments
 */
public record TyFieldDef(DefId did, String name, Ty ty) {
}
