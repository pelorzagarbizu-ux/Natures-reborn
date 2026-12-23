package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CoatiLayer {
	private CoatiLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.375F, -2.6F, -5.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(0, 0).addBox(-2.625F, -2.9F, 0.0F, 5.0F, 5.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 11).addBox(-1.125F, -1.1F, -0.25F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -1.75F, 4.5F, 1.0123F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(38, 11).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-0.8F, -0.8F, -0.25F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-2.375F, -2.6F, -3.5F, 5.0F, 4.0F, 4.0F)
				.texOffs(0, 26).addBox(-1.2F, -0.4F, -5.5F, 2.5F, 2.0F, 2.5F)
				.texOffs(50, 26).addBox(-0.8F, -0.75F, -7.5F, 1.5F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.5F, -5.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(58, 26).addBox(-0.75F, -1.4F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, -2.1F, -0.9F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-0.75F, -1.4F, -0.5F, 1.5F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(1.9F, -2.1F, -0.9F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(13, 19).addBox(-1.05F, -1.5F, -1.1F, 2.0F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(-1.6F, 17.25F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(31, 19).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 26).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 19).addBox(-1.05F, -1.5F, -1.1F, 2.0F, 4.0F, 2.5F),
			PartPose.offsetAndRotation(1.6F, 17.25F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(37, 19).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 26).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.2F, -1.75F, -1.6F, 2.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(-1.7F, 17.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 19).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 11).addBox(-1.2F, -1.75F, -1.6F, 2.5F, 4.5F, 3.5F),
			PartPose.offsetAndRotation(1.7F, 17.0F, 3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(49, 19).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 4.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.15F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 26).addBox(-1.0F, 0.0F, -1.55F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
