package net.frosty.fractals.world.structures;

import net.frosty.fractals.Fractals;
import net.frosty.fractals.world.structures.custom.FractalTreeStructure;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.StructureType;

public class ModStructures {

    public static StructureType<FractalTreeStructure> FRACTAL_TREE_STRUCTURES;

    public static void registerStructureTypes(){
        FRACTAL_TREE_STRUCTURES = Registry.register(Registries.STRUCTURE_TYPE, Identifier.of(Fractals.MOD_ID, "fractal_tree"), () -> FractalTreeStructure.CODEC);
    }

}
