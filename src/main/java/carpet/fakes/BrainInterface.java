package carpet.fakes;

import net.minecraft.world.entity.ai.memory.MemoryModuleType;

import java.util.Map;

public interface BrainInterface {
    Map<MemoryModuleType<?>, Object> getMemoriesCM();
}
