package FORGOTTEN.content.type;


import FORGOTTEN.content.misc.LCStats;
import FORGOTTEN.content.misc.LCStatsSymbol;
import mindustry.type.Item;


public class LCItemResource extends Item {
    public LCItemResource(String name) {
        super(name);
    }


    /**Temperature of 0 is absolute zero, 299 or below is cold, 300 ~ 400 is warm, 401 or more is hot.**/
    public float temperature = 350f;
    /**Temperature of how much can this item hold before destroying itself in the process. 0 = absolute zero, bad at handling cooling or anything below, 0.5 = base, anything higher can withstand higher temperatures. Uses percentages rather than measurable values, but can be translated.**/
    public float temperatureCapacity = 1f;
    /**Deadlier charge, used for ammunition and energy reactors. Can also increase their output including additional damage. 0 = no additional output, 1 = gives +100% more extra output.**/
    public float energyCapacity;

    @Override
    public void setStats() {

        LCStatsSymbol.addKelvin(LCStats.temperature, temperature);
        stats.addPercent(LCStats.temperatureCapacity, temperatureCapacity);

    }
}
