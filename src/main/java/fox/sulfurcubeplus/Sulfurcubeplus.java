package fox.sulfurcubeplus;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.BlockPos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Sulfurcubeplus implements ModInitializer {
	public static final String MOD_ID = "sulfur-cube-plus";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static HashSet<BlockPos> cubePositions = new HashSet<>();
    public static HashSet<BlockPos> deferredUpdates = new HashSet<>();
    public static boolean hasRedstoneCube(BlockPos pos){
        //Sulfurcubeplus.LOGGER.info("access pos");
        return cubePositions.stream().anyMatch(a -> a.equals(pos));
    }
	@Override
	public void onInitialize() {
		LOGGER.info("Sulfur cube+ loaded!");
	}
}