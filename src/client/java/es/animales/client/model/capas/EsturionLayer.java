package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EsturionLayer {
	private EsturionLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, -4.0F, 3.0F, 3.0F, 9.0F)
				.texOffs(24, 0).addBox(-1.0F, -1.5F, -8.0F, 2.0F, 3.0F, 4.0F)
				.texOffs(0, 12).addBox(-1.0F, -0.5F, 5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(36, 0).addBox(0.0F, -2.5F, -1.0F, 0.0F, 1.0F, 6.0F)
				.texOffs(56, 0).addBox(0.0F, 1.5F, 2.0F, 0.0F, 1.0F, 4.0F)
				.texOffs(22, 12).addBox(1.5F, 0.75F, -4.0F, 2.0F, 0.0F, 2.0F)
				.texOffs(30, 12).addBox(-3.5F, 0.75F, -4.0F, 2.0F, 0.0F, 2.0F)
				.texOffs(14, 12).addBox(-1.0F, -0.5F, -10.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(10, 12).addBox(1.0F, 0.5F, -8.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(10, 12).addBox(-1.0F, 0.5F, -8.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(48, 0).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
