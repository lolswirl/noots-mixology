package com.liam.mixology;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Mixology Rewards shop items with their mox/aga/lye prices, verified
 * against the wiki. The optimizer treats the selected reward's price
 * triple as the target ratio, so every recommendation adapts to whichever
 * reward the player is saving for.
 */
@Getter
@RequiredArgsConstructor
public enum MixologyReward
{
	ALDARIUM("Aldarium", "Aldarium", 80, 60, 90),
	APPRENTICE_PACK("Apprentice potion pack", "Appr. pack", 420, 70, 30),
	ADEPT_PACK("Adept potion pack", "Adept pack", 180, 440, 70),
	EXPERT_PACK("Expert potion pack", "Exp. pack", 410, 320, 480),
	PRESCRIPTION_GOGGLES("Prescription goggles", "Goggles", 8600, 7000, 9350),
	ALCHEMIST_LABCOAT("Alchemist labcoat", "Labcoat", 2250, 2800, 3700),
	ALCHEMIST_PANTS("Alchemist pants", "Pants", 2250, 2800, 3700),
	ALCHEMIST_GLOVES("Alchemist gloves", "Gloves", 2250, 2800, 3700),
	ALCHEMISTS_AMULET("Alchemist's amulet", "Amulet", 6900, 5650, 7400),
	POTION_STORAGE("Potion storage", "Storage", 7750, 6300, 8950),
	REAGENT_POUCH("Reagent pouch", "Pouch", 13800, 11200, 15100),
	CHUGGING_BARREL("Chugging barrel", "Barrel", 17250, 14000, 18600);

	private final String displayName;
	/**
	 * Fits the in-game overlay's bottom line.
	 */
	private final String shortName;
	private final int moxCost;
	private final int agaCost;
	private final int lyeCost;

	@Override
	public String toString()
	{
		return displayName;
	}
}
