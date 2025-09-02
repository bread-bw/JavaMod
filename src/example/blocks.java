package example;


import mindustry.mod.Mod;
import mindustry.content.*; // gives you Items, StatusEffects, Fx, etc.
import mindustry.content.Fx;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import mindustry.gen.Sounds;

public class blocks extends Mod {

    public static ItemTurret testturret;

    @Override
    public void loadContent() {
        testturret = new ItemTurret("testturret") {{
            requirements(Category.turret, with(Items.copper, 115, Items.graphite, 90, Items.titanium, 60));

            ammo(
                    Items.copper, new BasicBulletType(2.0f, 16) {{
                        width = 8f;
                        height = 10f;
                        lifetime = 60f;
                        ammoMultiplier = 4;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }},
                    Items.surgeAlloy, new BasicBulletType(3.5f, 35) {{
                        width = 9f;
                        height = 12f;
                        ammoMultiplier = 4;
                        lifetime = 60f;
                        rangeChange = 4f * 8f;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        reloadMultiplier = 0.8f;
                        status = StatusEffects.shocked;
                        lightning = 2;
                        lightningDamage = 5;
                        lightningLength = 4;
                    }},
                    Items.silicon, new BasicBulletType(3f, 24, "bullet"){{
                        width = 8f;
                        height = 10f;
                        homingPower = 0.2f;
                        reloadMultiplier = 1.5f;
                        ammoMultiplier = 3;
                        lifetime = 60f;

                        trailLength = 5;
                        trailWidth = 1.5f;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }},
                    Items.blastCompound, new BasicBulletType(2.5f, 75, "bullet"){{
                        width = 12f;
                        height = 12f;
                        ammoMultiplier = 3;
                        splashDamage = 80;
                        splashDamageRadius = 23.6f;
                        lifetime = 60f;
                        reloadMultiplier = 0.7f;
                        trailLength = 9;
                        trailWidth = 2f;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }}
            );

            size = 2;
            range = 120f;
            reload = 60f;
            consumeAmmoOnce = false;
            ammoEjectBack = 3f;
            recoil = 0f;
            shake = 1f;
            shoot.shots = 10;
            shoot.shotDelay = 2f;

            ammoUseEffect = Fx.casing2;
            scaledHealth = 240;
            shootSound = Sounds.shootBig;

            limitRange();
            coolant = consumeCoolant(0.2f);
        }};
    }
}