package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrnitorrincoLayer {
	private OrnitorrincoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-2.75F, -2.0F, -5.5F, 5.5F, 4.0F, 5.5F)
				.texOffs(0, 0).addBox(-3.125F, -2.25F, -0.25F, 6.0F, 5.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(18, 11).addBox(-2.125F, -0.75F, -0.25F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.25F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-2.375F, -0.65F, -0.25F, 5.0F, 1.5F, 4.0F)
				.texOffs(20, 26).addBox(-1.625F, -0.5F, 3.25F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-2.375F, -2.25F, -3.25F, 5.0F, 4.0F, 4.0F)
				.texOffs(8, 26).addBox(-2.625F, 0.1F, -4.25F, 5.0F, 1.5F, 1.0F)
				.texOffs(34, 11).addBox(-2.375F, 0.3F, -7.5F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.0F, 0.05F, -3.75F, 4.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 22).addBox(-1.0F, -1.0F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.9F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 22).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(34, 17).addBox(-1.625F, -0.2F, -2.35F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(38, 22).addBox(-1.0F, -1.0F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.9F, 21.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 22).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 17).addBox(-1.625F, -0.2F, -2.35F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(16, 17).addBox(-1.05F, -1.25F, -1.1F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(-2.9F, 21.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 22).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.3F, -0.2F, -1.65F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(25, 17).addBox(-1.05F, -1.25F, -1.1F, 2.0F, 2.5F, 2.5F),
			PartPose.offsetAndRotation(2.9F, 21.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 22).addBox(-1.3F, -0.2F, -1.65F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
