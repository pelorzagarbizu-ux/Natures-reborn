package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BisonteLayer {
	private BisonteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.5F, -6.0F, -8.5F, 11.0F, 12.0F, 17.0F)
				.texOffs(44, 29).addBox(-5.0F, -7.4F, -9.0F, 10.0F, 5.0F, 9.0F, new CubeDeformation(0.2F))
				.texOffs(74, 43).addBox(-4.0F, -9.6F, -9.0F, 8.0F, 3.0F, 6.0F)
				.texOffs(0, 43).addBox(-5.6F, 0.0F, -9.4F, 11.0F, 5.0F, 5.0F, new CubeDeformation(0.1F))
				.texOffs(56, 0).addBox(-4.5F, -6.6F, -7.0F, 9.0F, 1.0F, 14.0F)
				.texOffs(32, 43).addBox(-5.0F, -5.0F, -9.1F, 10.0F, 9.0F, 1.0F)
				.texOffs(0, 29).addBox(-4.5F, 5.6F, -6.5F, 9.0F, 1.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F)
				.texOffs(86, 53).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 8.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(82, 29).addBox(-4.0F, -4.0F, -6.0F, 8.0F, 8.0F, 6.0F)
				.texOffs(46, 53).addBox(-3.5F, -4.5F, -5.5F, 7.0F, 1.0F, 5.0F)
				.texOffs(102, 43).addBox(-4.4F, 0.0F, -5.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(102, 43).addBox(3.4F, 0.0F, -5.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 53).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(116, 53).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -4.0F, -3.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(116, 53).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -4.0F, -3.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p6 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(108, 53).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, -3.0F, -3.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_t", CubeListBuilder.create()
				.texOffs(112, 53).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p8 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(108, 53).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, -3.0F, -3.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_t", CubeListBuilder.create()
				.texOffs(112, 53).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p10 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(32, 53).addBox(-2.0F, -1.0F, -1.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(94, 53).addBox(-2.0F, -0.6F, -3.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(16, 53).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(110, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(70, 53).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(16, 53).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(110, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(70, 53).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(54, 43).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(110, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(70, 53).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(54, 43).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(110, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(70, 53).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
