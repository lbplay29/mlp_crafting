package net.ona.mlpfrien.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

public class PonyAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, MyLittlePonyCraftingFriends.MODID);

    public static final Holder<Attribute> KICK_RANGE = ATTRIBUTES.register("kick_range",()-> new RangedAttribute(
            "attributes.mlpfrien.kick_range",2,1,1000).setSyncable(true)
    );
    public static final Holder<Attribute> KICK_POWER = ATTRIBUTES.register("kick_power",()-> new RangedAttribute(
            "attributes.mlpfrien.kick_power",4,0,10000).setSyncable(true)
    );
}
