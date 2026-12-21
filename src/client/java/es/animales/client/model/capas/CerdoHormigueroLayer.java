package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CerdoHormigueroLayer {
	private CerdoHormigueroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-3.0F, -3.0F, -4.5F, 6.0F, 6.0F, 9.0F)
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 10.0F)
				.texOffs(108, 0).addBox(-3.0F, -3.5F, -4.5F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 17).addBox(-3.0F, -3.0F, 1.5F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(66, 17).addBox(-2.0F, -3.0F, -6.0F, 4.0F, 5.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(106, 17).addBox(-2.0F, 3.0F, -2.5F, 4.0F, 1.0F, 5.0F)
				.texOffs(90, 17).addBox(-4.0F, -2.5F, 1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(90, 17).addBox(3.0F, -2.5F, 1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(98, 17).addBox(-4.0F, -2.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(98, 17).addBox(3.0F, -2.5F, -4.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(0, 26).addBox(-2.0F, -4.0F, -1.8F, 4.0F, 1.0F, 4.0F)
				.texOffs(94, 26).addBox(-2.5F, 2.5F, -5.0F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(124, 26).addBox(-2.0F, 3.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(124, 26).addBox(1.0F, 3.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(124, 26).addBox(-2.0F, 3.5F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(124, 26).addBox(1.0F, 3.5F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F)
				.texOffs(42, 26).addBox(-1.5F, -1.5F, 6.0F, 3.0F, 3.0F, 2.0F)
				.texOffs(64, 0).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 17).addBox(-1.5F, -2.0F, -4.0F, 3.0F, 4.0F, 4.0F)
				.texOffs(78, 17).addBox(-1.0F, -1.5F, -8.0F, 2.0F, 3.0F, 4.0F)
				.texOffs(50, 17).addBox(-1.0F, 1.5F, -7.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(52, 26).addBox(-0.5F, -2.5F, -8.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(62, 26).addBox(-2.0F, -1.0F, -7.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(62, 26).addBox(1.0F, -1.0F, -7.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(118, 26).addBox(-2.5F, 1.5F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(118, 26).addBox(1.5F, 1.5F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(0, 31).addBox(-0.5F, -1.5F, -9.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(108, 26).addBox(-1.5F, -3.0F, -3.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(4, 31).addBox(-2.0F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(4, 31).addBox(1.0F, -1.0F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(90, 0).addBox(-2.0F, -2.5F, -4.5F, 4.0F, 5.0F, 5.0F)
				.texOffs(70, 26).addBox(-2.5F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(70, 26).addBox(1.5F, -0.5F, -3.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(86, 26).addBox(-1.5F, -5.0F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(90, 26).addBox(0.5F, -5.0F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 15.4F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(78, 26).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 26).addBox(-1.5F, 4.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 31).addBox(-1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(12, 31).addBox(-1.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(-0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 31).addBox(-1.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 31).addBox(0.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(78, 26).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 26).addBox(-1.5F, 4.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 31).addBox(-1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(12, 31).addBox(-1.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(-0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 31).addBox(-1.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 31).addBox(0.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.0F, 18.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(78, 26).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 26).addBox(-1.5F, 4.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 31).addBox(-1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(12, 31).addBox(-1.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(-0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 31).addBox(-1.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 31).addBox(0.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(30, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(78, 26).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 26).addBox(-1.5F, 4.5F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 31).addBox(-1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.09F))
				.texOffs(12, 31).addBox(-1.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(-0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 31).addBox(0.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 31).addBox(-1.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(16, 31).addBox(0.0F, 4.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.0F, 18.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
