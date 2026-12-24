package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TuataraLayer {
	private TuataraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(19, 0).addBox(-2.375F, -1.9F, -4.75F, 5.0F, 4.5F, 4.0F)
				.texOffs(0, 0).addBox(-2.75F, -2.1F, -0.75F, 5.5F, 5.0F, 4.0F)
				.texOffs(15, 9).addBox(-2.25F, -1.7F, 3.0F, 4.5F, 4.0F, 2.5F)
				.texOffs(12, 27).addBox(-0.3F, -3.05F, -4.2F, 0.5F, 2.0F, 0.5F)
				.texOffs(14, 27).addBox(-0.3F, -3.4F, -2.9F, 0.5F, 2.0F, 0.5F)
				.texOffs(16, 27).addBox(-0.3F, -3.05F, -1.6F, 0.5F, 2.0F, 0.5F)
				.texOffs(18, 27).addBox(-0.3F, -3.4F, -0.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(20, 27).addBox(-0.3F, -3.05F, 1.0F, 0.5F, 2.0F, 0.5F)
				.texOffs(22, 27).addBox(-0.3F, -3.4F, 2.3F, 0.5F, 2.0F, 0.5F)
				.texOffs(24, 27).addBox(-0.3F, -3.05F, 3.6F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 19.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.7F, -1.6F, -0.4F, 3.5F, 3.5F, 4.0F)
				.texOffs(26, 27).addBox(-0.3F, -2.175F, 0.3F, 0.5F, 1.5F, 0.5F)
				.texOffs(28, 27).addBox(-0.3F, -2.4F, 1.6F, 0.5F, 1.5F, 0.5F)
				.texOffs(30, 27).addBox(-0.3F, -2.175F, 2.9F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 5.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(29, 9).addBox(-1.25F, -1.25F, -0.25F, 2.5F, 2.5F, 4.0F)
				.texOffs(32, 27).addBox(-0.3F, -1.7625F, 0.3F, 0.5F, 1.0F, 0.5F)
				.texOffs(34, 27).addBox(-0.3F, -1.95F, 1.6F, 0.5F, 1.0F, 0.5F)
				.texOffs(36, 27).addBox(-0.3F, -1.7625F, 2.9F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(42, 9).addBox(-0.75F, -0.9F, -0.25F, 1.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 3.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-2.375F, -2.1F, -3.25F, 5.0F, 3.5F, 4.0F)
				.texOffs(48, 17).addBox(-1.75F, -0.5F, -4.75F, 3.5F, 2.0F, 2.0F)
				.texOffs(42, 27).addBox(-0.25F, -2.35F, -1.6F, 0.5F, 0.5F, 0.5F)
				.texOffs(0, 23).addBox(-1.625F, 1.2F, -1.75F, 3.0F, 1.5F, 2.0F)
				.texOffs(38, 27).addBox(-0.3F, -2.75F, -0.9F, 0.5F, 1.5F, 0.5F)
				.texOffs(40, 27).addBox(-0.3F, -3.0F, 0.4F, 0.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 18.75F, -4.5F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(11, 17).addBox(-1.7F, 0.0F, -4.0F, 3.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(26, 17).addBox(-2.34F, -0.88F, -0.96F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-2.0F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.03F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 23).addBox(-2.475F, 0.0F, -1.63F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(37, 17).addBox(-1.02F, -0.88F, -0.96F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 27).addBox(0.4F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.03F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(39, 23).addBox(0.225F, 0.0F, -1.63F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(53, 9).addBox(-2.4413F, -0.9625F, -1.05F, 3.5F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(-2.1F, 20.0F, 3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 23).addBox(-2.075F, -1.0F, -0.75F, 2.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, -0.0375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-2.55F, 0.0F, -1.6875F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.1212F, -0.9625F, -1.05F, 3.5F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(2.1F, 20.0F, 3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(55, 23).addBox(0.325F, -1.0F, -0.75F, 2.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, -0.0375F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 23).addBox(0.15F, 0.0F, -1.6875F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
