package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ColibriLayer {
	private ColibriLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 5.0F)
				.texOffs(0, 8).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 22.5F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-1.5F, -0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(16, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(1.5F, -0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(54, 8).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(52, 13).addBox(-1.5F, 0.0F, 2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 13).addBox(0.5F, 0.0F, 2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 1.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(20, 13).addBox(-1.5F, -1.5F, -2.1F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 22.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, -1.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(56, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(44, 8).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.25F, 23.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(56, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(44, 8).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.25F, 23.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(12, 8).addBox(-5.0F, -0.25F, -2.0F, 5.0F, 1.0F, 3.0F)
				.texOffs(28, 13).addBox(-5.0F, -0.5F, -2.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.5F, 21.9863F, -1.4954F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 3.0F)
				.texOffs(0, 16).addBox(-5.0F, 0.0F, -2.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(16, 16).addBox(-4.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(22, 16).addBox(-4.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(28, 8).addBox(0.0F, -0.25F, -2.0F, 5.0F, 1.0F, 3.0F)
				.texOffs(40, 13).addBox(0.0F, -0.5F, -2.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.5F, 21.9863F, -1.4954F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(10, 13).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 3.0F)
				.texOffs(8, 16).addBox(2.0F, 0.0F, -2.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(28, 16).addBox(2.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(34, 16).addBox(2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
