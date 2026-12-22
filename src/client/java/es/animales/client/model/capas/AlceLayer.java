package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AlceLayer {
	private AlceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-5.0F, -6.0F, -12.0F, 10.0F, 12.0F, 11.0F)
				.texOffs(0, 0).addBox(-4.5F, -5.0F, -1.0F, 9.0F, 10.0F, 13.0F)
				.texOffs(0, 23).addBox(-4.0F, -9.0F, -11.0F, 8.0F, 4.0F, 9.0F)
				.texOffs(60, 45).addBox(-3.0F, -10.0F, -9.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(0, 36).addBox(-4.0F, -6.6F, -10.5F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(78, 23).addBox(-4.5F, -5.0F, -12.6F, 9.0F, 9.0F, 1.0F)
				.texOffs(82, 36).addBox(-4.0F, 5.6F, -10.0F, 8.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 2.48F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 53).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 12.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 45).addBox(-2.5F, -3.0F, -1.0F, 5.0F, 5.0F, 3.0F)
				.texOffs(34, 23).addBox(-3.0F, -3.5F, -5.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(56, 23).addBox(-2.5F, -2.5F, -11.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(32, 36).addBox(-3.0F, -2.0F, -13.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(56, 53).addBox(-2.5F, 3.5F, -12.5F, 5.0F, 1.0F, 2.0F)
				.texOffs(114, 23).addBox(0.0F, 2.5F, -7.0F, 0.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.02F, -12.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(34, 53).addBox(-1.5F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(50, 36).addBox(-9.0F, -1.5F, -1.5F, 9.0F, 1.0F, 7.0F)
				.texOffs(82, 45).addBox(-8.0F, -2.0F, -1.0F, 7.0F, 1.0F, 5.0F)
				.texOffs(70, 53).addBox(-7.0F, -1.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(48, 53).addBox(-9.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(-9.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(-9.0F, -4.0F, 2.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(-9.0F, -4.0F, 4.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(-7.0F, -4.0F, 5.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(36, 45).addBox(-15.0F, -2.5F, -1.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(22, 53).addBox(-15.0F, -7.5F, -1.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(22, 53).addBox(-15.0F, -7.5F, 1.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(22, 53).addBox(-15.0F, -7.5F, 4.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(76, 53).addBox(-7.0F, -1.0F, 0.5F, 7.0F, 1.0F, 1.0F)
				.texOffs(52, 53).addBox(-3.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(26, 53).addBox(-5.0F, -6.0F, 0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(30, 53).addBox(-7.0F, -5.0F, 0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.5F, -2.5F, -0.5236F, 0.0F, -0.2443F));
		PartDefinition p5 = p3.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(34, 53).addBox(-0.5F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(50, 36).addBox(0.0F, -1.5F, -1.5F, 9.0F, 1.0F, 7.0F)
				.texOffs(82, 45).addBox(1.0F, -2.0F, -1.0F, 7.0F, 1.0F, 5.0F)
				.texOffs(70, 53).addBox(3.0F, -1.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(48, 53).addBox(8.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(8.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(8.0F, -4.0F, 2.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(8.0F, -4.0F, 4.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(48, 53).addBox(6.0F, -4.0F, 5.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(36, 45).addBox(9.0F, -2.5F, -1.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(22, 53).addBox(14.0F, -7.5F, -1.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(22, 53).addBox(14.0F, -7.5F, 1.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(22, 53).addBox(14.0F, -7.5F, 4.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(76, 53).addBox(0.0F, -1.0F, 0.5F, 7.0F, 1.0F, 1.0F)
				.texOffs(52, 53).addBox(2.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(26, 53).addBox(4.0F, -6.0F, 0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(30, 53).addBox(6.0F, -5.0F, 0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.5F, -2.5F, -0.5236F, 0.0F, 0.2443F));
		PartDefinition p6 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(16, 53).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, -3.0F, -1.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p7 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(16, 53).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, -3.0F, -1.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(86, 0).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(106, 45).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(0, 53).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-3.2F, 7.48F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(86, 0).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(106, 45).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(0, 53).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(3.2F, 7.48F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(86, 0).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(0, 45).addBox(-2.5F, -1.8F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(0, 53).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-3.0F, 7.48F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(86, 0).addBox(-1.5F, 4.5F, -1.5F, 3.0F, 12.0F, 3.0F)
				.texOffs(0, 45).addBox(-2.5F, -1.8F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(0, 53).addBox(-2.0F, 14.5F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(3.0F, 7.48F, 8.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
