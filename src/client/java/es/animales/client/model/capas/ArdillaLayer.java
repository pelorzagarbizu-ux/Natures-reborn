package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArdillaLayer {
	private ArdillaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-1.5F, -5.0F, 0.0F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 2.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_top", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 1.309F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-1.5F, -2.0F, -2.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(12, 8).addBox(-1.0F, -0.5F, -3.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(18, 8).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(-1.0F, -2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(20, 8).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 0.0F),
			PartPose.offsetAndRotation(1.0F, -2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("acorn", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 8).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(8, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 22.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(8, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 22.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
