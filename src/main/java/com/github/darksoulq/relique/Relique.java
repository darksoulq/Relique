package com.github.darksoulq.relique;

import com.github.darksoulq.abyssallib.server.command.CommandBus;
import com.github.darksoulq.abyssallib.server.event.EventBus;
import com.github.darksoulq.abyssallib.server.registry.DeferredRegistry;
import com.github.darksoulq.abyssallib.server.scheduler.Clock;
import com.github.darksoulq.abyssallib.server.scheduler.Scheduler;
import com.github.darksoulq.abyssallib.server.translation.internal.ItemPacketModifier;
import com.github.darksoulq.abyssallib.server.util.Integrations;
import com.github.darksoulq.abyssallib.server.util.UpdateChecker;
import com.github.darksoulq.relique.core.*;
import com.github.darksoulq.relique.data.PluginConfig;
import com.github.darksoulq.relique.data.Resources;
import dev.faststats.bukkit.BukkitMetrics;
import dev.faststats.core.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Relique extends JavaPlugin {
    public static final String PLUGIN_ID = "relique";
    public static Relique INSTANCE;
    public static PluginConfig CONFIG;
    public static Scheduler SCHEDULER;

    private final Metrics metrics = BukkitMetrics.factory()
        .token("af06c9aec3be1e546f1f096c99f4de0d")
        .create(this);

    @Override
    public void onEnable() {
        INSTANCE = this;
        CONFIG = new PluginConfig();
        SCHEDULER = new Scheduler(this);

        PluginPermissions.NAMESPACE.apply();
        RelicComponents.COMPONENTS.apply();
        RelicTags.TAGS.apply();
        Items.ITEMS.apply();
        RelicValidators.VALIDATORS.apply();
        RelicPlaceholders.PLACEHOLDERS.apply();
        Integrations.when("Controllify", plugin -> Keybinds.KEYBINDS.apply());
        CommandBus.register(PLUGIN_ID, new InternalCommands());

        ItemPacketModifier.registerModifier(new RelicTooltipModifier());

        RelicLoader.clear();
        RelicLoader.loadResource(this);
        RelicLoader.load();

        SCHEDULER.schedule(Resources::setupAndRegister).after(15L, Clock.TICKS).once();

        if (CONFIG.metrics.get()) metrics.ready();
        new EventBus(this).register(new Events());

        new UpdateChecker(this, "relique", true, "-alpha").check(result -> {
            getLogger().warning("A new update is available: " + result.version().toString());
            getLogger().warning("Download at: " + result.link());
        });
    }
}