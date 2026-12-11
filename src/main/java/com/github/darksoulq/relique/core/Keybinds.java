package com.github.darksoulq.relique.core;

import com.github.darksoulq.abyssallib.server.registry.DeferredRegistry;
import com.github.darksoulq.relique.Relique;
import com.github.darksoulq.relique.gui.RelicGui;
import io.github.darksoulq.controllify.api.KeyBinding;
import io.github.darksoulq.controllify.api.KeyInputs;
import io.github.darksoulq.controllify.api.Keybind;
import io.github.darksoulq.controllify.api.ModifierState;
import io.github.darksoulq.controllify.core.ControllifyRegistries;

public final class Keybinds {
    public static final DeferredRegistry<Keybind> KEYBINDS = DeferredRegistry.create(ControllifyRegistries.KEYBINDS, Relique.PLUGIN_ID);

    public static final Keybind OPEN_RELICS = KEYBINDS.register("open_relics", id -> new Keybind(
        id,
        "Relique",
        KeyBinding.of(KeyInputs.SWAP_HANDS, ModifierState.SNEAKING, false, 1),
        ctx -> {
            RelicGui.open(ctx.player());
            return true;
        }
    ));
}
