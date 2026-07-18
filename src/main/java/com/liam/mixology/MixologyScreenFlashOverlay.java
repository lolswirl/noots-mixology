package com.liam.mixology;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.Client;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

/**
 * Short full-screen attention flash: a pulsing tint with a steady message,
 * used for digweed spawns and the digweed target order appearing.
 */
@Singleton
public class MixologyScreenFlashOverlay extends Overlay
{
	private static final long PULSE_MS = 300;
	private static final int TINT_ALPHA = 50;

	private final Client client;
	private final MixologyState state;
	private final MixologyConfig config;

	@Inject
	private MixologyScreenFlashOverlay(Client client, MixologyState state, MixologyConfig config)
	{
		this.client = client;
		this.state = state;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ALWAYS_ON_TOP);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		long now = System.currentTimeMillis();
		if (!state.isInLab() || now >= state.getScreenFlashUntilMs())
		{
			return null;
		}
		Color color = state.getScreenFlashColor();
		if ((now / PULSE_MS) % 2 == 0)
		{
			graphics.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), TINT_ALPHA));
			graphics.fillRect(0, 0, client.getCanvasWidth(), client.getCanvasHeight());
		}
		String text = state.getScreenFlashText();
		if (text != null && !text.isEmpty())
		{
			float size = 26f * config.overlayScale() / 100f;
			graphics.setFont(graphics.getFont().deriveFont(Font.BOLD, size));
			FontMetrics fm = graphics.getFontMetrics();
			int x = (client.getCanvasWidth() - fm.stringWidth(text)) / 2;
			int y = client.getCanvasHeight() / 4;
			graphics.setColor(Color.BLACK);
			graphics.drawString(text, x + 2, y + 2);
			graphics.setColor(color);
			graphics.drawString(text, x, y);
		}
		return null;
	}
}
