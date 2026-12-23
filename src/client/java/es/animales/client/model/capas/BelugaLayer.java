package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BelugaLayer {
	private BelugaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.875F, -4.25F, -6.5F, 10.0F, 9.0F, 8.0F)
				.texOffs(36, 0).addBox(-4.375F, -4.0F, 1.25F, 9.0F, 8.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(92, 0).addBox(-3.875F, -3.25F, -4.25F, 8.0F, 7.0F, 5.0F)
				.texOffs(36, 27).addBox(-2.375F, 0.4F, -6.75F, 5.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, -5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("melon", CubeListBuilder.create()
				.texOffs(19, 17).addBox(-2.375F, -1.6F, -2.25F, 5.0F, 3.5F, 4.0F)
				.texOffs(52, 27).addBox(-2.0F, -2.1F, -1.0F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(53, 17).addBox(-2.125F, -0.1F, -4.6F, 4.0F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(37, 17).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, -4.25F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-3.25F, -3.125F, -1.0F, 6.5F, 6.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.0F, -2.125F, -0.5F, 4.0F, 4.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_fluke", CubeListBuilder.create()
				.texOffs(71, 17).addBox(-5.25F, -0.5F, 0.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(66, 27).addBox(-6.35F, -0.4F, 1.6875F, 3.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.2443F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("left_fluke", CubeListBuilder.create()
				.texOffs(91, 17).addBox(-0.5F, -0.53F, 0.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(77, 27).addBox(3.1625F, -0.4F, 1.6875F, 3.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2443F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-4.75F, -0.5F, 0.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-4.4F, 3.25F, -4.5F, 0.0F, 0.3142F, -0.5236F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(18, 27).addBox(0.0F, -0.5F, 0.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(4.4F, 3.25F, -4.5F, 0.0F, -0.3142F, 0.5236F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
