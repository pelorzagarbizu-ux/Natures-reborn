package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiempiesGiganteLayer {
	private CiempiesGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -1.5F, -9.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, -6.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, 3.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, 6.0F, 4.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 22.8029F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(40, 0).addBox(-1.5F, -1.0F, 3.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(52, 0).addBox(-1.5F, -0.5F, 6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 6).addBox(0.5F, -0.5F, 6.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(8, 6).addBox(-1.5F, 0.5F, -4.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(14, 6).addBox(0.5F, 0.5F, -4.5F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 22.9029F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_antenna", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-0.25F, -0.25F, -5.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-1.0F, -1.0F, -2.8F, -0.1396F, -0.384F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("left_antenna", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-0.25F, -0.25F, -5.0F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(1.0F, -1.0F, -2.8F, -0.1396F, 0.384F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_front_leg_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_front_leg_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		PartDefinition p10 = root.addOrReplaceChild("right_leg_a", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("right_leg_a_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p12 = root.addOrReplaceChild("left_leg_a", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("left_leg_a_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		PartDefinition p14 = root.addOrReplaceChild("right_leg_b", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("right_leg_b_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p16 = root.addOrReplaceChild("left_leg_b", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("left_leg_b_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		PartDefinition p18 = root.addOrReplaceChild("right_leg_c", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("right_leg_c_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p20 = root.addOrReplaceChild("left_leg_c", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("left_leg_c_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		PartDefinition p22 = root.addOrReplaceChild("right_leg_d", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("right_leg_d_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p24 = root.addOrReplaceChild("left_leg_d", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("left_leg_d_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		PartDefinition p26 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-2.0F, 23.5029F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("right_hind_leg_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(-4.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2094F, 0.4363F));
		PartDefinition p28 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(),
			PartPose.offsetAndRotation(2.0F, 23.5029F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("left_hind_leg_s", CubeListBuilder.create()
				.texOffs(24, 6).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(20, 6).addBox(3.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2094F, -0.4363F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
