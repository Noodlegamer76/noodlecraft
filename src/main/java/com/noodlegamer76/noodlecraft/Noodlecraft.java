package com.noodlegamer76.noodlecraft;

import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import com.noodlegamer76.noodlecraft.registries.ModCreativeTabs;
import com.noodlegamer76.noodlecraft.registries.ModItems;
import com.noodlegamer76.noodlecraft.worldgen.feature.ModFeatures;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Noodlecraft implements ModInitializer {
	public static final String MOD_ID = "noodlecraft";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.initialize();
		ModItems.initialize();
		ModCreativeTabs.initialize();
		ModFeatures.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
