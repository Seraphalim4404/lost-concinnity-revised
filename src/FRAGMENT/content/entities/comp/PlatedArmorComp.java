package FRAGMENT.content.entities.comp;

import FRAGMENT.content.type.synergy.PlatedArmor;
import arc.struct.ObjectMap;
import arc.struct.OrderedMap;
import arc.util.*;
import mindustry.gen.*;

import static FRAGMENT.content.LCPlatedArmors.*;
import static mindustry.gen.Groups.unit;


abstract class PlatedArmorComp implements Healthc, Posc {
    OrderedMap<type, PlatedArmor> platedArmorType = new OrderedMap<>();


    static final float hitDuration = 9f;

    float platedArmorHealth;
    transient float hitTime;
    transient float maxPlatedArmorHealth = 1f;
    transient boolean removed;

    public void type {

    }
    public boolean isValid() {
        return !removed && isAdded();
    }

    public float healthf(){
        return platedArmorHealth / maxPlatedArmorHealth;
    }

    @Override
    public void update() {
        hitTime -= Time.delta / hitDuration;
    }



    public void kill(){
        if(removed) return;

        platedArmorHealth = Math.min(platedArmorHealth, 0);
        removed = true;
        remove();
    }

    public void heal(){
        removed = false;
        platedArmorHealth = maxPlatedArmorHealth;
    }

    public boolean damaged(){
        return platedArmorHealth < maxPlatedArmorHealth - 0.001f;
    }

    public void damagePierce(float amount, boolean withEffect){
        damage(amount, withEffect);
    }

    public void damagePierce(float amount){
        damagePierce(amount, true);
    }

    public void damageArmorMult(float amount, float armorMult, boolean withEffect){
        damage(amount, withEffect);
    }

    public void damageArmorMult(float amount, float armorMult){
        damageArmorMult(amount, armorMult, true);
    }

    public void damage(float amount){
        if(Float.isNaN(platedArmorHealth)) platedArmorHealth = 0f;

        platedArmorHealth -= amount;
        hitTime = 1f;
        if(platedArmorHealth <= 0 && !removed){
            kill();
        }
    }

    public void damage(float amount, boolean withEffect){
        float pre = hitTime;

        damage(amount);

        if(!withEffect){
            hitTime = pre;
        }
    }

    public void damageContinuous(float amount){
        damage(amount * Time.delta, hitTime <= -10 + hitDuration);
    }

    public void damageContinuousPierce(float amount){
        damagePierce(amount * Time.delta, hitTime <= -20 + hitDuration);
    }

    public void damageContinuousArmorMult(float amount, float armorMult){
        damageArmorMult(amount * Time.delta, armorMult, hitTime <= -20 + hitDuration);
    }

    public void clampHealth(){
        platedArmorHealth = Math.min(platedArmorHealth, maxPlatedArmorHealth);
        if(Float.isNaN(platedArmorHealth)) platedArmorHealth = 0f;
    }
}
