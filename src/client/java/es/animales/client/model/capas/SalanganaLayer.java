package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SalanganaLayer {
	private SalanganaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(8, 0).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(38, 0).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(40, 20).addBox(-2.0F, 5.5F, -1.5F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, -2.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 9.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.5F, -0.2443F, 0.0F, 0.1745F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(28, 0).addBox(0.0F, 0.0F, -1.0F, 1.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.5F, -2.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 9.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.5F, -0.2443F, 0.0F, -0.1745F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 20).addBox(-2.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(36, 20).addBox(1.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(36, 20).addBox(-1.5F, 0.0F, -0.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(54, 20).addBox(-2.3F, -2.5F, -1.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 25).addBox(1.3F, -2.5F, -1.5F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 14.8F, -1.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(58, 25).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(6, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(50, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(-1.2F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(6, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(50, 25).addBox(-1.0F, 1.5F, -1.5F, 2.0F, 0.0F, 2.0F),
			PartPose.offsetAndRotation(1.2F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(16, 12).addBox(-4.0F, -0.25F, -2.0F, 4.0F, 1.0F, 6.0F)
				.texOffs(10, 25).addBox(-4.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, 13.5092F, -1.0228F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 0.0F, 5.0F)
				.texOffs(20, 25).addBox(-4.0F, -0.3F, -2.5F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(36, 12).addBox(0.0F, -0.25F, -2.0F, 4.0F, 1.0F, 6.0F)
				.texOffs(30, 25).addBox(0.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, 13.5092F, -1.0228F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(18, 20).addBox(0.0F, 0.0F, -2.0F, 4.0F, 0.0F, 5.0F)
				.texOffs(40, 25).addBox(0.0F, -0.3F, -2.5F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
