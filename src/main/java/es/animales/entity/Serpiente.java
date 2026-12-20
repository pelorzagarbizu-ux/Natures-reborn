package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Serpiente de cascabel: agresiva. Avisa haciendo sonar el cascabel enroscada; si te acercas más, muerde y envenena. */
public class Serpiente extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.7F, 0.0F);
	private int cascabel;

	public Serpiente(final EntityType<? extends Serpiente> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 2.0).add(Attributes.FOLLOW_RANGE, 8.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.6; }

	/** Solo ataca si el jugador se acerca demasiado; antes avisa. */
	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return this.distanceTo(objetivo) < 3.5;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.1 : this.variante() == 2 ? 0.8 : this.variante() == 3 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		Player p = level.getNearestPlayer(this, 7.0);
		boolean amenaza = p != null && !p.isCreative() && !p.isSpectator() && this.getTarget() == null;
		this.cascabel = amenaza ? Math.min(this.cascabel + 1, 20) : Math.max(this.cascabel - 1, 0);
		if (amenaza) {
			this.getNavigation().stop();
			this.getLookControl().setLookAt(p);
			if (this.tickCount % 4 == 0) {
				this.playSound(SoundEvents.SILVERFISH_AMBIENT, 0.6F, 2.0F);
			}
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 160, 1), this);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.cascabel > 5 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, CASCABELEAR = 2, OTEAR = 3, BOSTEZAR = 4, ONDULAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 130);
		} else if (dado >= 22 && dado < 38 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(CASCABELEAR, 70);
		} else if (dado >= 38 && dado < 60 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado >= 60 && dado < 72 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(BOSTEZAR, 60);
		} else if (dado >= 72 && dado < 90 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ONDULAR, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CASCABELEAR) {
			if (pasados % 4 == 3) {
				this.playSound(SoundEvents.SILVERFISH_AMBIENT, 0.5F, 2F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 65 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.EGG);
	}
}
