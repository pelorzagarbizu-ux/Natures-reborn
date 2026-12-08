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
				.texOffs(0, 0).addBox(-6.0F, -6.0F, -13.0F, 12.0F, 12.0F, 26.0F)
				.texOffs(0, 38).addBox(-5.0F, -6.6F, -11.0F, 10.0F, 1.0F, 22.0F)
				.texOffs(64, 38).addBox(-5.0F, 5.6F, -11.0F, 10.0F, 1.0F, 20.0F)
				.texOffs(72, 61).addBox(0.0F, -18.0F, 0.0F, 1.0F, 12.0F, 5.0F)
				.texOffs(8, 87).addBox(-3.0F, -6.1F, 3.0F, 6.0F, 0.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 61).addBox(-5.5F, -5.0F, -8.0F, 11.0F, 10.0F, 8.0F)
				.texOffs(82, 79).addBox(-4.5F, -4.0F, -9.0F, 9.0F, 7.0F, 1.0F)
				.texOffs(0, 87).addBox(-5.6F, -4.0F, -5.0F, 0.0F, 2.0F, 4.0F)
				.texOffs(0, 87).addBox(5.6F, -4.0F, -5.0F, 0.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(50, 79).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 61).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(0, 79).addBox(-9.0F, -0.5F, 0.0F, 18.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(102, 79).addBox(-7.0F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(-6.0F, 4.0F, -6.5F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p7 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(102, 79).addBox(0.0F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(6.0F, 4.0F, -6.5F, 0.0F, 0.0F, -0.5236F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
