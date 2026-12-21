package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EscorpionLayer {
	private EscorpionLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-2.5F, -1.5F, -4.0F, 5.0F, 2.0F, 4.0F)
				.texOffs(0, 0).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 2.0F, 5.0F)
				.texOffs(22, 12).addBox(-2.5F, -1.0F, -4.4F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(44, 12).addBox(-1.5F, 0.5F, -4.8F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 12).addBox(0.5F, 0.5F, -4.8F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 0).addBox(-1.5F, 0.4F, -1.0F, 3.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 22.9812F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.0F, 0.7854F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail2", CubeListBuilder.create()
				.texOffs(20, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail3", CubeListBuilder.create()
				.texOffs(28, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail4", CubeListBuilder.create()
				.texOffs(36, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("stinger", CubeListBuilder.create()
				.texOffs(44, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 12).addBox(-0.5F, 0.0F, 1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(52, 7).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 0.0F, -4.0F, 0.0F, 0.6109F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_pincer", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(6, 12).addBox(-1.5F, -0.5F, -5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(12, 12).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, -0.6109F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(52, 7).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 0.0F, -4.0F, 0.0F, -0.6109F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_pincer", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(6, 12).addBox(0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(12, 12).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.6109F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_leg0", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(-4.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 0.5F, -2.5F, 0.0F, 0.4363F, 0.6981F));
		PartDefinition p12 = p1.addOrReplaceChild("left_leg0", CubeListBuilder.create()
				.texOffs(34, 12).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(3.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 0.5F, -2.5F, 0.0F, -0.4363F, -0.6981F));
		PartDefinition p13 = p1.addOrReplaceChild("right_leg1", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(-4.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 0.5F, -1.0F, 0.0F, 0.1745F, 0.6981F));
		PartDefinition p14 = p1.addOrReplaceChild("left_leg1", CubeListBuilder.create()
				.texOffs(34, 12).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(3.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 0.5F, -1.0F, 0.0F, -0.1745F, -0.6981F));
		PartDefinition p15 = p1.addOrReplaceChild("right_leg2", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(-4.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 0.5F, 0.5F, 0.0F, -0.0873F, 0.6981F));
		PartDefinition p16 = p1.addOrReplaceChild("left_leg2", CubeListBuilder.create()
				.texOffs(34, 12).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(3.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 0.5F, 0.5F, 0.0F, 0.0873F, -0.6981F));
		PartDefinition p17 = p1.addOrReplaceChild("right_leg3", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(-4.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 0.5F, 2.0F, 0.0F, -0.3491F, 0.6981F));
		PartDefinition p18 = p1.addOrReplaceChild("left_leg3", CubeListBuilder.create()
				.texOffs(34, 12).addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F)
				.texOffs(18, 12).addBox(3.5F, -0.5F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 0.5F, 2.0F, 0.0F, 0.3491F, -0.6981F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
