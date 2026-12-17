/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.hirty.HirTy;

import org.jspecify.annotations.Nullable;

public record Impl(
        Generics generics,
        @Nullable TraitImplHeader ofTrait,
        HirTy selfTy,
        ImplItem[] items) {
}
