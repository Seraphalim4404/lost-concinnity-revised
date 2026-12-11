package FRAGMENT.content.entities.comp;

import arc.util.*;
import mindustry.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.type.*;

abstract class ArmorPlateComp implements Healthc, Posc {


    @Import float health, hitTime, x, y, healthMultiplier, armorOverride;
    @Import boolean dead;
    @Import Team team;
    @Import UnitType type;

    float ArmorPlate;

    transient float armor;

    transient float ArmorPlateVisibility = 0.5f;

    @Override
    public void damage(float amount){
        initialDamage(Damage.applyArmor(amount, armorOverride >= 0f ? armorOverride : armor) / healthMultiplier / Vars.state.rules.unitHealth(team));
    }

    protected void initialDamage(float amount) {
        boolean hadArmorPlate = ArmorPlate > 0.0001f;

        if(Float.isNaN(health)) health = 0f;

        if(hadArmorPlate){
            ArmorPlateVisibility = 1f;
        }
        float shieldDamage = Math.min(Math.max(ArmorPlate, 0), amount);
        ArmorPlate -= shieldDamage;
        hitTime = 1f;
        amount -= shieldDamage;

        if(amount > 0 && type.killable){
            health -= amount;
            if(health <= 0 && !dead){
                kill();
            }

            if(hadArmorPlate && ArmorPlate <= 0.0001f){
                Fx.unitShieldBreak.at(x, y, 0, type.shieldColor(self()), this);
            }
        }
    }

    @Override
    public void update(){
        ArmorPlateVisibility -= Time.delta / 15f;
        if(ArmorPlateVisibility < 0) ArmorPlateVisibility = 0f;
    }
}
