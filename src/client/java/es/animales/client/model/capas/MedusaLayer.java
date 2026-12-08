package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MedusaLayer {
	private MedusaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -6.0F, -6.0F, 12.0F, 6.0F, 12.0F)
				.texOffs(0, 32).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("skirt", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tentacles_0", CubeListBuilder.create()
				.texOffs(32, 32).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 10.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("tentacles_1", CubeListBuilder.create()
				.texOffs(32, 32).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 10.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("arm_0", CubeListBuilder.create()
				.texOffs(52, 32).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 8.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("arm_1", CubeListBuilder.create()
				.texOffs(52, 32).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 8.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
