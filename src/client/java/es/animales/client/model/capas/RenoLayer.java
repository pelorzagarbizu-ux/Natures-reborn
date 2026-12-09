package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RenoLayer {
	private RenoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -9.0F, 8.0F, 8.0F, 9.0F)
				.texOffs(34, 0).addBox(-3.8F, -3.8F, 0.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(32, 17).addBox(-3.0F, -4.6F, -7.5F, 6.0F, 1.0F, 6.0F)
				.texOffs(0, 25).addBox(-3.5F, -3.0F, -9.6F, 7.0F, 5.0F, 1.0F)
				.texOffs(74, 17).addBox(-3.0F, 3.6F, -7.0F, 6.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(98, 25).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-2.0F, -9.0F, -2.5F, 4.0F, 10.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -8.0F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(50, 25).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, -2.6F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-2.5F, -3.0F, -5.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(0, 17).addBox(-2.0F, -1.5F, -8.5F, 4.0F, 4.0F, 4.0F)
				.texOffs(96, 17).addBox(-2.0F, -3.5F, -4.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(40, 25).addBox(-2.9F, -1.0F, -4.0F, 1.0F, 2.0F, 4.0F)
				.texOffs(40, 25).addBox(1.9F, -1.0F, -4.0F, 1.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(64, 25).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, -2.5F, -0.5F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(64, 25).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, -2.5F, -0.5F, 0.0F, 0.0F, 0.9599F));
		PartDefinition p8 = p5.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(118, 0).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 8.0F, 2.0F)
				.texOffs(56, 17).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 1.0F, 6.0F)
				.texOffs(70, 17).addBox(-1.0F, -15.0F, 4.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(16, 25).addBox(-1.0F, -16.0F, 0.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(110, 25).addBox(-1.0F, -18.0F, 0.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(82, 25).addBox(-1.0F, -13.0F, 1.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(114, 25).addBox(-1.0F, -14.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 25).addBox(-1.0F, -11.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(90, 25).addBox(-1.0F, -5.0F, -4.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, -3.0F, -1.5F, -0.1745F, 0.0F, -0.384F));
		PartDefinition p9 = p8.addOrReplaceChild("right_shovel", CubeListBuilder.create()
				.texOffs(58, 25).addBox(0.0F, -3.0F, -3.0F, 0.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-0.5F, -5.0F, -3.0F, 0.3491F, 0.0F, 0.1745F));
		PartDefinition p10 = p5.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(118, 0).addBox(0.0F, -8.0F, -1.0F, 1.0F, 8.0F, 2.0F)
				.texOffs(56, 17).addBox(0.0F, -9.0F, -1.0F, 1.0F, 1.0F, 6.0F)
				.texOffs(70, 17).addBox(0.0F, -15.0F, 4.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(16, 25).addBox(0.0F, -16.0F, 0.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(110, 25).addBox(0.0F, -18.0F, 0.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(82, 25).addBox(0.0F, -13.0F, 1.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(114, 25).addBox(0.0F, -14.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(104, 25).addBox(0.0F, -11.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(90, 25).addBox(0.0F, -5.0F, -4.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.5F, -3.0F, -1.5F, -0.1745F, 0.0F, 0.384F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(70, 25).addBox(-1.75F, 9.0F, -1.9F, 3.0F, 1.0F, 3.0F)
				.texOffs(28, 25).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(-2.3F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(70, 25).addBox(-1.75F, 9.0F, -1.9F, 3.0F, 1.0F, 3.0F)
				.texOffs(28, 25).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F)),
			PartPose.offsetAndRotation(2.3F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(70, 25).addBox(-1.75F, 9.0F, -1.9F, 3.0F, 1.0F, 3.0F)
				.texOffs(16, 17).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
				.texOffs(70, 25).addBox(-1.75F, 9.0F, -1.9F, 3.0F, 1.0F, 3.0F)
				.texOffs(16, 17).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
