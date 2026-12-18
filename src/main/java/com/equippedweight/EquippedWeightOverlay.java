package com.equippedweight;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.MenuAction;
import net.runelite.api.gameval.InventoryID;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.util.QuantityFormatter;

class EquippedWeightOverlay extends OverlayPanel
{
	private final Client client;
	private final EquippedWeightConfig config;
	private final EquippedWeightCalculator calculator;

	@Inject
	EquippedWeightOverlay(EquippedWeightPlugin plugin, Client client, EquippedWeightConfig config,
		EquippedWeightCalculator calculator)
	{
		super(plugin);
		this.client = client;
		this.config = config;
		this.calculator = calculator;
		setPosition(OverlayPosition.TOP_LEFT);
		setPriority(PRIORITY_LOW);
		addMenuEntry(MenuAction.RUNELITE_OVERLAY_CONFIG, OverlayManager.OPTION_CONFIGURE, "Equipped weight overlay");
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			return null;
		}

		final double kg = calculator.of(client.getItemContainer(InventoryID.WORN));
		panelComponent.getChildren().add(LineComponent.builder()
			.left("Equipped")
			.right(format(kg))
			.rightColor(kg < 0 ? Color.GREEN : Color.WHITE)
			.build());

		return super.render(graphics);
	}

	private String format(double kg)
	{
		if (config.exactWeight())
		{
			return QuantityFormatter.formatNumber(kg) + " kg";
		}

		return (long) Math.floor(kg) + " kg";
	}
}
