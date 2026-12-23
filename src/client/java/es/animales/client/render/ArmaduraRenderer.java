package es.animales.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import es.animales.AnimalesMod;
import es.animales.ModItems;
import es.animales.client.model.capas.*;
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
 * Dibuja las armaduras del mod con su propio modelo humanoide, hecho a medida (GENERADO por tools/gen/armaduras_hd.py):
 * uno para casco, peto y botas y otro para las piernas. Las piezas siguen a la cabeza, el cuerpo, los brazos y las piernas.
 */
public class ArmaduraRenderer implements ArmorRenderer {
	private final HumanoidModel<HumanoidRenderState> exterior;
	private final HumanoidModel<HumanoidRenderState> interior;
	private final Identifier texExterior;
	private final Identifier texInterior;

	public ArmaduraRenderer(final EntityRendererProvider.Context ctx, final String nombre, final boolean piernas) {
		this.exterior = new HumanoidModel<>(ctx.bakeLayer(capa(nombre)));
		this.interior = piernas ? new HumanoidModel<>(ctx.bakeLayer(capa(nombre + "_piernas"))) : this.exterior;
		this.texExterior = AnimalesMod.id("textures/entity/equipment/humanoid/" + nombre + ".png");
		this.texInterior = piernas ? AnimalesMod.id("textures/entity/equipment/humanoid_leggings/" + nombre + ".png") : this.texExterior;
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
			RenderTypes.armorCutoutNoCull(piernas ? this.texInterior : this.texExterior), luz, OverlayTexture.NO_OVERLAY, s.outlineColor);
	}

	private static void juego(final String nombre, final Supplier<LayerDefinition> capa, final Supplier<LayerDefinition> piernas, final net.minecraft.world.level.ItemLike... piezas) {
		ModelLayerRegistry.registerModelLayer(capa(nombre), capa::get);
		if (piernas != null) {
			ModelLayerRegistry.registerModelLayer(capa(nombre + "_piernas"), piernas::get);
		}
		ArmorRenderer.register(ctx -> new ArmaduraRenderer(ctx, nombre, piernas != null), piezas);
	}

	public static void registrar() {
		juego("polar", ArmaduraPolarLayer::create, ArmaduraPolarPiernasLayer::create, ModItems.CASCO_POLAR, ModItems.PETO_POLAR, ModItems.PANTALON_POLAR, ModItems.BOTAS_POLAR);
		juego("sabana", ArmaduraSabanaLayer::create, ArmaduraSabanaPiernasLayer::create, ModItems.CASCO_SABANA, ModItems.PETO_SABANA, ModItems.PANTALON_SABANA, ModItems.BOTAS_SABANA);
		juego("escamas", ArmaduraEscamasLayer::create, ArmaduraEscamasPiernasLayer::create, ModItems.CASCO_ESCAMAS, ModItems.PETO_ESCAMAS, ModItems.PANTALON_ESCAMAS, ModItems.BOTAS_ESCAMAS);
		juego("coloso", ArmaduraColosoLayer::create, ArmaduraColosoPiernasLayer::create, ModItems.CASCO_COLOSO, ModItems.PETO_COLOSO, ModItems.PANTALON_COLOSO, ModItems.BOTAS_COLOSO);
		juego("plumas", ArmaduraPlumasLayer::create, null, ModItems.BOTAS_PLUMAS);
	}
}
