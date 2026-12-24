package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;

/**
 * Rana dardo: preciosa y venenosa. Quien la toca se arrepiente; y si le acercas una flecha, sale envenenada.
 */
public class RanaDardo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.FROG_HURT, SoundEvents.FROG_DEATH, null, 1.8F, 0.1F);
	public static final int CROAR = 1, OTEAR = 2, LIMPIARSE_OJO = 3, ESTIRAR_PATAS = 4, HINCHARSE = 5, DESCANSAR = 6, PRESUMIR = 7;
	private int veneno;

	public RanaDardo(final EntityType<? extends RanaDardo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.22);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** Con solo rozarla. */
	@Override
	public void playerTouch(final Player player) {
		super.playerTouch(player);
		if (this.level() instanceof ServerLevel && !this.isBaby() && !player.isCreative() && !player.isSpectator() && this.tickCount % 10 == 0) {
			this.envenenar(player, 60);
		}
	}

	public void envenenar(final LivingEntity quien, final int ticks) { quien.addEffect(new MobEffectInstance(MobEffects.POISON, ticks, 0), this); }

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		if (source.getDirectEntity() instanceof LivingEntity a && a != this) {   // el que muerde, repite poco
			this.envenenar(a, 120);
		}
		return super.hurtServer(level, source, damage);
	}

	/** El truco de siempre: la punta de la flecha por el lomo. */
	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		ItemStack flecha = player.getItemInHand(hand);
		if (flecha.is(Items.ARROW) && !this.isBaby() && this.veneno <= 0) {
			if (this.level() instanceof ServerLevel level) {
				this.veneno = 1200;
				flecha.consume(1, player);
				ItemStack mojada = PotionContents.createItemStack(Items.TIPPED_ARROW, Potions.POISON);
				if (!player.getInventory().add(mojada)) {
					this.spawnAtLocation(level, mojada);
				}
				this.llamar("voz", 0.8F);
			}
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(CROAR, 100);
		} else if (dado < 40) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado < 52) {
			this.empezarAccion(LIMPIARSE_OJO, 100);
		} else if (dado < 64) {
			this.empezarAccion(ESTIRAR_PATAS, 110);
		} else if (dado < 76) {
			this.empezarAccion(HINCHARSE, 110);
		} else if (dado < 88) {
			this.empezarAccion(DESCANSAR, 140);
		} else {
			this.empezarAccion(PRESUMIR, 84);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CROAR && pasados % 25 == 3 && pasados > 8 && pasados < 88) {
			this.llamar("voz", 0.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 64 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.85; case 2 -> 0.9; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.veneno > 0) {
			this.veneno--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
