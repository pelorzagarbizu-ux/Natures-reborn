package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TucanLayer {
	private TucanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -2.8F, -4.0F, 6.0F, 6.0F, 4.0F)
				.texOffs(34, 0).addBox(-2.5F, -2.6F, 0.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 31).addBox(-1.5F, -2.0F, 4.0F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-1.5F, -0.5F, 0.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(12, 31).addBox(-1.0F, -0.5F, 4.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 4.5F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F)
				.texOffs(32, 10).addBox(-1.0F, 1.0F, 6.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F)
				.texOffs(32, 10).addBox(0.0F, 1.0F, 6.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(2.5F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(52, 25).addBox(-1.5F, -3.8F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(20, 31).addBox(-1.0F, -4.2F, 0.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(52, 19).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.2F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(18, 10).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -3.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.0F, -1.7F, -3.0F, 2.0F, 3.0F, 3.0F)
				.texOffs(40, 31).addBox(-0.5F, -1.2F, -4.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(28, 31).addBox(-0.5F, 1.0F, -2.8F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.0873F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(8, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(34, 31).addBox(-1.0F, 2.5F, -1.8F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(0.0F, 2.5F, -1.8F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(-0.5F, 2.5F, 0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 35).addBox(-1.0F, 2.9F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(18, 35).addBox(0.0F, 2.9F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.0F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(8, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(34, 31).addBox(-1.0F, 2.5F, -1.8F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(0.0F, 2.5F, -1.8F, 1.0F, 1.0F, 2.0F)
				.texOffs(34, 31).addBox(-0.5F, 2.5F, 0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 35).addBox(-1.0F, 2.9F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(18, 35).addBox(0.0F, 2.9F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.0F, 21.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-8.0F, -0.25F, -2.0F, 8.0F, 1.0F, 5.0F)
				.texOffs(44, 31).addBox(-8.0F, -0.5F, -2.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 16.4863F, -2.9908F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(24, 25).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 5.0F)
				.texOffs(22, 35).addBox(-8.0F, 0.0F, -2.0F, 6.0F, 0.0F, 1.0F)
				.texOffs(50, 35).addBox(-7.0F, 0.02F, -1.0F, 5.0F, 0.0F, 1.0F)
				.texOffs(12, 37).addBox(-6.0F, 0.0F, 0.0F, 4.0F, 0.0F, 1.0F)
				.texOffs(32, 37).addBox(-5.0F, 0.02F, 1.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(48, 37).addBox(-4.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(26, 19).addBox(0.0F, -0.25F, -2.0F, 8.0F, 1.0F, 5.0F)
				.texOffs(0, 35).addBox(0.0F, -0.5F, -2.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 16.4863F, -2.9908F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(38, 25).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 5.0F)
				.texOffs(36, 35).addBox(2.0F, 0.0F, -2.0F, 6.0F, 0.0F, 1.0F)
				.texOffs(0, 37).addBox(2.0F, 0.02F, -1.0F, 5.0F, 0.0F, 1.0F)
				.texOffs(22, 37).addBox(2.0F, 0.0F, 0.0F, 4.0F, 0.0F, 1.0F)
				.texOffs(40, 37).addBox(2.0F, 0.02F, 1.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(54, 37).addBox(2.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
