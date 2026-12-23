package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SalamandraChinaLayer {
	private SalamandraChinaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(77, 0).addBox(-3.5F, -1.9F, -7.0F, 7.0F, 4.0F, 6.0F)
				.texOffs(50, 0).addBox(-3.875F, -2.1F, -1.25F, 8.0F, 4.5F, 5.5F)
				.texOffs(59, 13).addBox(-3.25F, -1.8F, 4.0F, 6.5F, 4.0F, 3.5F)
				.texOffs(0, 0).addBox(-4.6F, 0.1F, -6.0F, 1.0F, 1.0F, 11.5F)
				.texOffs(25, 0).addBox(3.6F, 0.1F, -6.0F, 1.0F, 1.0F, 11.5F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 13).addBox(-2.0F, -1.9F, -0.4F, 4.0F, 4.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(45, 13).addBox(-1.2F, -2.3F, -0.25F, 2.5F, 4.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(79, 13).addBox(-0.7F, -2.1F, -0.25F, 1.5F, 4.0F, 4.0F)
				.texOffs(124, 22).addBox(-0.5F, -1.4F, 3.25F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-3.875F, -1.75F, -5.5F, 8.0F, 3.0F, 6.0F)
				.texOffs(0, 28).addBox(-3.0F, -1.4F, -6.5F, 6.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, -6.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(90, 13).addBox(-3.625F, 0.0F, -5.6F, 7.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-2.6475F, -1.045F, -1.14F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-3.1F, 21.0F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(110, 22).addBox(-2.25F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.3F, -0.105F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(74, 22).addBox(-2.75F, 0.0F, -1.345F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(13, 22).addBox(-1.2175F, -1.045F, -1.14F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(3.1F, 21.0F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(117, 22).addBox(0.35F, -1.0F, -0.75F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 1.3F, -0.105F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(84, 22).addBox(0.15F, 0.0F, -1.345F, 2.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(26, 22).addBox(-2.7825F, -1.155F, -1.26F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-2.9F, 21.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(94, 22).addBox(-2.35F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 22).addBox(-2.825F, 0.0F, -1.505F, 3.0F, 1.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(39, 22).addBox(-1.3525F, -1.155F, -1.26F, 4.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(2.9F, 21.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(102, 22).addBox(0.25F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.3F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(63, 22).addBox(0.075F, 0.0F, -1.505F, 3.0F, 1.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
