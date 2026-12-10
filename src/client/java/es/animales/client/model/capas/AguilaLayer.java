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
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -4.5F, 7.0F, 7.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(36, 0).addBox(0.0F, -0.5F, -1.0F, 7.0F, 2.0F, 10.0F),
			PartPose.offsetAndRotation(3.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 18).addBox(0.0F, 0.0F, -1.0F, 7.0F, 1.0F, 9.0F)
				.texOffs(18, 28).addBox(6.0F, 0.0F, 8.0F, 1.0F, 0.0F, 3.0F)
				.texOffs(106, 18).addBox(4.0F, 0.0F, 8.0F, 1.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-7.0F, -0.5F, -1.0F, 7.0F, 2.0F, 10.0F),
			PartPose.offsetAndRotation(-3.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(32, 18).addBox(-7.0F, 0.0F, -1.0F, 7.0F, 1.0F, 9.0F)
				.texOffs(26, 28).addBox(-7.0F, 0.0F, 8.0F, 1.0F, 0.0F, 3.0F)
				.texOffs(116, 18).addBox(-5.0F, 0.0F, 8.0F, 1.0F, 0.0F, 4.0F),
			PartPose.offsetAndRotation(-7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(80, 18).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(64, 18).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 4.0F, 4.0F)
				.texOffs(10, 28).addBox(-1.0F, -2.0F, -5.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 28).addBox(-0.5F, -0.5F, -5.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, -4.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(102, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(0, 28).addBox(-1.0F, 4.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(102, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(0, 28).addBox(-1.0F, 4.0F, -2.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 19.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
