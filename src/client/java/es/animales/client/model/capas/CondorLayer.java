package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CondorLayer {
	private CondorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -6.0F, 7.0F, 7.0F, 12.0F)
				.texOffs(80, 28).addBox(-3.0F, -2.5F, -6.7F, 6.0F, 5.0F, 1.0F)
				.texOffs(88, 0).addBox(-3.0F, -4.0F, -5.0F, 6.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 12.0F)
				.texOffs(64, 0).addBox(-1.0F, 4.0F, 1.0F, 1.0F, 2.0F, 11.0F),
			PartPose.offsetAndRotation(-3.5F, -2.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(38, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 12.0F)
				.texOffs(64, 0).addBox(0.0F, 4.0F, 1.0F, 1.0F, 2.0F, 11.0F),
			PartPose.offsetAndRotation(3.5F, -2.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-3.0F, 0.0F, 0.0F, 6.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 5.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(94, 28).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 19).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 3.0F, 6.0F)
				.texOffs(24, 28).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, -5.5F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-2.0F, -3.5F, -2.5F, 4.0F, 4.0F, 5.0F)
				.texOffs(24, 35).addBox(-1.5F, -3.0F, 2.0F, 3.0F, 3.0F, 1.0F)
				.texOffs(14, 35).addBox(-0.5F, -4.5F, -2.5F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(106, 28).addBox(-1.0F, -1.0F, -4.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(32, 35).addBox(-0.5F, 0.5F, -4.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(118, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.25F, 19.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(118, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.5F, 4.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.25F, 19.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(42, 19).addBox(-10.0F, -0.25F, -2.0F, 10.0F, 1.0F, 7.0F)
				.texOffs(36, 35).addBox(-10.0F, -0.5F, -2.5F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.5F, 13.989F, -4.4939F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(44, 28).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 7.0F)
				.texOffs(80, 35).addBox(-10.0F, 0.0F, -2.0F, 8.0F, 0.0F, 1.0F)
				.texOffs(0, 40).addBox(-9.0F, 0.02F, -1.0F, 7.0F, 0.0F, 1.0F)
				.texOffs(32, 40).addBox(-8.0F, 0.0F, 0.0F, 6.0F, 0.0F, 1.0F)
				.texOffs(60, 40).addBox(-7.0F, 0.02F, 1.0F, 5.0F, 0.0F, 1.0F)
				.texOffs(84, 40).addBox(-6.0F, 0.0F, 2.0F, 4.0F, 0.0F, 1.0F)
				.texOffs(104, 40).addBox(-5.0F, 0.02F, 3.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(120, 40).addBox(-4.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(76, 19).addBox(0.0F, -0.25F, -2.0F, 10.0F, 1.0F, 7.0F)
				.texOffs(58, 35).addBox(0.0F, -0.5F, -2.5F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.5F, 13.989F, -4.4939F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(62, 28).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 7.0F)
				.texOffs(98, 35).addBox(2.0F, 0.0F, -2.0F, 8.0F, 0.0F, 1.0F)
				.texOffs(16, 40).addBox(2.0F, 0.02F, -1.0F, 7.0F, 0.0F, 1.0F)
				.texOffs(46, 40).addBox(2.0F, 0.0F, 0.0F, 6.0F, 0.0F, 1.0F)
				.texOffs(72, 40).addBox(2.0F, 0.02F, 1.0F, 5.0F, 0.0F, 1.0F)
				.texOffs(94, 40).addBox(2.0F, 0.0F, 2.0F, 4.0F, 0.0F, 1.0F)
				.texOffs(112, 40).addBox(2.0F, 0.02F, 3.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(0, 41).addBox(2.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
