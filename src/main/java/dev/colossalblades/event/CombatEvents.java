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
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ColossalBlades.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CombatEvents {
    private static final ResourceKey<DamageType> GREATSWORD_DAMAGE = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(ColossalBlades.MOD_ID, "greatsword")
    );

    private CombatEvents() {}

    @SubscribeEvent
    public static void onGreatswordAttack(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (!(player.getMainHandItem().getItem() instanceof GreatswordItem)) {
            return;
        }
        if (!(event.getTarget() instanceof LivingEntity target)) {
            return;
        }

        // Stop vanilla's attack path for this weapon; apply its damage exactly once below.
        event.setCanceled(true);
        if (player.level().isClientSide) {
            return;
        }

        if (player.distanceTo(target) > 3.0F) {
            return;
        }

        float strength = player.getAttackStrengthScale(0.5F);
        if (strength < 0.15F) {
            return;
        }

        var damageTypes = player.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE);
        DamageSource source = new DamageSource(damageTypes.getHolderOrThrow(GREATSWORD_DAMAGE), player);
        float damage = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE
        ) * strength;

        if (target.hurt(source, damage)) {
            target.setLastHurtByPlayer(player);
            player.resetAttackStrengthTicker();
        }
    }

    @SubscribeEvent
    public static void onParry(LivingAttackEvent event) {
        if (!(event.getEntity() instanceof Player player)
                || !(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }
        if (!(player.getUseItem().getItem() instanceof GreatswordItem)) {
            return;
        }

        int elapsed = player.getUseItem().getUseDuration(player) - player.getUseItemRemainingTicks();
        if (elapsed < 0 || elapsed > 8) {
            return;
        }

        Vec3 toAttacker = attacker.position().subtract(player.position()).normalize();
        if (player.getLookAngle().dot(toAttacker) > 0.25D) {
            event.setCanceled(true);
        }
    }
}
