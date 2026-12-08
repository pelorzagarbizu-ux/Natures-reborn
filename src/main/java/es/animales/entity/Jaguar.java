package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Jaguar: el felino con el mordisco más fuerte. Embosca desde la orilla, nada sin problema y caza capibaras y
 * hasta cocodrilos. Agresivo de noche, neutral de día. Su mordisco al cráneo hace daño extra a lo que acecha.
 * 1 de cada 12 es negro (melánico).
 */
public class Jaguar extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.55F, 0.1F);

	public Jaguar(final EntityType<? extends Jaguar> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.28)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.FOLLOW_RANGE, 28.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected boolean anfibio() { return true; }
	@Override public int variantes() { return 2; }
	@Override protected int elegirVariante() { return this.random.nextInt(12) == 0 ? 1 : 0; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Capibara.class, 30, true, false, null));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Cocodrilo.class, 60, true, false, (t, l) -> !this.isBaby()));
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return !Util.esDeDia(level);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (this.estaAcechando() || objetivo.getHealth() < objetivo.getMaxHealth() * 0.4F) {
			objetivo.hurtServer(level, this.damageSources().mobAttack(this), 6.0F);   // mordisco al cráneo
			this.playSound(SoundEvents.PLAYER_ATTACK_CRIT, 1.0F, 0.6F);
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.playSound(SoundEvents.RAVAGER_ROAR, 0.6F, 1.6F);   // gruñido ronco
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && this.isInWater() ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.PORKCHOP);
	}
}
