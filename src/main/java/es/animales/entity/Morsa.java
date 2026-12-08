package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Morsa: neutral, enorme y perezosa. Vive en colonias en las playas frías, se tumba a dormir y ronca; si una es
 * atacada, toda la colonia se defiende a colmillazos. En el agua se mueve con soltura.
 */
public class Morsa extends AnimalBase {
	public static final int ESP_SIESTA = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH, null, 0.55F, 0.0F);

	public Morsa(final EntityType<? extends Morsa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.14)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.7).add(Attributes.ATTACK_KNOCKBACK, 1.2);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_SIESTA, 600, 500, m -> !m.isInWater(),
			m -> { if (m.tickCount % 60 == 0) m.playSound(SoundEvents.SNIFFER_IDLE, 0.8F, 0.4F); }));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		net.minecraft.world.phys.Vec3 d = objetivo.position().subtract(this.position()).multiply(1, 0, 1).normalize().scale(0.8);
		objetivo.push(d.x, 0.2, d.z);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && this.isInWater() ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}
}
