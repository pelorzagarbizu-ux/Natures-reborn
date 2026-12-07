package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Lobo ártico: agresivo y en manada. Caza de noche, aúlla a la luna y si atacas a uno vienen todos. */
public class LoboArtico extends AnimalBase {
	public static final int ESP_AULLAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH,
		null, 0.55F, 0.0F);

	public LoboArtico(final EntityType<? extends LoboArtico> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.45; }

	private static boolean esDeNoche(final Level level) {
		return level.getSkyDarken() >= 4;
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return esDeNoche(level);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_AULLAR, 60, 800, m -> esDeNoche(m.level()),
			m -> { if (m.tickCount % 60 == 10) m.playSound(SoundEvents.FOX_SCREECH, 3.0F, 0.45F); }));
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MUTTON) || s.is(Items.BEEF) || s.is(Items.RABBIT);
	}
}
