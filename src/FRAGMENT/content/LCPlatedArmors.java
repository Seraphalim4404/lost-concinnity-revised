package FRAGMENT.content;

import FRAGMENT.content.type.synergy.PlatedArmor;

public class LCPlatedArmors {
    public static PlatedArmor standardPlateArmor, light, heavy, salgonite, tungstenPoweredPlateArmor,
    insolidineAlloyed, insurgentPoweredPlateArmor, incandescentInsolidineAlloyed, luminousFiberglass,
    fortified, amalgamation;

    public static void load() {
        standardPlateArmor = new PlatedArmor("standardPlateArmor");
        light = new PlatedArmor("light");
        heavy = new PlatedArmor("heavy");
        salgonite = new PlatedArmor("salgonite");
        tungstenPoweredPlateArmor = new PlatedArmor("tungstenPoweredPlateArmor");
        insolidineAlloyed = new PlatedArmor("insolidineAlloyed");
        insurgentPoweredPlateArmor = new PlatedArmor("insurgentPoweredPlateArmor");
        incandescentInsolidineAlloyed = new PlatedArmor("incandescentInsolidineAlloyed");
        luminousFiberglass = new PlatedArmor("luminousFiberglass");
        fortified = new PlatedArmor("fortified");
        amalgamation = new PlatedArmor("amalgamation");
    }
}
