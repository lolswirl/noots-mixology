package com.liam.mixology;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.Point;
import net.runelite.api.TileObject;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.outline.ModelOutlineRenderer;

/**
 * In-world lab guidance: lever outlines with remaining pull counts for
 * the next mix, the target station, the quick-action flash, and the
 * ready vessel.
 */
@Singleton
public class MixologyLabOverlay extends Overlay
{
	private static final Color MOX = new Color(90, 130, 255);
	private static final Color AGA = new Color(60, 200, 80);
	private static final Color LYE = new Color(235, 70, 70);
	private static final Color STATION = new Color(255, 0, 255);
	private static final Color QUICK = new Color(0, 255, 60);
	private static final Color VESSEL = new Color(255, 255, 255);
	private static final Color DIGWEED = new Color(255, 220, 60);

	private final Client client;
	private final MixologyState state;
	private final MixologyConfig config;
	private final MixologyObjects objects;
	private final ModelOutlineRenderer outliner;

	@Inject
	private MixologyLabOverlay(Client client, MixologyState state, MixologyConfig config,
		MixologyObjects objects, ModelOutlineRenderer outliner)
	{
		this.client = client;
		this.state = state;
		this.config = config;
		this.objects = objects;
		this.outliner = outliner;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!state.isInLab())
		{
			return null;
		}

		// pickable digweed despawns in ~20s, so it draws alongside
		// whatever else is on screen, never queued behind it
		if (config.highlightDigweedSpawn())
		{
			for (int herbId : state.getReadyHerbObjectIds())
			{
				TileObject herb = objects.get(herbId);
				if (herb != null)
				{
					outliner.drawOutline(herb, 4, DIGWEED, 2);
					drawLabel(graphics, herb, "Digweed!", DIGWEED);
				}
			}
		}

		// the quick-action window is a two-tick reflex cue: while open it
		// IS the action, overriding whatever the queue was showing
		if (config.guideQuickAction() && state.getQuickActionId() != 0)
		{
			TileObject station = objects.get(state.getQuickActionId());
			if (station != null)
			{
				outliner.drawOutline(station, 5, QUICK, 2);
				drawLabel(graphics, station, "CLICK!", QUICK);
				return null;
			}
		}

		// otherwise exactly ONE action on screen, in gameplay order
		switch (state.getLabAction())
		{
			case COLLECT_VESSEL:
			{
				TileObject vessel = objects.get(MixologyObjects.VESSEL);
				if (vessel != null)
				{
					outliner.drawOutline(vessel, 3, VESSEL, 2);
					drawLabel(graphics, vessel, "Collect", VESSEL);
				}
				break;
			}
			case MIX:
			{
				if (config.guideLevers())
				{
					int[] remaining = state.getLeverRemaining();
					drawLever(graphics, MixologyObjects.LEVER_MOX, remaining[0], MOX);
					drawLever(graphics, MixologyObjects.LEVER_AGA, remaining[1], AGA);
					drawLever(graphics, MixologyObjects.LEVER_LYE, remaining[2], LYE);
				}
				break;
			}
			case USE_STATION:
			{
				if (config.guideStations())
				{
					TileObject station = objects.get(state.getActionStationId());
					if (station != null)
					{
						outliner.drawOutline(station, 3, STATION, 2);
						drawLabel(graphics, station, "Insert", STATION);
					}
				}
				break;
			}
			case ATTEND_STATION:
			{
				if (config.guideStations())
				{
					TileObject station = objects.get(state.getActionStationId());
					if (station != null)
					{
						outliner.drawOutline(station, 2, STATION, 2);
					}
				}
				break;
			}
			case DEPOSIT:
			{
				TileObject conveyor = objects.get(MixologyObjects.CONVEYOR);
				if (conveyor != null)
				{
					outliner.drawOutline(conveyor, 3, QUICK, 2);
					drawLabel(graphics, conveyor, "Deposit", QUICK);
				}
				break;
			}
			default:
		}
		return null;
	}

	private void drawLever(Graphics2D graphics, int objectId, int remaining, Color color)
	{
		if (remaining <= 0)
		{
			return;
		}
		TileObject lever = objects.get(objectId);
		if (lever == null)
		{
			return;
		}
		outliner.drawOutline(lever, 3, color, 2);
		drawLabel(graphics, lever, "×" + remaining, color);
	}

	private void drawLabel(Graphics2D graphics, TileObject object, String text, Color color)
	{
		Point location = Perspective.getCanvasTextLocation(
			client, graphics, object.getLocalLocation(), text, 120);
		if (location == null)
		{
			return;
		}
		float size = 16f * config.overlayScale() / 100f;
		graphics.setFont(graphics.getFont().deriveFont(Font.BOLD, size));
		graphics.setColor(Color.BLACK);
		graphics.drawString(text, location.getX() + 1, location.getY() + 1);
		graphics.setColor(color);
		graphics.drawString(text, location.getX(), location.getY());
	}
}
