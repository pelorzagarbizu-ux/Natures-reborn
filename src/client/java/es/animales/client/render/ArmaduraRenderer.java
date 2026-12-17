package es.animales.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import es.animales.AnimalesMod;
import es.animales.ModItems;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/**
 * Dibuja las armaduras del mod con su propio modelo: la malla de armadura de Minecraft más piezas 3D extra
 * (cuernos, melena, mandíbula, orejas, hombreras, punteras...) que siguen a la cabeza, el cuerpo, los brazos y las piernas.
 */
public class ArmaduraRenderer implements ArmorRenderer {
	private static final ModelLayerLocation INTERIOR = new ModelLayerLocation(AnimalesMod.id("armadura_interior"), "main");

	private final HumanoidModel<HumanoidRenderState> exterior;
	private final HumanoidModel<HumanoidRenderState> interior;
	private final Identifier texExterior;
	private final Identifier texInterior;

	public ArmaduraRenderer(final EntityRendererProvider.Context ctx, final String nombre) {
		this.exterior = new HumanoidModel<>(ctx.bakeLayer(capa(nombre)));
		this.interior = new HumanoidModel<>(ctx.bakeLayer(INTERIOR));
		this.texExterior = AnimalesMod.id("textures/entity/equipment/humanoid/" + nombre + ".png");
		this.texInterior = AnimalesMod.id("textures/entity/equipment/humanoid_leggings/" + nombre + ".png");
	}

	private static ModelLayerLocation capa(final String nombre) {
		return new ModelLayerLocation(AnimalesMod.id("armadura_" + nombre), "main");
	}

	@Override
	public void render(final PoseStack pose, final SubmitNodeCollector col, final ItemStack stack, final HumanoidRenderState s,
			final EquipmentSlot slot, final int luz, final HumanoidModel<HumanoidRenderState> contexto) {
		boolean piernas = slot == EquipmentSlot.LEGS;
		HumanoidModel<HumanoidRenderState> m = piernas ? this.interior : this.exterior;
		m.head.visible = slot == EquipmentSlot.HEAD;
		m.hat.visible = slot == EquipmentSlot.HEAD;
		m.body.visible = slot == EquipmentSlot.CHEST || piernas;
		m.rightArm.visible = slot == EquipmentSlot.CHEST;
		m.leftArm.visible = slot == EquipmentSlot.CHEST;
		m.rightLeg.visible = piernas || slot == EquipmentSlot.FEET;
		m.leftLeg.visible = piernas || slot == EquipmentSlot.FEET;
		ArmorRenderer.submitTransformCopyingModel(contexto, s, m, s, false, col, pose,
			RenderTypes.armorCutoutNoCull(piernas ? this.texInterior : this.texExterior), luz, OverlayTexture.NO_OVERLAY, -1);
	}

	private static void juego(final String nombre, final Supplier<LayerDefinition> capa, final net.minecraft.world.level.ItemLike... piezas) {
		ModelLayerRegistry.registerModelLayer(capa(nombre), capa::get);
		ArmorRenderer.register(ctx -> new ArmaduraRenderer(ctx, nombre), piezas);
	}

	public static void registrar() {
		ModelLayerRegistry.registerModelLayer(INTERIOR, ArmadurasModelos::interior);
		juego("polar", ArmadurasModelos::polar, ModItems.CASCO_POLAR, ModItems.PETO_POLAR, ModItems.PANTALON_POLAR, ModItems.BOTAS_POLAR);
		juego("sabana", ArmadurasModelos::sabana, ModItems.CASCO_SABANA, ModItems.PETO_SABANA, ModItems.PANTALON_SABANA, ModItems.BOTAS_SABANA);
		juego("escamas", ArmadurasModelos::escamas, ModItems.CASCO_ESCAMAS, ModItems.PETO_ESCAMAS, ModItems.PANTALON_ESCAMAS, ModItems.BOTAS_ESCAMAS);
		juego("coloso", ArmadurasModelos::coloso, ModItems.CASCO_COLOSO, ModItems.PETO_COLOSO, ModItems.PANTALON_COLOSO, ModItems.BOTAS_COLOSO);
		juego("plumas", ArmadurasModelos::plumas, ModItems.BOTAS_PLUMAS);
	}
}
