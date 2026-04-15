package com.github.relativobr.supreme.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SupremeOptions {

    boolean autoUpdate;
    boolean useLegacySupremeexpansionItemId;
    String lang;
    int customTickerDelay;
    boolean enableGenerators;
    boolean limitProductionGenerators;
    int delayTimeValidGenerators;
    int baseTimeVirtualGarden;
    int baseTimeVirtualAquarium;
    int baseTimeMobCollector;
    int baseTimeTechGenerator;
    int maxAmountTechGenerator;
    boolean mobTechEnableBee;
    boolean mobTechEnableIronGolem;
    boolean mobTechEnableZombie;
    boolean enableQuarry;
    boolean limitProductionQuarry;
    boolean enableWeapons;
    boolean enableTools;
    boolean enableArmor;
    boolean enableTech;
    boolean customBc;
    int machineMaxAttemptConsumed;

    public static SupremeOptions defaultValue() {
        SupremeOptions options = new SupremeOptions();
        options.setAutoUpdate(true);
        options.setUseLegacySupremeexpansionItemId(false);
        options.setLang("en-US");
        options.setCustomTickerDelay(2);
        options.setEnableGenerators(true);
        options.setLimitProductionGenerators(false);
        options.setDelayTimeValidGenerators(600);
        options.setEnableQuarry(true);
        options.setLimitProductionQuarry(false);
        options.setBaseTimeVirtualGarden(15);
        options.setBaseTimeVirtualAquarium(15);
        options.setBaseTimeMobCollector(15);
        options.setBaseTimeTechGenerator(1800);
        options.setMaxAmountTechGenerator(64);
        options.setMobTechEnableBee(true);
        options.setMobTechEnableIronGolem(true);
        options.setMobTechEnableZombie(true);
        options.setEnableWeapons(true);
        options.setEnableTools(true);
        options.setEnableArmor(true);
        options.setEnableTech(true);
        options.setCustomBc(false);
        options.setMachineMaxAttemptConsumed(30);
        return options;
    }

    public int getDelayTimeValidGenerators() {
        return delayTimeValidGenerators;
    }

    public void setDelayTimeValidGenerators(int delayTimeValidGenerators) {
        this.delayTimeValidGenerators = delayTimeValidGenerators;
    }

    public boolean isAutoUpdate() {
        return autoUpdate;
    }

    public void setAutoUpdate(boolean autoUpdate) {
        this.autoUpdate = autoUpdate;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public boolean isUseLegacySupremeexpansionItemId() {
        return useLegacySupremeexpansionItemId;
    }

    public void setUseLegacySupremeexpansionItemId(boolean useLegacySupremeexpansionItemId) {
        this.useLegacySupremeexpansionItemId = useLegacySupremeexpansionItemId;
    }

    public boolean isEnableGenerators() {
        return enableGenerators;
    }

    public void setEnableGenerators(boolean enableGenerators) {
        this.enableGenerators = enableGenerators;
    }

    public boolean isEnableQuarry() {
        return enableQuarry;
    }

    public void setEnableQuarry(boolean enableQuarry) {
        this.enableQuarry = enableQuarry;
    }

    public boolean isEnableWeapons() {
        return enableWeapons;
    }

    public void setEnableWeapons(boolean enableWeapons) {
        this.enableWeapons = enableWeapons;
    }

    public boolean isEnableTools() {
        return enableTools;
    }

    public void setEnableTools(boolean enableTools) {
        this.enableTools = enableTools;
    }

    public boolean isEnableArmor() {
        return enableArmor;
    }

    public void setEnableArmor(boolean enableArmor) {
        this.enableArmor = enableArmor;
    }

    public boolean isEnableTech() {
        return enableTech;
    }

    public void setEnableTech(boolean enableTech) {
        this.enableTech = enableTech;
    }

    public boolean isLimitProductionQuarry() {
        return limitProductionQuarry;
    }

    public void setLimitProductionQuarry(boolean limitProductionQuarry) {
        this.limitProductionQuarry = limitProductionQuarry;
    }

    public int getBaseTimeVirtualGarden() {
        return baseTimeVirtualGarden;
    }

    public void setBaseTimeVirtualGarden(int baseTimeVirtualGarden) {
        this.baseTimeVirtualGarden = baseTimeVirtualGarden;
    }

    public int getBaseTimeVirtualAquarium() {
        return baseTimeVirtualAquarium;
    }

    public void setBaseTimeVirtualAquarium(int baseTimeVirtualAquarium) {
        this.baseTimeVirtualAquarium = baseTimeVirtualAquarium;
    }

    public int getBaseTimeMobCollector() {
        return baseTimeMobCollector;
    }

    public void setBaseTimeMobCollector(int baseTimeMobCollector) {
        this.baseTimeMobCollector = baseTimeMobCollector;
    }

    public int getBaseTimeTechGenerator() {
        return baseTimeTechGenerator;
    }

    public void setBaseTimeTechGenerator(int baseTimeTechGenerator) {
        this.baseTimeTechGenerator = baseTimeTechGenerator;
    }

    public int getMaxAmountTechGenerator() {
        return maxAmountTechGenerator;
    }

    public void setMaxAmountTechGenerator(int maxAmountTechGenerator) {
        this.maxAmountTechGenerator = maxAmountTechGenerator;
    }

    public boolean isMobTechEnableBee() {
        return mobTechEnableBee;
    }

    public void setMobTechEnableBee(boolean mobTechEnableBee) {
        this.mobTechEnableBee = mobTechEnableBee;
    }

    public boolean isMobTechEnableIronGolem() {
        return mobTechEnableIronGolem;
    }

    public void setMobTechEnableIronGolem(boolean mobTechEnableIronGolem) {
        this.mobTechEnableIronGolem = mobTechEnableIronGolem;
    }

    public boolean isMobTechEnableZombie() {
        return mobTechEnableZombie;
    }

    public void setMobTechEnableZombie(boolean mobTechEnableZombie) {
        this.mobTechEnableZombie = mobTechEnableZombie;
    }

    public int getMachineMaxAttemptConsumed() {
        return machineMaxAttemptConsumed;
    }

    public void setMachineMaxAttemptConsumed(int machineMaxAttemptConsumed) {
        this.machineMaxAttemptConsumed = machineMaxAttemptConsumed;
    }

    public boolean isLimitProductionGenerators() {
        return limitProductionGenerators;
    }

    public void setLimitProductionGenerators(boolean limitProductionGenerators) {
        this.limitProductionGenerators = limitProductionGenerators;
    }

    public boolean isCustomBc() {
        return customBc;
    }

    public void setCustomBc(boolean customBc) {
        this.customBc = customBc;
    }

    public int getCustomTickerDelay() {
        return customTickerDelay;
    }

    public void setCustomTickerDelay(int customTickerDelay) {
        this.customTickerDelay = customTickerDelay;
    }
}
