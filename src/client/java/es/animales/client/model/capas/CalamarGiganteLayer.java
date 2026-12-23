package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CalamarGiganteLayer {
	private CalamarGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.4F, -4.5F, 9.0F, 9.0F, 9.0F)
				.texOffs(100, 0).addBox(-3.75F, -3.75F, 4.25F, 7.5F, 7.5F, 6.5F)
				.texOffs(63, 29).addBox(-2.5F, -2.6F, 10.25F, 5.0F, 5.0F, 5.0F)
				.texOffs(74, 40).addBox(-1.375F, -1.4F, 15.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-3.25F, -3.0F, -4.75F, 6.5F, 6.0F, 5.0F)
				.texOffs(86, 40).addBox(-5.25F, -2.4F, -4.25F, 2.5F, 2.5F, 3.5F)
				.texOffs(98, 40).addBox(2.75F, -2.4F, -4.25F, 2.5F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.4F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(23, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(1.9401F, 1.4036F, -4.6F, 0.0F, 0.0F, 1.9635F));
		PartDefinition p4 = p3.addOrReplaceChild("tip0", CubeListBuilder.create()
				.texOffs(110, 40).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("end0", CubeListBuilder.create()
				.texOffs(88, 47).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(44, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(0.8036F, 2.5401F, -4.6F, 0.0F, 0.0F, 2.7489F));
		PartDefinition p7 = p6.addOrReplaceChild("tip1", CubeListBuilder.create()
				.texOffs(0, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("end1", CubeListBuilder.create()
				.texOffs(98, 47).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p2.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(65, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(-0.8036F, 2.5401F, -4.6F, 0.0F, 0.0F, 3.5343F));
		PartDefinition p10 = p9.addOrReplaceChild("tip2", CubeListBuilder.create()
				.texOffs(11, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("end2", CubeListBuilder.create()
				.texOffs(108, 47).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p2.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(86, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(-1.9401F, 1.4036F, -4.6F, 0.0F, 0.0F, 4.3197F));
		PartDefinition p13 = p12.addOrReplaceChild("tip3", CubeListBuilder.create()
				.texOffs(22, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("end3", CubeListBuilder.create()
				.texOffs(118, 47).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p2.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(107, 18).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(-1.9401F, -0.2036F, -4.6F, 0.0F, 0.0F, 5.1051F));
		PartDefinition p16 = p15.addOrReplaceChild("tip4", CubeListBuilder.create()
				.texOffs(33, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("end4", CubeListBuilder.create()
				.texOffs(0, 53).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p2.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(-0.8036F, -1.3401F, -4.6F, 0.0F, 0.0F, 5.8905F));
		PartDefinition p19 = p18.addOrReplaceChild("tip5", CubeListBuilder.create()
				.texOffs(44, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("end5", CubeListBuilder.create()
				.texOffs(10, 53).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p2.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(21, 29).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(0.8036F, -1.3401F, -4.6F, 0.0F, 0.0F, 6.6759F));
		PartDefinition p22 = p21.addOrReplaceChild("tip6", CubeListBuilder.create()
				.texOffs(55, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("end6", CubeListBuilder.create()
				.texOffs(20, 53).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p2.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(42, 29).addBox(-0.875F, -0.9F, -8.0F, 2.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(1.9401F, -0.2036F, -4.6F, 0.0F, 0.0F, 7.4613F));
		PartDefinition p25 = p24.addOrReplaceChild("tip7", CubeListBuilder.create()
				.texOffs(66, 47).addBox(-0.625F, -0.6F, -4.25F, 1.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -7.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("end7", CubeListBuilder.create()
				.texOffs(30, 53).addBox(-0.425F, -0.4F, -4.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p2.addOrReplaceChild("right_tentacle", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-0.4F, -0.4F, -11.0F, 1.0F, 1.0F, 15.0F),
			PartPose.offsetAndRotation(-0.9F, 0.6F, -4.8F, 0.0F, 0.0873F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("right_tentacle_mid", CubeListBuilder.create()
				.texOffs(83, 29).addBox(-0.35F, -0.35F, -9.0F, 0.5F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -10.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("right_club", CubeListBuilder.create()
				.texOffs(46, 40).addBox(-1.125F, -0.55F, -4.75F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = p2.addOrReplaceChild("left_tentacle", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-0.4F, -0.4F, -11.0F, 1.0F, 1.0F, 15.0F),
			PartPose.offsetAndRotation(0.9F, 0.6F, -4.8F, 0.0F, -0.0873F, 0.0F));
		PartDefinition p31 = p30.addOrReplaceChild("left_tentacle_mid", CubeListBuilder.create()
				.texOffs(102, 29).addBox(-0.35F, -0.35F, -9.0F, 0.5F, 0.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -10.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p32 = p31.addOrReplaceChild("left_club", CubeListBuilder.create()
				.texOffs(60, 40).addBox(-1.125F, -0.55F, -4.75F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p33 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-5.5F, -0.4F, -1.0F, 5.5F, 1.0F, 6.0F)
				.texOffs(40, 53).addBox(-3.75F, -0.35F, 4.5F, 4.0F, 0.5F, 3.0F)
				.texOffs(68, 53).addBox(-3.5F, -0.35F, -2.75F, 3.5F, 0.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, -0.75F, 10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(23, 40).addBox(0.0F, -0.4F, -1.0F, 5.5F, 1.0F, 6.0F)
				.texOffs(54, 53).addBox(0.0F, -0.35F, 4.5F, 4.0F, 0.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(79, 53).addBox(0.0F, -0.35F, -2.75F, 3.5F, 0.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.2F, -0.75F, 10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p35 = p1.addOrReplaceChild("siphon", CubeListBuilder.create()
				.texOffs(77, 47).addBox(-1.25F, -1.0F, -2.25F, 2.5F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.6F, -4.2F, 0.2094F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
