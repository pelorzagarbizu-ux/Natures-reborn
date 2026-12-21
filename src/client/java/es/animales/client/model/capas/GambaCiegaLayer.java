package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GambaCiegaLayer {
	private GambaCiegaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(12, 0).addBox(-1.0F, -2.0F, -3.0F, 2.0F, 3.0F, 3.0F)
				.texOffs(50, 0).addBox(-1.0F, -3.0F, -5.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(22, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(30, 0).addBox(-1.0F, 0.0F, 2.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 0).addBox(-1.0F, -1.0F, -8.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(0, 0).addBox(0.0F, -1.0F, -8.0F, 1.0F, 1.0F, 5.0F)
				.texOffs(58, 0).addBox(-2.0F, 1.0F, -2.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(58, 0).addBox(1.0F, 1.0F, -2.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(58, 0).addBox(-2.0F, 1.0F, 0.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(58, 0).addBox(1.0F, 1.0F, 0.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
