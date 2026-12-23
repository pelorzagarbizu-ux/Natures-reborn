package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MonstruoGilaLayer {
	private MonstruoGilaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.5F, -1.75F, -4.75F, 5.0F, 4.0F, 4.0F)
				.texOffs(0, 0).addBox(-3.05F, -2.1F, -1.1F, 6.0F, 4.5F, 4.0F)
				.texOffs(16, 9).addBox(-2.5F, -1.75F, 2.75F, 5.0F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.875F, -1.5F, -0.4F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 5.0F, -0.0873F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(31, 9).addBox(-1.7F, -1.4F, -0.25F, 3.5F, 3.0F, 3.0F)
				.texOffs(0, 25).addBox(-1.125F, -1.0F, 2.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2.375F, -1.75F, -3.25F, 5.0F, 3.0F, 4.0F)
				.texOffs(44, 16).addBox(-1.95F, 0.1F, -4.6F, 4.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(44, 9).addBox(-1.875F, -0.1F, -4.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(6, 25).addBox(-0.25F, 0.0F, -1.25F, 0.5F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-2.3025F, -0.935F, -1.02F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, 20.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 21).addBox(-1.95F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, -0.015F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 21).addBox(-2.375F, 0.0F, -1.635F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(11, 16).addBox(-1.0925F, -0.935F, -1.02F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, 20.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(58, 21).addBox(0.25F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, -0.015F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 21).addBox(0.125F, 0.0F, -1.635F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 16).addBox(-2.37F, -0.99F, -1.08F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, 20.75F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 21).addBox(-2.0F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, -0.06F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-2.45F, 0.0F, -1.64F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(33, 16).addBox(-1.16F, -0.99F, -1.08F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, 20.75F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 21).addBox(0.2F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.425F, -0.06F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 21).addBox(0.05F, 0.0F, -1.64F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.025F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
