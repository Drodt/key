/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import java.util.Map;

import org.key_project.rusty.parser.hir.ty.Ty;

/**
 * The resolved types of all fields of one specific ADT type (always a {@link Ty.Adt}), indexed
 * by variant index and then by field index.
 */
public record FieldTypes(Ty ty, Map<Integer, Map<Integer, Ty>> variants) {
}
