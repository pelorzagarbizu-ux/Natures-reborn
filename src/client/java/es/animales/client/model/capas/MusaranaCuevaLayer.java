package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MusaranaCuevaLayer {
	private MusaranaCuevaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-1.375F, -1.4F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(0, 0).addBox(-1.625F, -1.75F, -0.25F, 3.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 20.75F, 0.0F, 0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(35, 0).addBox(-0.4F, -0.4F, -0.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.75F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.3F, -0.3F, -0.25F, 0.5F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.25F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.55F, -1.4F, -2.1F, 3.0F, 2.5F, 2.5F)
				.texOffs(42, 0).addBox(-0.8F, -0.25F, -3.6F, 1.5F, 1.5F, 2.0F)
				.texOffs(6, 7).addBox(-0.45F, -0.1F, -5.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.25F, -2.75F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 7).addBox(-0.55F, -0.9F, -0.3F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(-1.3F, -1.1F, -0.3F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(59, 7).addBox(-0.55F, -0.9F, -0.3F, 1.0F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(1.3F, -1.1F, -0.3F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(12, 7).addBox(-0.55F, -0.75F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.75F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 7).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(36, 7).addBox(-0.55F, -0.15F, -1.1F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 7).addBox(-0.55F, -0.75F, -0.6F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.75F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 7).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 7).addBox(-0.55F, -0.15F, -1.1F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(49, 0).addBox(-0.7F, -1.0F, -0.9F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.1F, 21.5F, 1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 7).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 7).addBox(-0.55F, -0.15F, -1.2F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(56, 0).addBox(-0.7F, -1.0F, -0.9F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.1F, 21.5F, 1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(32, 7).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(51, 7).addBox(-0.55F, -0.15F, -1.2F, 1.0F, 0.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
