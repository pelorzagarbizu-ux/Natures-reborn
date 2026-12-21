package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PulpoLayer {
	private PulpoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 4.0F, 6.0F)
				.texOffs(0, 0).addBox(-3.5F, -7.0F, -2.5F, 7.0F, 7.0F, 7.0F)
				.texOffs(0, 14).addBox(-3.0F, -8.5F, -1.5F, 6.0F, 2.0F, 5.0F)
				.texOffs(22, 14).addBox(-4.5F, -0.5F, -1.5F, 2.0F, 3.0F, 3.0F)
				.texOffs(22, 14).addBox(2.5F, -0.5F, -1.5F, 2.0F, 3.0F, 3.0F)
				.texOffs(6, 21).addBox(-0.5F, 0.8F, -3.8F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 21).addBox(-1.0F, 3.0F, -3.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.84F, 4.0F, -2.03F, -0.6981F, -0.3927F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("arm0_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.03F, 4.0F, -0.84F, -0.6981F, -1.1781F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("arm1_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.03F, 4.0F, 0.84F, -0.6981F, -1.9635F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("arm2_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.84F, 4.0F, 2.03F, -0.6981F, -2.7489F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("arm3_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-0.84F, 4.0F, 2.03F, -0.6981F, -3.5343F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("arm4_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.03F, 4.0F, 0.84F, -0.6981F, -4.3197F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("arm5_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p1.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.03F, 4.0F, -0.84F, -0.6981F, -5.1051F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("arm6_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p1.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(32, 14).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(44, 14).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-0.84F, 4.0F, -2.03F, -0.6981F, -5.8905F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("arm7_tip", CubeListBuilder.create()
				.texOffs(52, 14).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F)
				.texOffs(56, 14).addBox(-0.5F, 3.5F, -1.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
