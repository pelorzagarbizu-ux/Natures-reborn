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
				.texOffs(0, 0).addBox(-6.0F, -6.5F, -8.5F, 12.0F, 13.0F, 17.0F)
				.texOffs(76, 30).addBox(-5.5F, -7.9F, -9.0F, 11.0F, 5.0F, 9.0F, new CubeDeformation(0.2F))
				.texOffs(24, 59).addBox(-4.5F, -10.1F, -9.0F, 9.0F, 3.0F, 6.0F)
				.texOffs(72, 45).addBox(-6.1F, -0.5F, -9.4F, 12.0F, 5.0F, 5.0F, new CubeDeformation(0.1F))
				.texOffs(58, 0).addBox(-5.0F, -7.1F, -7.0F, 10.0F, 1.0F, 14.0F)
				.texOffs(0, 59).addBox(-5.5F, -5.5F, -9.1F, 11.0F, 9.0F, 1.0F)
				.texOffs(30, 30).addBox(-5.0F, 5.1F, -6.5F, 10.0F, 1.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(84, 59).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F)
				.texOffs(52, 69).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.5F, 8.5F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-4.5F, -5.0F, -6.0F, 9.0F, 9.0F, 6.0F)
				.texOffs(0, 69).addBox(-3.5F, -5.5F, -5.5F, 7.0F, 1.0F, 5.0F)
				.texOffs(74, 59).addBox(-4.9F, 0.0F, -5.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(74, 59).addBox(3.9F, 0.0F, -5.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(88, 59).addBox(-3.0F, 0.0F, -9.0F, 6.0F, 4.0F, 3.0F)
				.texOffs(20, 45).addBox(-5.5F, -4.0F, -3.0F, 11.0F, 10.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(44, 69).addBox(-5.9F, 1.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(44, 69).addBox(3.9F, 1.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 7.0F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(74, 69).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, -5.0F, -3.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(74, 69).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, -5.0F, -3.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p6 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(82, 69).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, -4.0F, -3.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_t", CubeListBuilder.create()
				.texOffs(86, 69).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p8 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(82, 69).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, -4.0F, -3.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_t", CubeListBuilder.create()
				.texOffs(86, 69).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p10 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(106, 59).addBox(-2.0F, -1.0F, -1.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(60, 69).addBox(-2.0F, -0.6F, -3.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(54, 59).addBox(-2.8F, -1.5F, -2.8F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.2F))
				.texOffs(0, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(24, 69).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-3.9F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(54, 59).addBox(-2.8F, -1.5F, -2.8F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.2F))
				.texOffs(0, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(24, 69).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(3.9F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 45).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 5.0F, 6.0F)
				.texOffs(0, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(24, 69).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-3.9F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 45).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 5.0F, 6.0F)
				.texOffs(0, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F)
				.texOffs(24, 69).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(3.9F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
