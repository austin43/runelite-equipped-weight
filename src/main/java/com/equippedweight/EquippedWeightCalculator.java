package com.equippedweight;

import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.Item;
import net.runelite.api.ItemContainer;
import net.runelite.client.game.ItemManager;
import net.runelite.client.game.ItemStats;

/**
 * Sums {@link ItemManager} weights for any {@link ItemContainer}.
 * Pass {@code client.getItemContainer(InventoryID.WORN)} for equipped weight.
 */
@Singleton
class EquippedWeightCalculator
{
	private final ItemManager itemManager;

	@Inject
	EquippedWeightCalculator(ItemManager itemManager)
	{
		this.itemManager = itemManager;
	}

	double of(ItemContainer container)
	{
		if (container == null)
		{
			return 0;
		}

		double total = 0;
		for (Item item : container.getItems())
		{
			total += weightOf(item);
		}
		return total;
	}

	double weightOf(Item item)
	{
		if (item == null || item.getId() < 0 || item.getQuantity() <= 0)
		{
			return 0;
		}

		ItemStats stats = itemManager.getItemStats(item.getId());
		return stats == null ? 0 : stats.getWeight() * item.getQuantity();
	}
}
