package FRAGMENT.content.type;

import FRAGMENT.content.misc.LCStatUnit;
import FRAGMENT.content.misc.LCStats;
import mindustry.type.Liquid;

public class LCLiquid extends Liquid {
    public LCLiquid(String name) {
        super(name);
    }

    /**Uses Kelvin Unit. Also used for cooling. Temperature of 0 is absolute zero, 299 or below is cold, 300 is warm, 301 or more is hot.**/
    public float liquidTemperature = 300f;
    /**Temperature of how much can this liquid hold before evaporating. 0 = absolute zero, bad at handling cooling or anything below, 300 = base, anything higher can withstand higher temperatures.**/
    public float liquidTemperatureCapacity = 300f;
    /**How acidic this liquid is. Can damage buildings if not met with proper resistances against certain acidity levels.**/
    public float liquidAcidityLevel = 7f;



    @Override
    public void setStats() {
        stats.add(LCStats.temperature, liquidTemperature, LCStatUnit.kelvin);
        stats.add(LCStats.temperatureCapacity, liquidTemperatureCapacity, LCStatUnit.kelvin);
        if(liquidAcidityLevel != 7) stats.add(LCStats.acidityLevel, liquidAcidityLevel);
    }
}
