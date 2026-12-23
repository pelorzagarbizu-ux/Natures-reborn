package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MandrilLayer {
	private MandrilLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.875F, -4.5F, -7.0F, 8.0F, 9.0F, 7.0F)
				.texOffs(30, 0).addBox(-3.25F, -3.5F, -0.25F, 6.5F, 7.0F, 7.0F)
				.texOffs(36, 26).addBox(-2.25F, -2.75F, 6.1F, 4.5F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(47, 26).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 6.25F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(57, 0).addBox(-2.75F, -3.75F, -3.5F, 5.5F, 6.0F, 5.0F)
				.texOffs(78, 0).addBox(-3.625F, -4.75F, -1.0F, 7.0F, 8.0F, 2.5F, new CubeDeformation(0.03F))
				.texOffs(64, 26).addBox(-2.5F, -2.6F, -4.0F, 5.0F, 1.0F, 1.0F)
				.texOffs(66, 16).addBox(-1.625F, -0.1F, -7.75F, 3.0F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(81, 16).addBox(-1.375F, 0.0F, -4.25F, 3.0F, 1.0F, 4.5F)
				.texOffs(0, 26).addBox(-1.25F, 0.9F, -3.5F, 2.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.4F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 26).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.55F, -1.6F, -0.2F, 0.0F, 0.0F, -0.1047F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(60, 26).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.55F, -1.6F, -0.2F, 0.0F, 0.0F, 0.1047F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(-2.8F, 13.0F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 26).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(13, 16).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 6.5F, 3.5F),
			PartPose.offsetAndRotation(2.8F, 13.0F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(23, 26).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(97, 0).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 13.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(96, 16).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(111, 0).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 13.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 16).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(110, 16).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 5.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
