package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ChinchillaLayer {
	private ChinchillaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-2.5F, -2.6F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 0).addBox(-3.125F, -3.5F, -0.6F, 6.0F, 6.5F, 5.0F)
				.texOffs(36, 12).addBox(-2.375F, -2.75F, 4.0F, 5.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(11, 20).addBox(-0.95F, -1.0F, -0.25F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 4.75F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(24, 12).addBox(-1.2F, -1.4F, -0.25F, 2.5F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.6F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-2.2F, -2.6F, -3.2F, 4.5F, 4.0F, 4.0F)
				.texOffs(47, 20).addBox(-1.2F, -0.4F, -4.2F, 2.5F, 2.0F, 1.5F)
				.texOffs(36, 25).addBox(-3.9F, 0.4F, -3.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(42, 25).addBox(-3.9F, 0.9F, -3.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(48, 25).addBox(1.1F, 0.4F, -3.4F, 3.0F, 0.0F, 0.0F)
				.texOffs(54, 25).addBox(1.1F, 0.9F, -3.4F, 3.0F, 0.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(21, 20).addBox(-1.375F, -3.2F, -0.4F, 3.0F, 3.5F, 1.0F)
				.texOffs(26, 25).addBox(-0.875F, -3.7F, -0.35F, 2.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(-1.75F, -2.1F, -0.4F, 0.0F, 0.1745F, -0.4538F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(29, 20).addBox(-1.375F, -3.2F, -0.4F, 3.0F, 3.5F, 1.0F)
				.texOffs(31, 25).addBox(-0.875F, -3.7F, -0.35F, 2.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(1.75F, -2.1F, -0.4F, 0.0F, -0.1745F, 0.4538F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(55, 20).addBox(-0.65F, -1.0F, -0.7F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.5F, 20.6F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(6, 25).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 25).addBox(-0.6F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-0.65F, -1.0F, -0.7F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.5F, 20.6F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 25).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-0.6F, 0.0F, -1.1F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.05F, -1.75F, -1.9F, 2.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-2.25F, 20.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 20).addBox(-0.6F, -1.0F, -0.75F, 1.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(48, 12).addBox(-0.75F, 0.0F, -2.75F, 1.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.45F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 12).addBox(-1.05F, -1.75F, -1.9F, 2.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(2.25F, 20.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 20).addBox(-0.6F, -1.0F, -0.75F, 1.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.35F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-0.75F, 0.0F, -2.75F, 1.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.45F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
