package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoLayer {
	private LeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -6.5F, 7.0F, 7.0F, 4.0F)
				.texOffs(22, 0).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 5.0F, 6.0F)
				.texOffs(98, 0).addBox(-3.0F, -3.0F, 3.5F, 6.0F, 6.0F, 3.0F)
				.texOffs(50, 20).addBox(-2.5F, -4.0F, -5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(50, 20).addBox(0.5F, -4.0F, -5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(40, 11).addBox(-3.0F, -2.5F, -9.5F, 6.0F, 5.0F, 3.0F)
				.texOffs(74, 11).addBox(-2.0F, 2.0F, -2.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(66, 0).addBox(-4.0F, -2.0F, 2.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(66, 0).addBox(3.0F, -2.0F, 2.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F)
				.texOffs(110, 11).addBox(-1.0F, -0.5F, 7.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(28, 20).addBox(-1.0F, -1.0F, 11.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(60, 20).addBox(-1.0F, -2.0F, 14.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-3.5F, -3.5F, -4.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(38, 20).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 2.0F, 2.0F)
				.texOffs(82, 20).addBox(-1.5F, 1.7F, -5.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(114, 20).addBox(-1.0F, -0.5F, -6.6F, 2.0F, 1.0F, 1.0F)
				.texOffs(68, 20).addBox(-2.5F, -4.0F, -3.0F, 5.0F, 1.0F, 2.0F)
				.texOffs(0, 20).addBox(-4.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(0, 20).addBox(3.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(120, 20).addBox(-1.0F, 1.2F, -6.1F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 26).addBox(-5.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 26).addBox(3.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 26).addBox(-5.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 26).addBox(3.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(102, 20).addBox(-4.0F, -5.0F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(108, 20).addBox(2.0F, -5.0F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(18, 11).addBox(-4.5F, -2.5F, -2.0F, 9.0F, 6.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(8, 20).addBox(-4.9F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(8, 20).addBox(2.9F, -0.5F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(16, 20).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 11).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(6, 26).addBox(-1.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(-0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.4F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 11).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(16, 20).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 11).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(6, 26).addBox(-1.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(-0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.4F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(78, 0).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(16, 20).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 11).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(6, 26).addBox(-1.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(-0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(92, 20).addBox(-1.5F, 2.0F, 0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-1.9F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(78, 0).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(16, 20).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 11).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(6, 26).addBox(-1.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(6, 26).addBox(-0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(6, 26).addBox(0.5F, 5.0F, -3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(92, 20).addBox(-1.5F, 2.0F, 0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(1.9F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
