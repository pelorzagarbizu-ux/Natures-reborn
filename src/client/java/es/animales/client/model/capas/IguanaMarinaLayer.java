package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class IguanaMarinaLayer {
	private IguanaMarinaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-3.0F, -2.0F, -5.5F, 6.0F, 4.0F, 11.0F)
				.texOffs(34, 17).addBox(0.0F, -3.0F, -5.0F, 0.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 14.0F)
				.texOffs(34, 17).addBox(0.0F, -2.5F, 0.0F, 0.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, 0.05F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-2.0F, -1.5F, -4.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(50, 32).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 2.0F, 1.0F)
				.texOffs(16, 32).addBox(-2.0F, -3.5F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 19.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 32).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, -3.5F, 0.0F, 0.0F, 0.5F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 32).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, -3.5F, 0.0F, 0.0F, -0.5F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 32).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, 3.5F, 0.0F, 0.0F, 0.5F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 32).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, 3.5F, 0.0F, 0.0F, -0.5F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
