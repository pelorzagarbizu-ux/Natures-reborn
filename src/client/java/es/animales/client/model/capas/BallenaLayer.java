package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BallenaLayer {
	private BallenaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-9.5F, -7.5F, -12.0F, 19.0F, 17.0F, 13.5F)
				.texOffs(65, 0).addBox(-8.0F, -6.75F, 1.25F, 16.0F, 14.0F, 10.5F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-8.0F, -5.75F, -11.5F, 16.0F, 7.5F, 12.0F)
				.texOffs(140, 31).addBox(-5.75F, -4.6F, -15.5F, 11.5F, 6.0F, 4.5F)
				.texOffs(90, 31).addBox(-6.25F, 1.0F, -14.0F, 12.5F, 2.0F, 12.5F)
				.texOffs(239, 51).addBox(-5.75F, -6.6F, -4.0F, 1.5F, 1.0F, 1.5F)
				.texOffs(245, 51).addBox(4.25F, -6.6F, -4.5F, 1.5F, 1.0F, 1.5F)
				.texOffs(0, 60).addBox(-3.75F, -6.6F, -8.0F, 1.5F, 1.0F, 1.5F)
				.texOffs(6, 60).addBox(2.25F, -6.6F, -8.5F, 1.5F, 1.0F, 1.5F)
				.texOffs(12, 60).addBox(-0.75F, -6.6F, -6.0F, 1.5F, 1.0F, 1.5F)
				.texOffs(18, 60).addBox(-6.75F, -6.6F, -8.5F, 1.5F, 1.0F, 1.5F)
				.texOffs(24, 60).addBox(5.25F, -6.6F, -9.0F, 1.5F, 1.0F, 1.5F)
				.texOffs(30, 60).addBox(-0.75F, -6.6F, -10.5F, 1.5F, 1.0F, 1.5F)
				.texOffs(42, 60).addBox(-3.625F, -5.4F, -13.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 60).addBox(2.375F, -5.4F, -13.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 60).addBox(-0.625F, -5.4F, -14.8F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -11.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(165, 0).addBox(-8.625F, -0.25F, -12.5F, 17.0F, 7.0F, 13.0F)
				.texOffs(0, 51).addBox(-6.5F, 0.0F, -16.0F, 13.0F, 5.0F, 4.0F)
				.texOffs(36, 60).addBox(-3.75F, 4.4F, -16.5F, 1.5F, 1.5F, 1.5F)
				.texOffs(54, 60).addBox(2.775F, 3.4F, -16.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(110, 51).addBox(-1.25F, -1.75F, -2.0F, 2.5F, 2.5F, 5.0F)
				.texOffs(229, 51).addBox(-0.875F, -2.75F, 0.0F, 2.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -6.25F, 9.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(118, 0).addBox(-5.75F, -5.0F, -1.0F, 11.5F, 10.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 11.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(56, 31).addBox(-3.25F, -3.375F, -0.5F, 6.5F, 7.0F, 10.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_fluke", CubeListBuilder.create()
				.texOffs(34, 51).addBox(-12.5F, -0.75F, 0.0F, 13.0F, 1.5F, 6.0F)
				.texOffs(187, 51).addBox(-13.6F, -0.6F, 2.7F, 6.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.384F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("left_fluke", CubeListBuilder.create()
				.texOffs(72, 51).addBox(-0.5F, -0.78F, 0.0F, 13.0F, 1.5F, 6.0F)
				.texOffs(208, 51).addBox(7.15F, -0.6F, 2.7F, 6.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.384F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(172, 31).addBox(-11.0F, -0.875F, 0.0F, 11.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(-8.75F, 5.0F, -9.5F, 0.0F, 0.4538F, -0.4189F));
		PartDefinition p11 = p10.addOrReplaceChild("right_fin_tip", CubeListBuilder.create()
				.texOffs(125, 51).addBox(-10.0F, -0.7F, 0.0F, 10.0F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(-10.6F, 0.0F, 0.7F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(208, 31).addBox(0.0F, -0.875F, 0.0F, 11.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(8.75F, 5.0F, -9.5F, 0.0F, -0.4538F, 0.4189F));
		PartDefinition p13 = p12.addOrReplaceChild("left_fin_tip", CubeListBuilder.create()
				.texOffs(156, 51).addBox(0.0F, -0.7F, 0.0F, 10.0F, 1.5F, 5.5F),
			PartPose.offsetAndRotation(10.6F, 0.0F, 0.7F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 64);
	}
}
