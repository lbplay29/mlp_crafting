package net.ona.mlpfrien.init;

import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

public class PonyTriggers {
    public static DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, MyLittlePonyCraftingFriends.MODID);

    public static DeferredHolder<CriterionTrigger<?>,CutieMarkTrigger> CUTIE_MARK_TRIGGER = TRIGGERS.register("cutie_mark",CutieMarkTrigger::new);

}
