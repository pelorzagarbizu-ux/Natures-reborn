package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RataTopoDesnudaLayer {
	private RataTopoDesnudaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.5F, -4.5F, 5.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(54, 0).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(14, 13).addBox(-1.0F, 1.0F, -5.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(18, 13).addBox(0.0F, 1.0F, -5.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(42, 0).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(8, 13).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, 22.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 13).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, 22.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(8, 13).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, 22.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(8, 13).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, 22.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
