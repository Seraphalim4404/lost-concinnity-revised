package FRAGMENT.content.type.synergy;

import arc.Core;
import mindustry.ctype.ContentType;
import mindustry.ctype.UnlockableContent;

public class PlatedArmor extends UnlockableContent {
    public PlatedArmor(String name) {
        super(name);


        localizedName = Core.bundle.get("LCsynergy-plated-armor." + name + ".name");
        description = Core.bundle.get("LCsynergy-plated-armor." + name + ".description");
        details = Core.bundle.getOrNull("LCsynergy-plated-armor." + name + ".details");


        alwaysUnlocked = true;
    }
    @Override
    public ContentType getContentType() {
        return null;
    }

    @Override
    public void load() {
        super.load();
        fullIcon = uiIcon = Core.atlas.find(name);
    }

    @Override
    public void setStats() {
        super.setStats();
    }
}
