package com.fallenworlds;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheFallenWorlds implements ModInitializer {
	public static final String MOD_ID = "the-fallenworlds";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("THANK GOD ITS NOT FORGE!");
	}
}