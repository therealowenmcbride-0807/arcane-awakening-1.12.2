package com.arcane_awakening;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
	modid = ArcaneAwakening.MODID,
	name = ArcaneAwakening.NAME,
	version = ArcaneAwakening.VERSION
)
public class ArcaneAwakening {
	public static final String MODID = "arcawakening";
	public static final String NAME = "Arcane Awakening";
	public static final String VERSION = "1.0";
	
	public static final Logger LOGGER = LogManager.getLogger(MODID);
	
	@Mod.EventHandler
	public void preinit(FMLPreInitializationEvent preinit) {
		LOGGER.info("Hello, world!");
	}
}
