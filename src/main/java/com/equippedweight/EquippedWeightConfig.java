package com.equippedweight;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("equippedweight")
public interface EquippedWeightConfig extends Config
{
	@ConfigItem(
		keyName = "exactWeight",
		name = "Exact weight",
		description = "Show fractional kilograms instead of the floored whole-kg value"
	)
	default boolean exactWeight()
	{
		return false;
	}
}
