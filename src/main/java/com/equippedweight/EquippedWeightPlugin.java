package com.equippedweight;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
	name = "Equipped Weight",
	description = "Shows a small overlay with the weight of currently equipped items",
	tags = {"weight", "equipment", "gear", "agility"}
)
public class EquippedWeightPlugin extends Plugin
{
	@Inject
	private OverlayManager overlayManager;

	@Inject
	private EquippedWeightOverlay overlay;

	@Override
	protected void startUp()
	{
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
	}

	@Provides
	EquippedWeightConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(EquippedWeightConfig.class);
	}
}
