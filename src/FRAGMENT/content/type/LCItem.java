package FRAGMENT.content.type;


import FRAGMENT.content.misc.LCStatUnit;
import FRAGMENT.content.misc.LCStats;
import mindustry.type.Item;
import mindustry.world.meta.StatUnit;


public class LCItem extends Item {
    public LCItem(String name) {
        super(name);
    }


    /**Uses Kelvin Unit. Temperature of 0 is absolute zero, 299 or below is cold, 300 is warm, 301 or more is hot.**/
    public float itemTemperature = 300f;
    /**Temperature of how much can this item hold before destroying itself in the process. 0 = absolute zero, bad at handling cooling or anything below, 300 = base, anything higher can withstand higher temperatures.**/
    public float itemTemperatureCapacity = 1f;
    /**Deadlier charge, used for ammunition and energy reactors. Can also increase their output including additional damage. 0 = no additional output, 1 = gives +100% more extra output.**/
    public float energyCapacity;

    @Override
    public void setStats() {
        stats.add(LCStats.temperature, itemTemperature, LCStatUnit.kelvin);
        stats.add(LCStats.temperatureCapacity, itemTemperatureCapacity, LCStatUnit.kelvin);
        if(energyCapacity > 0) stats.add(LCStats.energyCapacity, energyCapacity, StatUnit.percent);
    }

}
