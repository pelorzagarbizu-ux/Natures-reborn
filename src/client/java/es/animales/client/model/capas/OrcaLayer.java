package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrcaLayer {
	private OrcaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -7.75F, 13.0F, 12.0F, 9.5F)
				.texOffs(45, 0).addBox(-5.75F, -5.5F, 1.5F, 11.5F, 11.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-5.5F, -4.75F, -7.0F, 11.0F, 7.5F, 8.0F)
				.texOffs(86, 38).addBox(-5.0F, 2.5F, -3.0F, 10.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 38).addBox(-4.0F, -2.6F, -9.75F, 8.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(63, 22).addBox(-3.625F, -0.25F, -8.25F, 7.0F, 2.0F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 2.6F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(94, 22).addBox(-0.75F, -4.0F, -2.5F, 1.5F, 5.0F, 5.5F)
				.texOffs(22, 38).addBox(-0.625F, -7.5F, -1.25F, 1.0F, 4.0F, 4.0F)
				.texOffs(52, 46).addBox(-0.5F, -10.0F, 0.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -5.5F, 1.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(83, 0).addBox(-4.375F, -4.25F, -1.0F, 9.0F, 8.5F, 8.5F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 8.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(38, 22).addBox(-2.625F, -2.75F, -0.5F, 5.0F, 5.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_fluke", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-8.0F, -0.6F, 0.0F, 8.5F, 1.0F, 4.5F)
				.texOffs(60, 46).addBox(-9.1F, -0.48F, 2.025F, 4.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.4189F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("left_fluke", CubeListBuilder.create()
				.texOffs(26, 46).addBox(-0.5F, -0.63F, 0.0F, 8.5F, 1.0F, 4.5F)
				.texOffs(75, 46).addBox(4.675F, -0.48F, 2.025F, 4.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(32, 38).addBox(-8.0F, -0.625F, 0.0F, 8.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(-5.75F, 4.0F, -5.5F, 0.0F, 0.4189F, -0.5236F));
		PartDefinition p11 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(59, 38).addBox(0.0F, -0.625F, 0.0F, 8.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(5.75F, 4.0F, -5.5F, 0.0F, -0.4189F, 0.5236F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
