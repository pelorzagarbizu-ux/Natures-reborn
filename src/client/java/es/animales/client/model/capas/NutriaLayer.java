package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class NutriaLayer {
	private NutriaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-2.7F, -2.4F, -6.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.0F, -2.6F, -1.5F, 6.0F, 5.0F, 5.0F)
				.texOffs(42, 0).addBox(-3.2F, -2.8F, 3.5F, 6.0F, 5.0F, 4.0F)
				.texOffs(26, 18).addBox(-2.0F, 1.5F, -6.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 10).addBox(-2.0F, -1.4F, 0.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 7.5F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(48, 10).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.0F, -0.7F, 0.0F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(14, 18).addBox(-1.8F, -1.6F, -1.5F, 4.0F, 4.0F, 2.0F)
				.texOffs(0, 10).addBox(-2.7F, -1.8F, -5.5F, 5.0F, 4.0F, 4.0F)
				.texOffs(0, 24).addBox(-2.0F, -0.3F, -7.5F, 4.0F, 2.0F, 2.0F)
				.texOffs(36, 24).addBox(-4.0F, 0.6F, -7.0F, 8.0F, 2.0F, 0.0F)
				.texOffs(12, 24).addBox(-1.5F, 1.7F, -7.2F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 18.3F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(52, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -1.8F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(52, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -1.8F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("fish", CubeListBuilder.create()
				.texOffs(18, 10).addBox(-0.5F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F)
				.texOffs(50, 18).addBox(0.0F, -1.5F, 3.0F, 0.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -7.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(24, 24).addBox(-1.5F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(24, 24).addBox(-1.5F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(24, 24).addBox(-1.5F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.3F, 21.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(24, 24).addBox(-1.5F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.3F, 21.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
