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
				.texOffs(0, 0).addBox(-6.0F, -6.0F, -9.0F, 12.0F, 12.0F, 18.0F)
				.texOffs(0, 43).addBox(-5.0F, -7.0F, -6.0F, 10.0F, 1.0F, 8.0F)
				.texOffs(0, 52).addBox(-3.0F, -7.0F, 2.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(0, 30).addBox(-5.0F, 6.0F, -6.0F, 10.0F, 1.0F, 12.0F)
				.texOffs(44, 30).addBox(-0.5F, -13.0F, 0.0F, 1.0F, 6.0F, 7.0F)
				.texOffs(82, 30).addBox(-0.5F, -18.0F, 1.0F, 1.0F, 5.0F, 5.0F)
				.texOffs(68, 52).addBox(-0.5F, -21.0F, 2.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-5.0F, -4.5F, -8.0F, 10.0F, 9.0F, 8.0F)
				.texOffs(48, 52).addBox(-4.0F, -3.5F, -10.0F, 8.0F, 5.0F, 2.0F)
				.texOffs(60, 30).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(54, 43).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(36, 43).addBox(-3.0F, -3.0F, 8.0F, 6.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(84, 43).addBox(-9.0F, -0.5F, 0.0F, 8.0F, 1.0F, 6.0F)
				.texOffs(84, 43).addBox(1.0F, -0.5F, 0.0F, 8.0F, 1.0F, 6.0F)
				.texOffs(90, 52).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(24, 52).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(76, 52).addBox(-9.0F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-6.0F, 4.0F, -4.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p7 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(24, 52).addBox(0.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(76, 52).addBox(6.0F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(6.0F, 4.0F, -4.0F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
