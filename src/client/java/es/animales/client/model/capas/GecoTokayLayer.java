package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GecoTokayLayer {
	private GecoTokayLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-2.125F, -1.4F, -4.5F, 4.0F, 3.0F, 4.0F)
				.texOffs(0, 0).addBox(-2.625F, -1.75F, -1.1F, 5.0F, 4.0F, 4.0F)
				.texOffs(39, 8).addBox(-2.125F, -1.4F, 2.5F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-1.3F, -1.1F, -0.4F, 2.5F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.4F, -0.0873F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(12, 8).addBox(-1.0F, -0.9F, -0.25F, 2.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(41, 14).addBox(-0.625F, -0.6F, -0.25F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 0).addBox(-2.75F, -1.6F, -3.5F, 5.5F, 3.0F, 4.0F)
				.texOffs(29, 14).addBox(-2.05F, -0.6F, -5.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(49, 14).addBox(-2.8F, -2.25F, -3.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 19).addBox(0.7F, -2.25F, -3.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(23, 8).addBox(-2.0F, -0.05F, -4.25F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(11, 14).addBox(-2.31F, -0.77F, -0.84F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-1.9F, 20.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 19).addBox(-2.0F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(54, 19).addBox(-2.75F, 0.0F, -1.82F, 2.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 14).addBox(-0.88F, -0.77F, -0.84F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(1.9F, 20.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 19).addBox(0.6F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.12F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 23).addBox(0.15F, 0.0F, -1.82F, 2.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(51, 8).addBox(-2.445F, -0.88F, -0.96F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.9F, 20.5F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-2.1F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.03F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 19).addBox(-2.825F, 0.0F, -1.83F, 3.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.015F, -0.88F, -0.96F, 3.5F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.9F, 20.5F, 2.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 19).addBox(0.5F, -1.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.03F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(43, 19).addBox(0.075F, 0.0F, -1.83F, 3.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
