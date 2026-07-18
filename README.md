# Noot's Mixology

A RuneLite plugin for the Mastering Mixology minigame in Varlamore. Pick the reward you are saving for and the plugin works out which orders are worth making, walks you through each step in the lab, and tracks how close you are to buying it.

![The plugin in the lab, with the order overlay and a station highlight](assets/lab-hero.jpg)

## Picking a reward

Each item in the Mixology Rewards shop has its own mox, aga and lye price. Choose your target from a dropdown of all 12 shop items: Aldarium, the three potion packs, Prescription goggles, the Alchemist labcoat, pants and gloves, the Alchemist's amulet, Potion storage, the Reagent pouch and the Chugging barrel. Every recommendation the plugin makes adapts to the mox, aga and lye price of the reward you pick, so you are always working towards the thing you actually want.

![The target reward dropdown in the settings](assets/reward-dropdown.png)

## Order overlay

- Ranks the three current potion orders and marks which to MAKE and which to skip.
- Shows each recipe as three coloured dots (mox blue, aga green, lye red).
- Shows the reward gain of each order.
- Tells you when depositing two or three orders together is worth it for the +20% or +40% bonus.
- Tells you when nothing on the board helps, so you should deposit one potion just to reroll.

![The order overlay ranking the three current orders](assets/orders-overlay.png)

The "Optimize for" setting has two modes:

- **Time (per potion)**, the default. The board rerolls whenever you deposit anything, so this earns the most points for the effort you put in.
- **Per deposit**, if you would rather score complete deposits instead.

## In the lab

One action on screen at a time: collect the mixing vessel, pull the levers (each lever is outlined in its paste colour with a count of pulls remaining), insert the potion into the right station, wait at the station, then deposit at the conveyor.

![Two levers outlined in their paste colours with remaining pull counts, and the vessel highlight](assets/lab-guidance.png)

The agitator and alembic flash green during their speed-boost click windows.

## Digweed

- Outlines a digweed plant the moment it is ready to pick, with a screen flash so you notice.
- Recommends which potion to use it on.
- Flashes the screen again when that potion shows up in your orders while you are holding the digweed, or a digweed potion you have not deposited yet.
- Flashes both items in your inventory when you can combine them.

## Side panel

- Your mox, aga and lye balances.
- How many of your target reward you can buy right now.
- A goal with a progress bar and an ETA based on your session rate.
- A graph of your ratio balance over the session. 100% means your points match the reward's cost ratio exactly.

![The side panel with balances, goal progress, ETA and the balance graph](assets/side-panel.png)

## Settings

- Target reward, which drives every recommendation.
- Reward goal, how many of the target reward you want to buy (also editable in the side panel).
- Optimize for: Time (per potion) by default, or Per deposit.
- Overlay scale, from 75% to 250%.
- Separate toggles for the order overlay, lever guidance, station guidance, the quick-action flash, digweed spawn highlights, the digweed screen flash and the inventory combine flash.

## What it does not do

- It never clicks, types or automates anything. It draws highlights and suggestions, and you make every input yourself.
- It only reads client-side game state (varbits, varps, your inventory and the lab's objects).
- Nothing is sent anywhere.

## Installing

Install it from the Plugin Hub.
