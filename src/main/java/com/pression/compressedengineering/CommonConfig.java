package com.pression.compressedengineering;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class CommonConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<List<? extends Double>> IMPROVED_FUEL_MULT;
    public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> PREHEATER_BOOST;
    public static final ForgeConfigSpec.ConfigValue<Boolean> ALT_CONCRETE;
    public static final ForgeConfigSpec.ConfigValue<Boolean> ELECTRODE_AUTOMATION;
    public static final ForgeConfigSpec.ConfigValue<Boolean> ALT_BP_RECIPE_COUNT_CHECK;
    public static final ForgeConfigSpec.ConfigValue<Boolean> NUKE_RECYCLING;
    public static final ForgeConfigSpec.ConfigValue<Boolean> SHUTOFF_IDLE_HEATER;

    //Immersive Petroleum specific configs
    public static final ForgeConfigSpec.ConfigValue<Integer> COKING_CHAMBER_RECIPE_CAPACITY;
    public static final ForgeConfigSpec.ConfigValue<Integer> COKING_CHAMBER_FLUID_CAPACITY;
    public static final ForgeConfigSpec.ConfigValue<Integer> COKER_INPUT_CAPACITY;
    public static final ForgeConfigSpec.ConfigValue<Integer> COKER_OUTPUT_CAPACITY;
    public static final ForgeConfigSpec.ConfigValue<Integer> COKER_DRAINING_RATE;
    public static final ForgeConfigSpec.ConfigValue<Integer> COKER_FLUSHING_RATE;


    static {
        BUILDER.push("Compressed Engineering Main Config");
        IMPROVED_FUEL_MULT = BUILDER.comment("A list of multipliers on the fuel duration in the Improved Blast Furnace, in order of 'No preheater', 'One preheater' and 'Two preheaters' Higher values means the fuel lasts longer.")
                .defineList("IBF Fuel Efficiency", List.of(1.0,1.0,1.0), mult -> mult instanceof Double);
        PREHEATER_BOOST = BUILDER.comment("List of multipliers for the speed of the Improved Blast Furnace, in order of 'No preheater', 'One preheater' and 'Two preheaters'")
                .defineList("IBF Speed Multipliers", List.of(1,2,3), mult -> mult instanceof Integer);
        ALT_CONCRETE = BUILDER.comment("Enable an alternative implementation of liquid concrete drying, where it dries all at once, starting from the source. Far from perfect, but should prevent permanent infinite concrete setups.")
                .define("Liquid Concrete Rework", true);
        ELECTRODE_AUTOMATION = BUILDER.comment("Allows automatic insertion of graphite electrodes in the arc furnace through the holder on top.")
                .define("Arc Furnace Electrode Automation", true);
        ALT_BP_RECIPE_COUNT_CHECK = BUILDER.comment("Enable bypassing some restrictions in order to allow having more than one stack of an input in blueprint recipes. This config is here as a failsafe should something break.")
                .define("Enable Oversized Blueprint Crafting Recipes", true);
        NUKE_RECYCLING = BUILDER.comment("Disable the automatically created recycling recipes for the arc furnace.")
                .define("Wipe Arc Furnace Recycling Recipes", false);
        SHUTOFF_IDLE_HEATER = BUILDER.comment("Whether to forcibly turn off external heaters that aren't connected to anything. This is for a particularly niche usecase, so it is disabled by default.")
                .define("Turn Off Idle External Heaters", false);

        BUILDER.pop();

        BUILDER.comment("These configs only apply if you have Immersive Petroleum installed. If not, they can be ignored.").push("Immersive Petroleum Specific Configs");

        COKING_CHAMBER_RECIPE_CAPACITY = BUILDER.comment("How many runs of a recipe should a coking chamber hold. This is not the actual stack amount of items, with the default of 64, a recipe that takes 4 of an item will accept 256 of it.")
                .defineInRange("Coking Chamber Recipe Capacity", 64, 1, Integer.MAX_VALUE);
        COKING_CHAMBER_FLUID_CAPACITY = BUILDER.comment("How much fluid, in millibuckets, should a coking chamber be able to hold. It should be enough to fit the largest fluid input or output, multiplied by the max recipe capacity in order to avoid coker lockups")
                .defineInRange("Coking Chamber Fluid Capacity", 8000, 1, Integer.MAX_VALUE);
        COKER_INPUT_CAPACITY = BUILDER.comment("The size of the input tank of the coker, in millibuckets. It should be able to fit the largest recipe input all at once.")
                .defineInRange("Coker Input Tank Capacity", 16000, 1, Integer.MAX_VALUE);
        COKER_OUTPUT_CAPACITY = BUILDER.comment("The size of the output tank of the coker, in millibuckets. Unlike the input, this one can be smaller, as it fills up gradually. Still, they should probably match.")
                .defineInRange("Coker Output Tank Capacity", 16000, 1, Integer.MAX_VALUE);
        COKER_DRAINING_RATE = BUILDER.comment("The speed at which the coking chamber drains to the output, in millibuckets per tick. If raising the fluid capacity, this should also be raised to avoid gregtech-tier waiting times on the draining step")
                .defineInRange("Coker Draining Rate", 25, 1, Integer.MAX_VALUE);
        COKER_FLUSHING_RATE = BUILDER.comment("The speed at which the coking chamber removes the flushing fluid, in millibuckets per tick. If raising the fluid capacity, this should also be raised to avoid gregtech-tier waiting times on the draining step")
                .defineInRange("Coker Flushing Rate", 25, 1, Integer.MAX_VALUE);


        BUILDER.pop();

        SPEC = BUILDER.build();
    }
}