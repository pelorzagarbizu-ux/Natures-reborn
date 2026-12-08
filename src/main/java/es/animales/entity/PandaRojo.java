package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Panda rojo: pacífico, tímido y adorable. Mordisquea bambú y se levanta sobre las patas traseras con los brazos en
 * alto cuando se asusta. Se domestica con bambú; domesticado se te sube a los hombros y se enrosca alrededor de tu
 * cuello (agáchate y haz clic con la mano vacía; vuelve a agacharte para que se baje).
 */
public class PandaRojo extends AnimalBase {
	public static final int ESP_SUSTO = 0;
	public static final int ESP_COMER = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH,
		SoundEvents.PANDA_STEP, 1.6F, 0.05F);

	public PandaRojo(final EntityType<? extends PandaRojo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.BAMBOO); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0, 1.22, 0); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COMER, 80, 300, m -> true,
			m -> { if (m.tickCount % 15 == 0) m.playSound(SoundEvents.PANDA_EAT, 0.5F, 1.6F); }));
	}

	@Override
	public boolean hurtServer(final net.minecraft.server.level.ServerLevel level, final net.minecraft.world.damagesource.DamageSource source, final float damage) {
		boolean r = super.hurtServer(level, source, damage);
		if (r) {
			this.animacionEspecial(ESP_SUSTO);
		}
		return r;
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.subidoAlDueno() ? 1.0F : 0.0F;   // enroscado en el cuello
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BAMBOO) || s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE);
	}
}
