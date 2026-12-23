package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ServalLayer {
	private ServalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.625F, -3.1F, -7.25F, 5.0F, 6.5F, 7.0F)
				.texOffs(41, 14).addBox(-2.45F, -2.9F, -0.5F, 5.0F, 6.0F, 4.0F)
				.texOffs(0, 14).addBox(-2.7F, -3.4F, 2.75F, 5.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(25, 35).addBox(-0.8F, -0.8F, -0.25F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 7.25F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(13, 35).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(21, 14).addBox(-2.5F, -3.0F, -3.75F, 5.0F, 5.0F, 5.0F)
				.texOffs(33, 42).addBox(-1.375F, -0.1F, -5.5F, 3.0F, 2.0F, 2.0F)
				.texOffs(0, 35).addBox(-1.75F, 0.5F, -1.75F, 3.5F, 4.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 6.25F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(43, 42).addBox(-1.125F, 0.25F, -2.2F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(36, 35).addBox(-1.25F, -4.25F, -0.5F, 2.5F, 4.5F, 1.0F)
				.texOffs(53, 42).addBox(-0.75F, -5.0F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.55F, -2.7F, -0.9F, 0.0F, 0.0F, -0.2269F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 35).addBox(-1.25F, -4.25F, -0.5F, 2.5F, 4.5F, 1.0F)
				.texOffs(58, 42).addBox(-0.75F, -5.0F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.55F, -2.7F, -0.9F, 0.0F, 0.0F, 0.2269F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-1.2F, -2.5F, -1.4F, 2.5F, 6.5F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 35).addBox(-1.25F, 0.0F, -1.85F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(11, 25).addBox(-1.2F, -2.5F, -1.4F, 2.5F, 6.5F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 25).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.25F, 0.0F, -1.85F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.25F, -2.5F, -1.9F, 2.5F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 11.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 25).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 42).addBox(-1.25F, 0.0F, -2.0F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(37, 0).addBox(-1.25F, -2.5F, -1.9F, 2.5F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 11.5F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 25).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 42).addBox(-1.25F, 0.0F, -2.0F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
