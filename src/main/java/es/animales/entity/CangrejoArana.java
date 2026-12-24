package es.animales.entity;

import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Cangrejo araña gigante: patas de metro y medio y mucha calma. Barrendero oficial del fondo del mar.
 */
public class CangrejoArana extends FondoBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.4F, 0.02F);
	public static final int AMENAZAR = 1, GIRAR_OJOS = 2, PICOTEAR = 3, TAMBORILEAR = 4, AGACHARSE = 5, ESTIRARSE = 6;
	public static final int ESP_AMENAZA = 0;
	private int aviso, espera = 100;

	public CangrejoArana(final EntityType<? extends CangrejoArana> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.15).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.ARMOR, 8.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.8).add(Attributes.STEP_HEIGHT, 1.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** Para las pruebas: a barrer ya. */
	public void impaciente() { this.espera = 0; }

	@Override
	protected void objetivosPropios() {
		super.objetivosPropios();
		this.goalSelector.addGoal(4, new BarrerGoal());
	}

	/** Recoge la comida que cae al fondo y se la come sin prisa. */
	private final class BarrerGoal extends Goal {
		private @Nullable ItemEntity resto;
		private int intentos;

		BarrerGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			CangrejoArana yo = CangrejoArana.this;
			if (yo.espera > 0 || yo.getTarget() != null) {
				return false;
			}
			yo.espera = 40;
			this.resto = yo.level().getEntitiesOfClass(ItemEntity.class, yo.getBoundingBox().inflate(10, 5, 10), i -> i.isAlive() && (i.getItem().has(DataComponents.FOOD) || i.getItem().is(ItemTags.FISHES)))
				.stream().min(Comparator.comparingDouble(yo::distanceToSqr)).orElse(null);
			return this.resto != null;
		}

		@Override public void start() { this.intentos = 0; CangrejoArana.this.terminarAccion(); }

		@Override public boolean canContinueToUse() { return this.resto != null && this.resto.isAlive() && this.intentos < 300 && CangrejoArana.this.getTarget() == null; }

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			CangrejoArana yo = CangrejoArana.this;
			if (this.resto == null) {
				return;   // ya acabó; el objetivo se cierra en el siguiente repaso
			}
			this.intentos++;
			yo.getLookControl().setLookAt(this.resto);
			if (this.intentos % 10 == 1) {
				yo.getNavigation().moveTo(this.resto.getX(), yo.getY(), this.resto.getZ(), 1.2);   // lo que flota lo coge con los brazos
			}
			Vec3 d = this.resto.position().subtract(yo.position());
			if (d.horizontalDistanceSqr() < 6.0 && d.y > -2 && d.y < 5) {
				this.resto.getItem().shrink(1);
				if (this.resto.getItem().isEmpty()) {
					this.resto.discard();
				}
				yo.heal(3.0F);
				yo.playSound(SoundEvents.GENERIC_EAT.value(), 0.5F, 0.8F);
				yo.empezarAccion(PICOTEAR, 120);
				yo.espera = 200;
				this.resto = null;
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 14) {
			this.empezarAccion(AMENAZAR, 110);
		} else if (dado < 32) {
			this.empezarAccion(GIRAR_OJOS, 100);
		} else if (dado < 58) {
			this.empezarAccion(PICOTEAR, 120);
		} else if (dado < 72) {
			this.empezarAccion(TAMBORILEAR, 100);
		} else if (dado < 84) {
			this.empezarAccion(AGACHARSE, 140);
		} else {
			this.empezarAccion(ESTIRARSE, 130);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TAMBORILEAR && pasados > 8 && pasados < 90 && pasados % 8 == 0) {
			this.playSound(SoundEvents.TRIPWIRE_CLICK_ON, 0.25F, 0.6F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.1; case 2 -> 0.9; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.espera > 0) {
			this.espera--;
		}
		if (this.aviso > 0) {
			this.aviso--;
		} else if (this.tickCount % 20 == 0 && this.accion() == 0) {   // te enseña los brazos, por si acaso
			Player p = level.getNearestPlayer(this, 3.5);
			if (p != null && !p.isSpectator() && !p.isCreative()) {
				this.lookAt(p, 60F, 30F);
				this.animacionEspecial(ESP_AMENAZA);
				this.aviso = 300;
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
