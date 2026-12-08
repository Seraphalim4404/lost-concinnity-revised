package FORGOTTEN.content.misc;

import mindustry.world.meta.Stat;
import mindustry.world.meta.StatValues;
import mindustry.world.meta.Stats;

public class LCStatsSymbol extends Stats {
    public void addKelvin(Stat stat, float value) {
        add(stat, StatValues.number((value), LCStatUnit.kelvin));
    }
}
