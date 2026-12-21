package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ChuckwallaLayer {
	private ChuckwallaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F)
				.texOffs(12, 13).addBox(-2.5F, -1.7F, -6.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(0, 19).addBox(-3.0F, -2.5F, 2.5F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(58, 19).addBox(-0.5F, -3.0F, -3.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 19).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 19).addBox(-0.5F, -3.0F, 1.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(58, 19).addBox(-0.5F, -3.0F, 3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 19.4733F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.5F, -1.2F, 0.0F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.0F, -0.7F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(50, 13).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(40, 13).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(16, 19).addBox(-2.0F, -2.5F, -2.5F, 4.0F, 1.0F, 2.0F)
				.texOffs(26, 13).addBox(-1.5F, 1.5F, -4.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(36, 19).addBox(-3.0F, -2.0F, -2.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(42, 19).addBox(2.0F, -2.0F, -2.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(48, 19).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.9733F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(28, 19).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 22).addBox(-1.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 22).addBox(0.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, 21.1733F, -2.5F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(28, 19).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 22).addBox(-1.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 22).addBox(0.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, 21.1733F, -2.5F, 0.0F, 0.0F, 0.9599F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(58, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(28, 19).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 22).addBox(-1.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 22).addBox(0.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, 21.1733F, 2.5F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(58, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(28, 19).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 22).addBox(-1.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 22).addBox(0.0F, 2.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, 21.1733F, 2.5F, 0.0F, 0.0F, 0.9599F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
