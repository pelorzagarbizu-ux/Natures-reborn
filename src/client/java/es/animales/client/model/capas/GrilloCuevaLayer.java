package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GrilloCuevaLayer {
	private GrilloCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.0F, -5.0F, -1.0F, 6.0F, 5.0F, 6.0F)
				.texOffs(44, 0).addBox(-2.5F, -3.0F, 5.0F, 5.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 18.4F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 20).addBox(0.5F, -2.0F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(22, 11).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(34, 20).addBox(-2.2F, -1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(38, 20).addBox(1.2F, -1.8F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 20).addBox(-1.0F, 0.5F, -3.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.4F, -3.0F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(8, 11).addBox(-0.25F, -0.25F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-0.7F, -1.0F, -2.8F, -0.6109F, -0.3142F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_antenna_tip", CubeListBuilder.create()
				.texOffs(34, 11).addBox(-0.25F, -0.25F, -5.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.1745F, -0.1745F, 0.0F));
		PartDefinition p6 = p3.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(8, 11).addBox(-0.25F, -0.25F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.7F, -1.0F, -2.8F, -0.6109F, 0.3142F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("left_antenna_tip", CubeListBuilder.create()
				.texOffs(34, 11).addBox(-0.25F, -0.25F, -5.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.1745F, 0.1745F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.6F, 19.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_front_leg_f", CubeListBuilder.create()
				.texOffs(20, 20).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5236F, 0.6109F));
		PartDefinition p10 = p9.addOrReplaceChild("right_front_leg_t", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(12, 20).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg_mid", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.9F, 19.4F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("right_leg_mid_f", CubeListBuilder.create()
				.texOffs(20, 20).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0873F, 0.6109F));
		PartDefinition p13 = p12.addOrReplaceChild("right_leg_mid_t", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(12, 20).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 18.6F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("right_hind_leg_f", CubeListBuilder.create()
				.texOffs(46, 11).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.4363F, -0.5236F));
		PartDefinition p16 = p15.addOrReplaceChild("right_hind_leg_t", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.5F, -0.5F, -0.5F, 2.0F, 7.0F, 2.0F)
				.texOffs(12, 20).addBox(-1.0F, 5.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p17 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.6F, 19.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("left_front_leg_f", CubeListBuilder.create()
				.texOffs(20, 20).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5236F, -0.6109F));
		PartDefinition p19 = p18.addOrReplaceChild("left_front_leg_t", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(12, 20).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p20 = root.addOrReplaceChild("left_leg_mid", CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.9F, 19.4F, -0.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("left_leg_mid_f", CubeListBuilder.create()
				.texOffs(20, 20).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.0873F, -0.6109F));
		PartDefinition p22 = p21.addOrReplaceChild("left_leg_mid_t", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(12, 20).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition p23 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 18.6F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("left_hind_leg_f", CubeListBuilder.create()
				.texOffs(46, 11).addBox(0.0F, -0.5F, -0.5F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4363F, 0.5236F));
		PartDefinition p25 = p24.addOrReplaceChild("left_hind_leg_t", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-0.5F, -0.5F, -0.5F, 2.0F, 7.0F, 2.0F)
				.texOffs(12, 20).addBox(-1.0F, 5.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
