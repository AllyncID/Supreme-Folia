package com.github.relativobr.supreme.machine.tech;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class MobTechMutationGeneric {

    SlimefunItemStack input1;
    SlimefunItemStack input2;
    int chance;
    SlimefunItemStack output;

    public SlimefunItemStack getInput1() {
        return input1;
    }

    public SlimefunItemStack getInput2() {
        return input2;
    }

    public int getChance() {
        return chance;
    }

    public SlimefunItemStack getOutput() {
        return output;
    }

}
