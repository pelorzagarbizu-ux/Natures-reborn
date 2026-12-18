package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AguilaLayer {
	private AguilaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-2.5F, -2.5F, -4.5F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 9).addBox(-2.2F, -2.4F, -0.5F, 4.0F, 5.0F, 4.0F)
				.texOffs(16, 9).addBox(-1.9F, -2.2F, 3.5F, 4.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 8.0F)
				.texOffs(8, 18).addBox(0.0F, -1.0F, -1.0F, 7.0F, 1.0F, 3.0F)
				.texOffs(80, 9).addBox(1.0F, -1.0F, 2.0F, 6.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.6F, -1.6F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(60, 0).addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 8.0F)
				.texOffs(36, 23).addBox(3.0F, 0.0F, -1.0F, 6.0F, 1.0F, 2.0F)
				.texOffs(88, 18).addBox(3.0F, 0.0F, 1.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(106, 18).addBox(3.0F, 0.0F, 3.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(68, 23).addBox(3.0F, 0.0F, 5.0F, 5.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 8.0F)
				.texOffs(28, 18).addBox(-7.0F, -1.0F, -1.0F, 7.0F, 1.0F, 3.0F)
				.texOffs(100, 9).addBox(-7.0F, -1.0F, 2.0F, 6.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, -1.6F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(82, 0).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 8.0F)
				.texOffs(52, 23).addBox(-9.0F, 0.0F, -1.0F, 6.0F, 1.0F, 2.0F)
				.texOffs(0, 23).addBox(-10.0F, 0.0F, 1.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(18, 23).addBox(-10.0F, 0.0F, 3.0F, 7.0F, 1.0F, 2.0F)
				.texOffs(82, 23).addBox(-8.0F, 0.0F, 5.0F, 5.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 18).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F)
				.texOffs(44, 9).addBox(-3.0F, 0.0F, 3.0F, 6.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 6.3F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 9).addBox(-1.5F, -2.5F, -3.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(62, 18).addBox(-2.0F, -2.9F, -3.0F, 4.0F, 1.0F, 3.0F)
				.texOffs(66, 9).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 3.0F)
				.texOffs(120, 9).addBox(-0.5F, -1.7F, -6.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(102, 23).addBox(-0.5F, 0.1F, -6.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(96, 23).addBox(-0.5F, -0.4F, -5.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.2F, -4.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(84, 18).addBox(-0.5F, 0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(76, 18).addBox(-2.1F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(76, 18).addBox(-0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(76, 18).addBox(1.1F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(106, 23).addBox(-2.1F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 23).addBox(-0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 23).addBox(1.1F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(84, 18).addBox(-0.5F, 0.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(76, 18).addBox(-2.1F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(76, 18).addBox(-0.5F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(76, 18).addBox(1.1F, 3.5F, -2.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(106, 23).addBox(-2.1F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 23).addBox(-0.5F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(106, 23).addBox(1.1F, 3.5F, -3.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
