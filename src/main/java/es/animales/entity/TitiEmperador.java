package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;

/**
 * Tití emperador: un mono de bolsillo muy orgulloso de su bigote. Si te lo ganas con fruta, viaja en tu hombro.
 */
public class TitiEmperador extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.8F, 0.02F);
	public static final int ATUSARSE_EL_BIGOTE = 1, LUCIR_COLA = 2, OLFATEAR = 3, SACAR_LA_LENGUA = 4, RASCARSE = 5, SIESTA = 6;

	public TitiEmperador(final EntityType<? extends TitiEmperador> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.28).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.MELON_SLICE) || s.is(Items.GLOW_BERRIES) || s.is(Items.APPLE); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.4, 1.38, 0); }
	@Override protected double velocidadHuida() { return 1.9; }

	/** 1: por el aire. 2: subiendo. 3: bajando cabeza abajo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.saltando() || i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** Para las pruebas: que trepe ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 3, 2, () -> 1)); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 5, 5, () -> this.isTame() ? 700 : 130));
	}

	/** Desde el hombro avisa si algo malo se acerca. */
	@Override
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {
		if (this.subidoAlDueno() && this.tickCount % 60 == 0) {
			for (Mob m : Util.cerca(dueno, Mob.class, 12)) {
				if (m instanceof net.minecraft.world.entity.monster.Enemy && m.getTarget() == dueno) {
					this.llamar("grito", 1.0F);
					m.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0), this);
					return;
				}
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(ATUSARSE_EL_BIGOTE, 96);
		} else if (dado < 44) {
			this.empezarAccion(LUCIR_COLA, 100);
		} else if (dado < 62) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado < 80) {
			this.empezarAccion(SACAR_LA_LENGUA, 62);
		} else if (dado < 92) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(SIESTA, 206);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES) || s.is(ModItems.GRILLO);
	}
}
