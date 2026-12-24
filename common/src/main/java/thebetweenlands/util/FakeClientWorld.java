package thebetweenlands.util;

import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.Difficulty;

/** Empty, non-persistent block view for previews without a loaded level. */
public class FakeClientWorld {
    public static final LevelSettings worldSettings = new LevelSettings("the_betweenalands_fake",
            GameType.SURVIVAL, false, Difficulty.NORMAL, false, new GameRules(), WorldDataConfiguration.DEFAULT);
    public static final EmptyBlockGetter blocks = EmptyBlockGetter.INSTANCE;
}
