package dev.colossalblades.event;

import dev.colossalblades.ColossalBlades;
import dev.colossalblades.item.GreatswordItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ColossalBlades.MOD_ID)
public final class CombatEvents {
    private static final ResourceKey<DamageType> GREATSWORD_DAMAGE = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(ColossalBlades.MOD_ID, "greatsword")
    );

    @SubscribeEvent
    public static boolean onGreatswordAttack(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (!(player.getMainHandItem().getItem() instanceof GreatswordItem)) return false;

        if (!(event.getTarget() instanceof LivingEntity target)) return true;
        if (player.distanceTo(target) > 3.0F) return true;

        float strength = player.getAttackStrengthScale(0.5F);
        if (strength < 0.15F) return true;

        var registry = player.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE);
        DamageSource source = new DamageSource(registry.getHolderOrThrow(GREATSWORD_DAMAGE), player);
        float damage = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE
        ) * strength;

        if (target.hurt(source, damage)) {
            target.setLastHurtByPlayer(player);
            player.resetAttackStrengthTicker();
        }
        return true;
    }

    @SubscribeEvent
    public static boolean onParry(LivingAttackEvent event) {
        if (!(event.getEntity() instanceof Player player)
                || !(event.getSource().getEntity() instanceof LivingEntity attacker)) return false;
        if (!(player.getUseItem().getItem() instanceof GreatswordItem)) return false;

        int elapsed = player.getUseItem().getUseDuration(player) - player.getUseItemRemainingTicks();
        if (elapsed < 0 || elapsed > 8) return false;

        Vec3 toAttacker = attacker.position().subtract(player.position()).normalize();
        return player.getLookAngle().dot(toAttacker) > 0.25D;
    }

    private CombatEvents() {}
}
