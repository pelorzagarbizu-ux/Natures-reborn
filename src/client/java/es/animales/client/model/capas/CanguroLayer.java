package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CanguroLayer {
	private CanguroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 11.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 1.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(26, 17).addBox(-2.0F, -3.5F, -3.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(50, 17).addBox(-1.5F, -1.5F, -6.0F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -10.0F, -0.5F, 0.384F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-1.5F, -3.5F, 0.0F, -0.1745F, 0.0F, -0.1745F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(1.5F, -3.5F, 0.0F, -0.1745F, 0.0F, 0.1745F));
		PartDefinition p5 = p1.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(42, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, -7.0F, -2.5F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(42, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, -7.0F, -2.5F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 4.0F, 1.0472F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(-2.5F, 15.0F, 2.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("right_leg_foot", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 1.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(2.5F, 15.0F, 2.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("left_leg_foot", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 1.0F, 0.5236F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
