package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PezNapoleonLayer {
	private PezNapoleonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -3.5F, -3.0F, 4.0F, 7.0F, 7.0F)
				.texOffs(28, 0).addBox(-1.5F, -2.9F, -6.0F, 3.0F, 6.0F, 3.0F)
				.texOffs(40, 0).addBox(-1.5F, -2.5F, 4.0F, 3.0F, 5.0F, 2.0F)
				.texOffs(50, 0).addBox(0.0F, -6.5F, -1.0F, 0.0F, 3.0F, 4.0F)
				.texOffs(58, 0).addBox(0.0F, 3.5F, 1.0F, 0.0F, 2.0F, 3.0F)
				.texOffs(14, 14).addBox(2.0F, 1.75F, -3.0F, 2.0F, 0.0F, 2.0F)
				.texOffs(22, 14).addBox(-4.0F, 1.75F, -3.0F, 2.0F, 0.0F, 2.0F)
				.texOffs(0, 14).addBox(-2.0F, -4.5F, -6.0F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(22, 0).addBox(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
