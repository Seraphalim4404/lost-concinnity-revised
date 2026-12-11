package FRAGMENT.content;

import FRAGMENT.content.type.LCItem;
import mindustry.type.Item;

public class LCItemResources {
    public static Item
    lycite, myacine, lead;

    public static void load() {
        lycite = new LCItem("lycite"){{
            itemTemperature = 300f;
            itemTemperatureCapacity = 420f;
        }};

        myacine = new LCItem("myacine"){{
           itemTemperature = 300f;
           itemTemperatureCapacity = 420f;
        }};

        lead = new LCItem("lead"){{
            itemTemperature = 300f;
            itemTemperatureCapacity = 420f;
        }};
    }
}
