package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CabraMontesLayer {
	private CabraMontesLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.375F, -4.5F, -6.5F, 7.0F, 9.0F, 7.0F)
				.texOffs(28, 0).addBox(-3.25F, -4.0F, 0.0F, 6.5F, 8.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(33, 26).addBox(-0.75F, -0.25F, -0.5F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.25F, 6.75F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(55, 0).addBox(-2.125F, -7.0F, -2.0F, 4.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -5.0F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-2.375F, -3.0F, -3.75F, 5.0F, 5.0F, 5.0F)
				.texOffs(52, 16).addBox(-1.5F, -1.25F, -7.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(96, 16).addBox(-0.875F, 1.75F, -5.75F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -6.25F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(38, 26).addBox(-0.75F, -3.0F, -0.5F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.1F, -1.8F, 0.3F, 0.0F, 0.1745F, -1.2566F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 26).addBox(-0.75F, -3.0F, -0.5F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.1F, -1.8F, 0.3F, 0.0F, -0.1745F, 1.2566F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(66, 16).addBox(-0.875F, -4.25F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-1.35F, -2.8F, -0.8F, -0.384F, 0.0F, -0.2094F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_mid", CubeListBuilder.create()
				.texOffs(82, 16).addBox(-0.75F, -4.25F, -0.9F, 1.5F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.1F, -0.6632F, 0.0F, -0.0698F));
		PartDefinition p9 = p8.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(104, 16).addBox(-0.55F, -3.75F, -0.6F, 1.0F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.1F, -0.6981F, 0.0F, -0.0698F));
		PartDefinition p10 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(74, 16).addBox(-0.875F, -4.25F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(1.35F, -2.8F, -0.8F, -0.384F, 0.0F, 0.2094F));
		PartDefinition p11 = p10.addOrReplaceChild("left_horn_mid", CubeListBuilder.create()
				.texOffs(89, 16).addBox(-0.75F, -4.25F, -0.9F, 1.5F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.1F, -0.6632F, 0.0F, 0.0698F));
		PartDefinition p12 = p11.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(109, 16).addBox(-0.55F, -3.75F, -0.6F, 1.0F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.1F, -0.6981F, 0.0F, 0.0698F));
		PartDefinition p13 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-1.375F, -3.5F, -1.75F, 3.0F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(-2.2F, 14.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 16).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(114, 16).addBox(-1.25F, 0.0F, -1.4F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(114, 0).addBox(-1.375F, -3.5F, -1.75F, 3.0F, 7.0F, 3.5F),
			PartPose.offsetAndRotation(2.2F, 14.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 16).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.25F, 0.0F, -1.4F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(73, 0).addBox(-1.45F, -3.75F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-2.1F, 14.0F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 16).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 26).addBox(-1.25F, 0.0F, -1.4F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(87, 0).addBox(-1.45F, -3.75F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(2.1F, 14.0F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(44, 16).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 26).addBox(-1.25F, 0.0F, -1.4F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
