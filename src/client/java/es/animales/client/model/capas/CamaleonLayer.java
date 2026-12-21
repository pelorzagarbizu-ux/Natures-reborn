package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CamaleonLayer {
	private CamaleonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -2.5F, -4.0F, 3.0F, 5.0F, 7.0F)
				.texOffs(36, 0).addBox(-1.0F, -3.0F, -3.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(20, 0).addBox(-0.5F, -4.5F, -3.5F, 1.0F, 2.0F, 7.0F)
				.texOffs(0, 12).addBox(-1.5F, 2.0F, -3.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 12).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(44, 12).addBox(-0.5F, -1.8F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 3.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail2", CubeListBuilder.create()
				.texOffs(52, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.8727F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail3", CubeListBuilder.create()
				.texOffs(52, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -1.1345F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail4", CubeListBuilder.create()
				.texOffs(24, 18).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -1.309F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 18).addBox(-1.0F, -1.0F, -4.0F, 2.0F, 3.0F, 1.0F)
				.texOffs(26, 12).addBox(-1.0F, -4.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(36, 12).addBox(-0.5F, -5.5F, -0.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(6, 18).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, -0.8F, -1.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(6, 18).addBox(0.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.4F, -0.8F, -1.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p6.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(30, 18).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(12, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(16, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-1.8F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(12, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(16, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(1.8F, 21.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(12, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(16, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-1.8F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 18).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(16, 18).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(1.8F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
