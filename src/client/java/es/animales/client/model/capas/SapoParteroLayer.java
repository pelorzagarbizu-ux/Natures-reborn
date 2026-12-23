package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SapoParteroLayer {
	private SapoParteroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.05F, -1.9F, -2.75F, 6.0F, 4.0F, 3.5F)
				.texOffs(39, 0).addBox(-2.8F, -1.9F, 0.25F, 5.5F, 4.0F, 3.0F)
				.texOffs(49, 15).addBox(-2.825F, -2.4F, -2.1F, 1.0F, 1.0F, 2.5F)
				.texOffs(56, 15).addBox(1.575F, -2.4F, -2.1F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(19, 0).addBox(-2.875F, -1.6F, -3.1F, 6.0F, 3.0F, 4.0F)
				.texOffs(33, 15).addBox(-2.8F, -2.75F, -2.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(41, 15).addBox(0.7F, -2.75F, -2.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, -2.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(44, 8).addBox(-2.675F, -0.05F, -2.6F, 5.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("throat", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.625F, -0.75F, -1.6F, 3.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.1F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-2.3F, 20.75F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 19).addBox(-1.25F, -1.0F, -0.5F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 19).addBox(-1.8F, 0.0F, -1.3F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(6, 19).addBox(-0.5F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(2.3F, 20.75F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(17, 19).addBox(-0.05F, -1.0F, -0.5F, 1.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 19).addBox(-0.2F, 0.0F, -1.3F, 2.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-1.45F, -1.1F, -2.75F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(-2.6F, 20.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 8).addBox(-1.775F, -1.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 15).addBox(-2.375F, 0.0F, -2.4F, 2.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(12, 8).addBox(-0.45F, -1.1F, -2.75F, 2.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(2.6F, 20.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(34, 8).addBox(0.025F, -1.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 15).addBox(0.125F, 0.0F, -2.4F, 2.0F, 0.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
