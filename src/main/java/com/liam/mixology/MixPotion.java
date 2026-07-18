package com.liam.mixology;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * The ten Mastering Mixology potions, declared in ORDER VARBIT VALUE order
 * (varbit value = ordinal + 1). WARNING: this order does NOT match item-id
 * order for AAM/AAL and LLM/LLA. Points are the post-rebalance ordered
 * hand-in rewards (mox/aga/lye), verified against the wiki.
 */
@Getter
@RequiredArgsConstructor
public enum MixPotion
{
	MMM("Mammoth-might mix", "MMM", 20, 0, 0, 30011, 30021),
	MMA("Mystic mana amalgam", "MMA", 20, 10, 0, 30012, 30022),
	MML("Marley's moonlight", "MML", 20, 0, 10, 30013, 30023),
	AAA("Alco-augmentator", "AAA", 0, 20, 0, 30014, 30024),
	AAM("Azure aura mix", "AAM", 10, 20, 0, 30016, 30026),
	AAL("Aqualux amalgam", "AAL", 0, 20, 10, 30015, 30025),
	LLL("Liplack liquor", "LLL", 0, 0, 20, 30017, 30027),
	LLM("Megalite liquid", "LLM", 10, 0, 20, 30019, 30029),
	LLA("Anti-leech lotion", "LLA", 0, 10, 20, 30018, 30028),
	MAL("Mixalot", "MAL", 20, 20, 20, 30020, 30030);

	private final String displayName;
	private final String code;
	private final int moxPoints;
	private final int agaPoints;
	private final int lyePoints;
	private final int unfinishedItemId;
	private final int finishedItemId;

	/**
	 * @param varbitValue the order TYPE varbit value (1-10); 0 = no order
	 */
	public static MixPotion fromVarbit(int varbitValue)
	{
		int idx = varbitValue - 1;
		return idx >= 0 && idx < values().length ? values()[idx] : null;
	}

	public static String modifierName(int modifierVarbitValue)
	{
		switch (modifierVarbitValue)
		{
			case 1:
				return "Agitator";
			case 2:
				return "Retort";
			case 3:
				return "Alembic";
			default:
				return "?";
		}
	}
}
