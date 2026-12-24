package es.animales.entity;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Gamba mantis: el puñetazo más rápido del mar. Para un cangrejo no hay concha que valga.
 */
public class GambaMantis extends FondoBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 1.0F, 0.03F);
	public static final int BARRER_ANTENAS = 1, BOXEAR = 2, CAVAR = 3, VENTILAR_COLA = 4, GIRAR_OJOS = 5, ENCOGERSE = 6, ABANICO = 7;
	public static final int ESP_COLETAZO = 0, ESP_PUNETAZOS = 1;
	private int saciado = 600;

	public GambaMantis(final EntityType<? extends GambaMantis> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.ARMOR, 6.0).add(Attributes.FOLLOW_RANGE, 14.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	/** Para las pruebas: con el estómago vacío. */
	public void hambrienta() { this.saciado = 0; }

	public static boolean concha(final LivingEntity e) {
		return e instanceof CangrejoErmitano || e instanceof Bogavante || e instanceof Cangrejo && e.getBbWidth() < 0.9F;
	}

	@Override
	protected void objetivosPropios() {
		super.objetivosPropios();
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && e.isInWater() && concha(e)));
	}

	/** Pega tan rápido que el agua hierve: burbujas, un fogonazo y crac. */
	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		Vec3 p = objetivo.position().add(0, objetivo.getBbHeight() * 0.5, 0);
		level.sendParticles(ParticleTypes.BUBBLE_POP, p.x, p.y, p.z, 14, 0.2, 0.2, 0.2, 0.05);
		level.sendParticles(ParticleTypes.CRIT, p.x, p.y, p.z, 8, 0.15, 0.15, 0.15, 0.3);
		this.playSound(SoundEvents.SHIELD_BLOCK.value(), 0.5F, 1.8F);
		if (concha(objetivo)) {
			this.animacionEspecial(ESP_PUNETAZOS);
			this.playSound(SoundEvents.TURTLE_EGG_BREAK, 0.9F, 0.7F);
			level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.NAUTILUS_SHELL), p.x, p.y, p.z, 12, 0.15, 0.15, 0.15, 0.08);
			AttributeInstance dura = objetivo.getAttribute(Attributes.ARMOR);
			if (dura != null) {
				dura.setBaseValue(0);   // concha rota: el siguiente golpe ya no lo para nada
			}
		}
		if (!objetivo.isAlive()) {
			this.saciado = 3000 + this.random.nextInt(3000);
			this.heal(4.0F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 14) {
			this.empezarAccion(BARRER_ANTENAS, 100);
		} else if (dado < 36) {
			this.empezarAccion(BOXEAR, 82);
		} else if (dado < 50) {
			this.empezarAccion(CAVAR, 100);
		} else if (dado < 60) {
			this.empezarAccion(VENTILAR_COLA, 108);
		} else if (dado < 80) {
			this.empezarAccion(GIRAR_OJOS, 110);
		} else if (dado < 88) {
			this.empezarAccion(ENCOGERSE, 140);
		} else {
			this.empezarAccion(ABANICO, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOXEAR && (pasados == 18 || pasados == 32 || pasados == 54)) {
			this.playSound(SoundEvents.TRIPWIRE_CLICK_ON, 0.5F, 1.3F);
			Vec3 p = this.position().add(Vec3.directionFromRotation(0, this.yBodyRot).scale(0.7));
			level.sendParticles(ParticleTypes.BUBBLE_POP, p.x, p.y + 0.3, p.z, 6, 0.08, 0.08, 0.08, 0.02);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 0.95; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
