package com.liam.mixology;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.gameval.ItemID;
import net.runelite.api.widgets.WidgetItem;
import net.runelite.client.ui.overlay.WidgetItemOverlay;

/**
 * Flashes the digweed and its target potion in the inventory at the
 * combine-now moment: both are held together, ready to mix.
 */
@Singleton
public class DigweedFlashOverlay extends WidgetItemOverlay
{
	private static final int DIGWEED_ITEM_ID = ItemID.MM_LAB_SPECIAL_HERB;
	private static final long FLASH_PERIOD_MS = 700;

	private final MixologyState state;
	private final MixologyConfig config;

	@Inject
	private DigweedFlashOverlay(MixologyState state, MixologyConfig config)
	{
		this.state = state;
		this.config = config;
		showOnInventory();
	}

	@Override
	public void renderItemOverlay(Graphics2D graphics, int itemId, WidgetItem widgetItem)
	{
		if (!config.flashDigweed() || !state.isInLab()
			|| state.getDigweedTarget() == null || !state.isDigweedComboReady())
		{
			return;
		}
		MixPotion target = state.getDigweedTarget();
		boolean isDigweed = itemId == DIGWEED_ITEM_ID;
		boolean isTargetPotion = itemId == target.getUnfinishedItemId()
			|| itemId == target.getFinishedItemId();
		if (!isDigweed && !isTargetPotion)
		{
			return;
		}

		boolean bright = (System.currentTimeMillis() / FLASH_PERIOD_MS) % 2 == 0;
		Color color = isDigweed
			? (bright ? new Color(255, 220, 60) : new Color(160, 130, 20))
			: (bright ? new Color(0, 220, 90) : new Color(0, 120, 50));
		Rectangle b = widgetItem.getCanvasBounds();
		graphics.setColor(color);
		graphics.drawRect(b.x, b.y, b.width, b.height);
		graphics.drawRect(b.x + 1, b.y + 1, b.width - 2, b.height - 2);
	}
}
