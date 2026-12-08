package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class YakLayer {
	private YakLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -5.5F, -9.0F, 12.0F, 11.0F, 18.0F)
				.texOffs(34, 45).addBox(-5.0F, -8.5F, -8.0F, 10.0F, 4.0F, 7.0F)
				.texOffs(0, 29).addBox(-5.0F, -6.1F, -7.5F, 10.0F, 1.0F, 15.0F)
				.texOffs(94, 45).addBox(-5.5F, -4.5F, -9.6F, 11.0F, 8.0F, 1.0F)
				.texOffs(50, 29).addBox(-5.0F, 5.1F, -7.0F, 10.0F, 1.0F, 14.0F)
				.texOffs(60, 0).addBox(-6.5F, 2.0F, -9.0F, 1.0F, 7.0F, 18.0F)
				.texOffs(60, 0).addBox(5.5F, 2.0F, -9.0F, 1.0F, 7.0F, 18.0F)
				.texOffs(24, 58).addBox(-6.0F, 2.0F, -9.5F, 12.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(20, 58).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F)
				.texOffs(86, 58).addBox(-2.0F, 7.0F, -2.0F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 9.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("bags", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-8.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(0, 45).addBox(6.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(46, 67).addBox(-6.0F, -1.0F, -2.0F, 12.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(98, 29).addBox(-3.5F, -3.5F, -7.0F, 7.0F, 7.0F, 7.0F)
				.texOffs(62, 58).addBox(-3.0F, -4.0F, -6.5F, 6.0F, 1.0F, 6.0F)
				.texOffs(50, 58).addBox(-3.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(50, 58).addBox(2.9F, 0.0F, -6.0F, 1.0F, 3.0F, 5.0F)
				.texOffs(0, 67).addBox(-2.5F, 0.5F, -10.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(68, 45).addBox(-3.5F, -4.5F, -7.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(0.0F, 8.5F, -9.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(74, 67).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.5F, -3.5F, 0.0F, 0.0F, 0.6981F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(74, 67).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.5F, -3.5F, 0.0F, 0.0F, -0.6981F));
		PartDefinition p7 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(36, 67).addBox(-3.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-3.5F, -3.0F, -4.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(32, 67).addBox(-1.0F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, -0.3491F, 0.0F, 1.0472F));
		PartDefinition p9 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(36, 67).addBox(0.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(3.5F, -3.0F, -4.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(32, 67).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, -0.3491F, 0.0F, -1.0472F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(102, 58).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(18, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(16, 67).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.0F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(102, 58).addBox(-2.3F, -1.5F, -2.3F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(18, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(16, 67).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.0F, 15.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 58).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(18, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(16, 67).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.0F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 58).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(18, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(16, 67).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.0F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
