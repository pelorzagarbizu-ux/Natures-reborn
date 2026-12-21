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

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PESCAR = 1, OLFATEAR = 2, ESTIRARSE = 3, TUMBARSE = 4, LAMERSE = 5, OTEAR = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(PESCAR, 110);
		} else if (dado >= 18 && dado < 36) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 36 && dado < 54) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 54 && dado < 76) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 76 && dado < 81) {
			this.empezarAccion(LAMERSE, 100);
		} else if (dado >= 81 && dado < 88) {
			this.empezarAccion(OTEAR, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == PESCAR) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.GENERIC_SPLASH, 0.5F, 1.2F);
			}
		}
		if (accion == OLFATEAR) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.3F, 1.6F);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 120 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.2F, 1F);
			}
		}
		if (accion == LAMERSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.8F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 62 ? 0 : dado < 74 ? 1 : dado < 96 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 2 ? 1.1 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.PORKCHOP);
	}
}
