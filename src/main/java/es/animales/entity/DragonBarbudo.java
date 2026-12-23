package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Dragón barbudo: saluda con la mano, toma el sol y, si le das grillos, se te sube al hombro.
 */
public class DragonBarbudo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, null, 1.5F, 0.05F);
	public static final int SALUDAR = 1, CABECEAR = 2, SACAR_LA_BARBA = 3, OLISQUEAR = 4, ESTIRARSE = 5, TOMAR_EL_SOL = 6;
	private int esperaSaludo;

	public DragonBarbudo(final EntityType<? extends DragonBarbudo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.ATTACK_DAMAGE, 2.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ModItems.GRILLO); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.36, 1.36, 0); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.3, true));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, GrilloCueva.class, 40, true, false,
			(e, l) -> !this.isBaby() && !this.isOrderedToSit()));
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(SALUDAR, 94);
		} else if (dado < 42) {
			this.empezarAccion(CABECEAR, 100);
		} else if (dado < 58) {
			this.empezarAccion(SACAR_LA_BARBA, 76);
		} else if (dado < 70) {
			this.empezarAccion(OLISQUEAR, 100);
		} else if (dado < 80) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(TOMAR_EL_SOL, 200);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.06; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// saluda a quien se acerca
		if (this.accion() == 0 && this.onGround() && !this.isOrderedToSit() && !this.subidoAlDueno() && this.getTarget() == null && this.tickCount > this.esperaSaludo && this.tickCount % 20 == 0) {
			Player p = level.getNearestPlayer(this, 5);
			if (p != null && !p.isSpectator()) {
				this.esperaSaludo = this.tickCount + 900 + this.random.nextInt(900);
				this.lookAt(p, 180F, 30F);
				this.empezarAccion(SALUDAR, 94);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO) || s.is(Items.DANDELION);
	}
}
