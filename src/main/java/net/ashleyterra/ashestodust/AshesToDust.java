package net.ashleyterra.ashestodust;

import net.ashleyterra.ashestodust.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AshesToDust implements ModInitializer {
	public static final String MOD_ID = "ashes-to-dust";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}