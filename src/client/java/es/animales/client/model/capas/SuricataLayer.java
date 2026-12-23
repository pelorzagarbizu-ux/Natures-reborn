package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SuricataLayer {
	private SuricataLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.75F, -4.5F, 3.0F, 3.5F, 5.0F)
				.texOffs(16, 0).addBox(-1.75F, -2.0F, 0.25F, 3.5F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(18, 9).addBox(-0.625F, -0.6F, -0.25F, 1.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 4.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-1.875F, -2.25F, -2.75F, 4.0F, 3.5F, 3.0F)
				.texOffs(27, 9).addBox(-0.875F, -0.25F, -4.25F, 2.0F, 1.5F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 19.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 15).addBox(-0.375F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.8F, -1.0F, -0.6F, 0.0F, 0.0F, -0.0698F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-0.375F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.8F, -1.0F, -0.6F, 0.0F, 0.0F, 0.0698F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(35, 9).addBox(-0.625F, -1.0F, -0.75F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.1F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 9).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-0.625F, 0.0F, -1.25F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 9).addBox(-0.625F, -1.0F, -0.75F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.1F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(49, 9).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(6, 15).addBox(-0.625F, 0.0F, -1.25F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 3.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.3F, 21.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(53, 9).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(12, 15).addBox(-0.625F, 0.0F, -1.35F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(9, 9).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 3.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.3F, 21.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(57, 9).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 15).addBox(-0.625F, 0.0F, -1.35F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
