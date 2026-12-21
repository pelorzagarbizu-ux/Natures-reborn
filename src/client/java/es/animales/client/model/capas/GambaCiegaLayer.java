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
				.texOffs(18, 0).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 3.0F, 4.0F)
				.texOffs(16, 9).addBox(-1.0F, -3.0F, -6.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(36, 9).addBox(0.0F, -4.0F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(40, 9).addBox(-1.0F, -1.0F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(40, 9).addBox(0.0F, -1.0F, -5.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 9).addBox(-1.0F, 0.0F, -8.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 9).addBox(0.0F, 0.0F, -8.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 0).addBox(-1.0F, -1.0F, -13.0F, 1.0F, 1.0F, 8.0F)
				.texOffs(0, 0).addBox(0.0F, -1.0F, -13.0F, 1.0F, 1.0F, 8.0F)
				.texOffs(8, 9).addBox(-2.0F, 0.0F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(8, 9).addBox(1.0F, 0.0F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(30, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(38, 0).addBox(-1.0F, 0.0F, 2.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(46, 0).addBox(-1.0F, 1.0F, 4.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(44, 9).addBox(-2.0F, 3.0F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 9).addBox(1.0F, 3.0F, 0.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 9).addBox(-2.0F, 3.0F, 2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 9).addBox(1.0F, 3.0F, 2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(32, 9).addBox(-2.0F, 1.0F, -3.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 9).addBox(1.0F, 1.0F, -3.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 9).addBox(-2.0F, 1.0F, -2.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 9).addBox(1.0F, 1.0F, -2.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 9).addBox(-2.0F, 1.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 9).addBox(1.0F, 1.0F, -1.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(24, 9).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(54, 0).addBox(-3.0F, 0.0F, 0.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 0).addBox(1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
