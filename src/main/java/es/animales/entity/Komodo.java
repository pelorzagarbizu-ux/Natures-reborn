package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Dragón de Komodo: agresivo. Olfatea con la lengua, se mueve despacio pero su mordisco envenena mucho tiempo. */
public class Komodo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_AMBIENT, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH,
		SoundEvents.TURTLE_SHAMBLE, 0.6F, 0.2F);

	public Komodo(final EntityType<? extends Komodo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 16.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 300, 1), this);
		objetivo.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 300, 0), this);
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, ASOLEARSE = 2, BOSTEZAR = 3, ERGUIRSE = 4, ZARANDEAR = 5, BARRER_COLA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 130);
		} else if (dado >= 26 && dado < 46 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ASOLEARSE, 200);
		} else if (dado >= 46 && dado < 60 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(BOSTEZAR, 70);
		} else if (dado >= 60 && dado < 76 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 100);
		} else if (dado >= 76 && dado < 90 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ZARANDEAR, 60);
		} else if (dado >= 90 && dado < 106 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(BARRER_COLA, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOSTEZAR) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.CAMEL_AMBIENT, 0.6F, 0.6F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 0.92 : this.variante() == 2 ? 0.8 : this.variante() == 3 ? 0.45 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.ROTTEN_FLESH);
	}
}
