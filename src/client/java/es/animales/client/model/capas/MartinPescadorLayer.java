package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MartinPescadorLayer {
	private MartinPescadorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 4.0F, 6.0F)
				.texOffs(48, 0).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(-2.0F, -1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(36, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(2.0F, -1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 2.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(38, 15).addBox(-1.5F, -4.5F, 0.5F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(10, 15).addBox(-1.0F, -0.5F, -3.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(30, 15).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(20, 15).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.25F, 23.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(20, 15).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.25F, 23.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-4.0F, -0.25F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(48, 15).addBox(-4.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.0F, 20.4848F, -1.9923F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(32, 10).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 4.0F)
				.texOffs(14, 19).addBox(-4.0F, 0.0F, -2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(20, 19).addBox(-4.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(26, 19).addBox(-4.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(32, 19).addBox(-4.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(16, 10).addBox(0.0F, -0.25F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(0, 19).addBox(0.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.0F, 20.4848F, -1.9923F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(44, 10).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 4.0F)
				.texOffs(38, 19).addBox(2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(44, 19).addBox(2.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(50, 19).addBox(2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(56, 19).addBox(2.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
