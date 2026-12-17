/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir;

import org.key_project.rusty.parser.hir.hirty.PrimHirTy;

import com.google.gson.annotations.SerializedName;
import org.jspecify.annotations.Nullable;

public sealed interface Res {
    record DefRes(Def def) implements Res {
    }

    record PrimTy(PrimHirTy ty) implements Res {
    }

    record SelfTyParam(@SerializedName("trait_") DefId trait) implements Res {
    }

    record SelfTyAlias(DefId aliasTo, boolean isTraitImpl) implements Res {
    }

    record SelfCtor(DefId defId) implements Res {
    }

    record Local(HirId id) implements Res {
    }

    record ToolMod() implements Res {
    }

    record OpenMod(String name) implements Res {
    }

    record NonMacroAttr(NonMacroAttrKind kind) implements Res {
    }

    record Err() implements Res {
    }

    class Adapter extends HirAdapter<Res> {
        @Override
        public @Nullable Class<? extends Res> getType(String tag) {
            return switch (tag) {
                case "Def" -> DefRes.class;
                case "PrimTy" -> PrimTy.class;
                case "SelfTyParam" -> SelfTyParam.class;
                case "SelfTyAlias" -> SelfTyAlias.class;
                case "SelfCtor" -> SelfCtor.class;
                case "Local" -> Local.class;
                case "ToolMod" -> ToolMod.class;
                case "OpenMod" -> OpenMod.class;
                case "NonMacroAttr" -> NonMacroAttr.class;
                case "Err" -> Err.class;
                default -> null;
            };
        }
    }
}
