/*
 * Copyright (c) 2021, Andrew McAdams
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.andmcadams.taskchecker.tasklist;

import com.andmcadams.taskchecker.Task;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class UnplacedRandomTaskList extends TaskList
{

	public UnplacedRandomTaskList()
	{
		super("Tasks I haven't placed anywhere");
		initTasks();
	}

	public void initTasks()
	{
		// Unlocked the ability to select the princely monkey transformation not transmitted?

		//
		//Selected a preference for the log storage crates not transmitted
		//
		//Unlocked the ability to peek inside Callisto's Den
		addGeTask(false, "Unlocked the ability to peek inside Callisto's Den", VarPlayerID.TOTAL_CALLISTO_KILLS, 20);
		//Unlocked the ability to peek inside Venenatis' Silk Chasm
		addGeTask(false, "Unlocked the ability to peek inside Venenatis' Silk Chasm", VarPlayerID.TOTAL_VENENATIS_KILLS, 20);
		//Unlocked the ability to peek inside Vet'ion's Rest
		addGeTask(false, "Unlocked the ability to peek inside Vet'ion's Rest", VarPlayerID.TOTAL_VETION_KILLS, 20);
		//Unlocked the ability to peek inside Artio's Hunter's End
		addGeTask(false, "Unlocked the ability to peek inside Artio's Hunter's End", VarPlayerID.TOTAL_ARTIO_KILLS, 20);
		//Unlocked the ability to peek inside Spindel's Web Chasm
		addGeTask(false, "Unlocked the ability to peek inside Spindel's Web Chasm", VarPlayerID.TOTAL_SPINDEL_KILLS, 20);
		//Unlocked the ability to peek inside Calvar'ion's Skeletal Tomb
		addGeTask(false, "Unlocked the ability to peek inside Calvar'ion's Skeletal Tomb", VarPlayerID.TOTAL_CALVARION_KILLS, 20);
		//
		//Paid Krystilia for the ability to respawn at Edgeville
		addTask("Paid Krystilia for the ability to respawn at Edgeville", VarbitID.EDGEVILLE_SPAWN_UNLOCKED);
		//Paid Ferox for the ability to respawn at Ferox Enclave not transmitted
		//
		//Unlocked the ability to see the last item you smithed
		addGeTask(true, "Unlocked the ability to see the last item you smithed", VarbitID.SMITHING_ITEM_LASTTYPE, 1);
		//Unlocked the ability to see the last gold item you crafted
		addGeTask(true, "Unlocked the ability to see the last gold item you crafted", VarbitID.CRAFTING_GOLD_ITEM_LASTTYPE, 1);
		//Unlocked the ability to see the last silver item you crafted
		addGeTask(true, "Unlocked the ability to see the last silver item you crafted", VarbitID.CRAFTING_SILVER_ITEM_LASTTYPE, 1);
		//
		//Unlocked the ability to reclaim the diamond speedrun trophy doesn't look like this is exposed, the varbs are only set on QSR worlds
		//addTask("Unlocked the ability to reclaim the diamond speedrun trophy", VarbitID.SPEEDRUNNING_DIAMOND_TROPHIES);
		//Unlocked the ability to reclaim the tier 1 adventurer's outfit
		//Unlocked the ability to reclaim the tier 2 adventurer's outfit
		//Unlocked the ability to reclaim the tier 3 adventurer's outfit
		//Unlocked the ability to reclaim the giant stopwatch
		//
		//Filled the word translations scroll with all 77 translations
		addTask("Filled the word translations scroll with all 77 translations", VarbitID.TGOD_FULLY_TRANSLATED); // Unsure, but think it swaps to 1 when fully done

		//Filled your Grand Exchange history with 40 completed trades
		//
		//Unlocked the memories stored in the memoriam crystal (1) not transmitted
		//Unlocked the memories stored in the memoriam crystal (2) not transmitted
		//Unlocked the memories stored in the memoriam crystal (3) not transmitted
		//Unlocked the memories stored in the memoriam crystal (4) not transmitted
		// TODO:
		//  I don't think any of the trophies are exposed in a varb/varp, but haven't tested
		//Unlocked the big bass fishing trophy option
		//Unlocked the big swordfish fishing trophy option
		//Unlocked the big shark fishing trophy option
		//Unlocked the big harpoonfish fishing trophy option
		// Unlocked the swift marlin fishing trophy option
		// Unlocked the purplefin fishing trophy option
		// Unlocked the huge halibut fishing trophy option
		// Unlocked the golden haddock fishing trophy option
		// Unlocked the giant blue krill fishing trophy option
		// Unlocked the orangefin fishing trophy option

		//Unlocked the crawling hand head trophy option
		//Unlocked the cockatrice head trophy option
		//Unlocked the basilisk head trophy option
		//Unlocked the kurask head trophy option
		//Unlocked the KBD heads trophy option
		//Unlocked the Vorkath head trophy option
		//Unlocked the Alchemical Hydra head trophy option
		//Unlocked the KQ head trophy option
		//Unlocked the abyssal head trophy option tested, not transmitted
		//Obtained the guaranteed KQ head (tattered) drop
		//Unlocked all 5 additional ornate combat dummy options
		//
		//Unlocked all 4 Mycelium Transportation System locations not transmitted
		//Maxed the Museum Kudos counter with 243 Kudos
		addGeTask(true, "Maxed the Museum Kudos counter with 243 Kudos", VarbitID.VM_KUDOS, 243);
		//
		// Unlocked the Expert Dragon Archer title not transmitted
		//Logged a personal best at Tears of Guthix
		addGeTask(true, "Logged a personal best at Tears of Guthix", VarbitID.TOG_MAX_TEARS_COLLECTED, 1);

		//Logged at least 1 gp of destroyed loot keys via the Loot Chest
		//Logged at least 1 gp of redeemed loot keys via the Loot Chest
		//Logged at least 1 lap of the sledding course
		addGeTask(true, "Logged at least 1 lap of the sledding course", VarbitID.XMAS20_TIME_PB, 1); // pb over 1 tick
		//Logged at least 2 laps of the Prifddinas Agility Course not transmitted
		//Logged at least 2 laps of the Shayzien Basic Agility Course not transmitted
		//Logged at least 2 laps of the Shayzien Advanced Agility Course not transmitted
		//Logged at least 2 laps of the Wyrm Basic Agility Course not transmitted
		//Logged at least 2 laps of the Wyrm Advanced Agility Course not transmitted
		//Logged at least 2 offerings at the Woodcutting Guild's shrine not transmitted
		//Logged at least 2 counts of opening Larran's small chest not transmitted
		//Logged at least 2 counts of opening Larran's big chest not transmitted
		//Logged at least 2 counts of opening the brimstone chest
		//Logged at least 2 counts of opening the Elven Crystal Chest not transmitted
		//Logged at least 2 counts of opening the Dark Chest not transmitted
		//Logged at least 2 counts of opening the Zombie Pirate's Locker not transmitted
		//Logged at least 2 counts of opening all 8 Grand Gold Chests not transmitted
		//
		//Claimed a free bucket from Fritz the Glassblower not transmitted
		//Claimed all free chants for lost crystal equipment from Ilfeen TODO: Unfound

		//Claimed any deposit back from the Shilo Village furnace coffer not transmitted
		//Claimed any additional sunfire armour from the STASH unit) not transmitted
		//Completed all miniquests
		addEqTask(true, "Completed all 19 miniquests", VarbitID.MINIQUESTS_COMPLETED_COUNT, 19);
		// Unlocked the maximum bow string spool capacity
		addEqTask(true, "Unlocked the maximum bow string spool capacity", VarbitID.BOWSTRING_SPOOL_SIZE, 5); // Idk what the max size is
		// Unlocked all 6 greenman mask variants
		addEqTask(false, "Unlocked all 6 greenman mask variants", VarPlayerID.GREENMAN_MASK, 63);

		// Claimed a free hunter kit from a hunting expert not transmitted
		// Claimed the pet insurance refund at Probita
		addEqTask(true, "Claimed the pet insurance refund at Probita", VarbitID.PET_INSURANCE_RECLAIM, 0); // Guessing this is it. Untested
		// Obtained all guaranteed gold ring drops
		// Listened to the Ship Yard foreman's question not transmitted
		// Unlocked the ability to reclaim Guthixian paint -- not transmitted
		// Unlocked the ability to reclaim Saradominist paint -- not transmitted
		// Unlocked the ability to reclaim Zamorakian paint -- not transmitted
		// Unlocked the ability to reclaim Armadylean paint -- not transmitted

		addGeTask(true, "Logged at least 2 golems crafted", VarbitID.GOLEM_CRAFTING_COUNT, 2);

		// Consume the ghommals lucky penny NOT TRANSMITTED

		// 15833 border collie
		// 15834 corgi
		// 15835 greyhound
		// 15836 chihuahua
		// 15837 samoyed
		// 15838 bernese mountain dog
		// 15839 shiba inu
		// 15840 husky
		// 15841 yorkie
		Task dogs = new Task.TaskBuilder()
			.name("Unlocked all dog breeds variants")
			.eqVar(true, VarbitID.DOG_UNLOCK_1, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_2, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_3, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_4, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_5, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_6, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_7, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_8, 1)
			.eqVar(true, VarbitID.DOG_UNLOCK_9, 1)
			.build();
		this.add(dogs);

		// Claimed the rewards from Pete Kayer's Prayer tutorial
		addTask("Claimed the rewards from Pete Kayer's Prayer tutorial", VarbitID.PVPTUT_PRAYER_REWARDS_CLAIMED);
		// Claimed the rewards from Pete Kayer's Freezing tutorial
		addTask("Claimed the rewards from Pete Kayer's Freezing tutorial", VarbitID.PVPTUT_FREEZE_REWARDS_CLAIMED);
		// Claimed the rewards from Pete Kayer's Special attack tutorial
		addTask("Claimed the rewards from Pete Kayer's Special attack tutorial", VarbitID.PVPTUT_SPECIAL_ATTACK_REWARDS_CLAIMED);
		// Claimed the rewards from Pete Kayer's Gear switching tutorial
		addTask("Claimed the rewards from Pete Kayer's Gear switching tutorial", VarbitID.PVPTUT_GEAR_SWITCH_REWARDS_CLAIMED);
		// Claimed the rewards from Pete Kayer's Combo eating tutorial
		addTask("Claimed the rewards from Pete Kayer's Combo eating tutorial", VarbitID.PVPTUT_COMBO_EATING_REWARDS_CLAIMED);
		// Claimed the rewards from Pete Kayer's Vengeance tutorial
		addTask("Claimed the rewards from Pete Kayer's Vengeance tutorial", VarbitID.PVPTUT_VENGEANCE_REWARDS_CLAIMED);
		// Claimed all 25 Pete's Vouchers from Pete Kayer's challenges
		addGeTask(true, "Claimed all 25 Pete's Vouchers from Pete Kayer's challenges", VarbitID.PVPTUT_PETE_VOUCHERS_CLAIMED, 25);
		// Unlocked the ability to claim the Ancient fabric
		addTask("Unlocked the ability to claim the Ancient fabric", VarbitID.PVPTUT_BOSS_EXPERT_COMPLETE);


		// all FRAC tasks
		// Disabled entry warning :sus: this was not found, perhaps in the "frac miniquest" varp?
		// Talked to record keeper not transmitted

		// 242.1
		// prince ali rescue, pirate's treasure, rune mysteries, corsair curse, below ice mountain, clock tower, family crest, lost city, merlin's crystal, sheep herder, tale of the righteous, throne of miscellania, troll stronghold not transmitted
		// 16784 Claimed melee gear from Harlan
		addTask("Claimed some melee gear from Harlan", VarbitID.CAPTAIN_HARLAN_BONUS_MELEE_GIVEAWAY);
		// 16786 Claimed ranged gear from Harlan
		addTask("Claimed some ranged gear from Harlan", VarbitID.CAPTAIN_HARLAN_BONUS_RANGED_GIVEAWAY);
		// 16787 Claimed mage gear from Harlan
		addTask("Claimed some mage gear from Harlan", VarbitID.CAPTAIN_HARLAN_BONUS_MAGIC_GIVEAWAY);

		// Unlocked all of Ali Morrisane's Rune shops
		addGeTask(true, "Unlocked all of Ali Morrisane's rune shops", VarbitID.ROGUETRADER_RUNES, 5);
		// got upgraded bonesack for free
		addTask("Received the free bonesack upgrade", VarbitID.RAG3_UPGRADED_BONESACK);
		// used RAG3 slayer lamp
		Task rag3Lamps = new Task.TaskBuilder()
			.name("Used both lamps from the Odd Old Man")
			.switchVar(true, VarbitID.RAG3_SLAYER_LAMP)
			.switchVar(true, VarbitID.RAG3_PRAYER_LAMP)
			.build();
		this.add(rag3Lamps);
		// Used a new leaf lamp
		addTask("Used the combat lamp from Dishop Dennis", VarbitID.ANL_REWARD_LAMP_USED);

		// quest week 4 tasks
		addEqTask(true,"Used both lamps from Brundt the Chieftain", VarbitID.GRAVEYARD_REWARD_LAMPS, 2);
		addTask("Found the gold ring on the skeleton in the Graveyard", VarbitID.GRAVEYARD_FOUND_GOLD_RING);
		Task graveyardRopes = new Task.TaskBuilder()
			.name("Claimed all 4 graveyard ropes")
			.switchVar(true, VarbitID.GRAVEYARD_CLAIMED_ROPE_RIGGING)
			.switchVar(true, VarbitID.GRAVEYARD_CLAIMED_ROPE_2)
			.switchVar(true, VarbitID.GRAVEYARD_CLAIMED_ROPE_3)
			.switchVar(true, VarbitID.GRAVEYARD_CLAIMED_ROPE_4)
			.build();
		this.add(graveyardRopes);
		addEqTask(true, "Spoke to olaf and volf after the quest", VarbitID.GRAVEYARD_VOLF_TREASURE, 2);
		addTask("Looted the chest with rubies and a soggy note on the Graveyard", VarbitID.GRAVEYARD_TREASURE_CHEST_RUBY);
		addTask("Looted the sapphire chest on the Graveyard", VarbitID.GRAVEYARD_TREASURE_CHEST_SAPPHIRE);
		// 16974 last edible tuna 2
		Task tunaChests = new Task.TaskBuilder()
			.name("Looted both crates of tuna")
			.switchVar(true, VarbitID.GRAVEYARD_SUPPLY_CRATE_SWORDFISH)
			.switchVar(true, VarbitID.GRAVEYARD_SUPPLY_CRATE_TUNA)
			.build();
		this.add(tunaChests);
		addTask("Opened the shortcut on the Graveyard", VarbitID.GRAVEYARD_SHORTCUT_UNLOCKED);

		Task graceful = new Task.TaskBuilder()
			.name("Unlocked the ability to buy the graceful outfit with coins")
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_HOOD_UNLOCKED)
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_CAPE_UNLOCKED)
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_TOP_UNLOCKED)
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_LEGS_UNLOCKED)
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_GLOVES_UNLOCKED)
			.switchVar(true, VarbitID.ROOFTOP_GRACEFUL_BOOTS_UNLOCKED)
			.build();
		this.add(graceful);
	}
}

