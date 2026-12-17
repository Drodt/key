/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

/**
 * The ways in which a macro can be used. A single macro may support several.
 *
 * @param bang a bang macro {@code foo!()}
 * @param attr an attribute macro {@code #[foo]}
 * @param derive a derive macro {@code #[derive(Foo)]}
 */
public record MacroKinds(boolean bang, boolean attr, boolean derive) {
}
