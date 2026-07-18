package com.liam.mixology;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;

/**
 * Ranked current orders with recipe blobs (mox blue / aga green /
 * lye red), the best deposit set marked MAKE, digweed advice, and the
 * aldarium count. Custom-painted for per-component colours.
 */
@Singleton
public class MixologyOverlay extends Overlay
{
	private static final Color BG = new Color(20, 24, 20, 210);
	private static final Color TITLE = new Color(120, 220, 120);
	private static final Color MAKE = new Color(0, 220, 90);
	private static final Color SKIP = new Color(140, 140, 140);
	private static final Color DIGWEED = new Color(255, 220, 60);
	private static final Color TEXT = Color.WHITE;

	private static final Color MOX = new Color(90, 130, 255);
	private static final Color AGA = new Color(60, 200, 80);
	private static final Color LYE = new Color(235, 70, 70);

	private static final int WIDTH = 250;
	private static final int ROW_H = 16;
	private static final int PAD = 6;
	private static final int BLOB = 7;

	private final MixologyState state;
	private final MixologyConfig config;

	@Inject
	private MixologyOverlay(MixologyState state, MixologyConfig config)
	{
		this.state = state;
		this.config = config;
		setPosition(OverlayPosition.TOP_LEFT);
	}

	@Override
	public Dimension render(Graphics2D g)
	{
		if (!config.showOverlay() || !state.isInLab() || state.getOrders().isEmpty())
		{
			return null;
		}
		double s = config.overlayScale() / 100.0;
		int width = (int) (WIDTH * s);
		int rowH = (int) (ROW_H * s);
		int pad = (int) (PAD * s);
		int blob = (int) (BLOB * s);

		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setFont(g.getFont().deriveFont(Font.PLAIN, (float) (12 * s)));
		FontMetrics fm = g.getFontMetrics();

		int rows = 2 + state.getOrders().size()
			+ (state.getBestSetSize() > 1 || state.isRerollAdvised() ? 1 : 0)
			+ (state.getDigweedTarget() != null ? 1 : 0);
		int height = pad * 2 + rows * rowH;

		g.setColor(BG);
		g.fillRoundRect(0, 0, width, height, (int) (8 * s), (int) (8 * s));

		int y = pad + rowH - (int) (4 * s);

		g.setColor(TITLE);
		g.setFont(g.getFont().deriveFont(Font.BOLD));
		FontMetrics boldFm = g.getFontMetrics();
		g.drawString("Noot's Mixology", (width - boldFm.stringWidth("Noot's Mixology")) / 2, y);
		g.setFont(g.getFont().deriveFont(Font.PLAIN));
		y += rowH;

		for (MixologyState.Order order : state.getOrders())
		{
			Color nameColor = order.isMake() ? MAKE : SKIP;
			String prefix = order.isMake() ? "MAKE  " : "skip  ";
			String name = order.getPotion().getDisplayName()
				+ " · " + MixPotion.modifierName(order.getModifier());

			g.setColor(nameColor);
			g.drawString(prefix + name, pad, y);

			// recipe blobs, right-aligned before the score
			String score = String.format("+%.2f", order.getScore());
			int scoreW = fm.stringWidth(score);
			int blobsX = width - pad - scoreW - (int) (6 * s) - 3 * (blob + 2);
			String code = order.getPotion().getCode();
			for (int i = 0; i < code.length(); i++)
			{
				g.setColor(componentColor(code.charAt(i)));
				g.fillOval(blobsX + i * (blob + 2), y - blob + 1, blob, blob);
				g.setColor(Color.BLACK);
				g.drawOval(blobsX + i * (blob + 2), y - blob + 1, blob, blob);
			}
			g.setColor(order.isMake() ? TEXT : SKIP);
			g.drawString(score, width - pad - scoreW, y);
			y += rowH;
		}

		if (state.isRerollAdvised())
		{
			g.setColor(SKIP);
			g.drawString("No progress here, deposit 1 to reroll the board", pad, y);
			y += rowH;
		}
		else if (state.getBestSetSize() > 1)
		{
			g.setColor(MAKE);
			g.drawString(String.format("Deposit %d together for +%d%% bonus",
				state.getBestSetSize(), state.getBestSetBonusPct()), pad, y);
			y += rowH;
		}

		if (state.getDigweedTarget() != null)
		{
			g.setColor(DIGWEED);
			g.drawString("Digweed: " + state.getDigweedTarget().getDisplayName()
				+ (state.isDigweedTargetOrdered() ? "  (ORDERED!)" : ""), pad, y);
			y += rowH;
		}

		g.setColor(TEXT);
		String reward = String.format("%s: %d (%.2f) · balance %.1f%%",
			state.getTargetReward().getShortName(),
			state.buyableNow(), state.bundles(), state.balancePercent());
		g.drawString(reward, pad, y);

		return new Dimension(width, height);
	}

	private static Color componentColor(char c)
	{
		switch (c)
		{
			case 'M':
				return MOX;
			case 'A':
				return AGA;
			case 'L':
				return LYE;
			default:
				return Color.GRAY;
		}
	}

}
