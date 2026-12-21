package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MofetaLayer {
	private MofetaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(20, 0).addBox(-3.0F, -2.8F, 0.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(34, 10).addBox(-3.6F, -1.6F, 0.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(34, 10).addBox(2.6F, -1.6F, 0.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(42, 10).addBox(-3.2F, -1.8F, -3.8F, 1.0F, 3.0F, 3.0F)
				.texOffs(42, 10).addBox(2.2F, -1.8F, -3.8F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(50, 10).addBox(-2.6F, -1.0F, 0.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(50, 10).addBox(1.6F, -1.0F, 0.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 4.0F, 0.7854F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.0F, 0.0F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 5.0F, 0.8727F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 10).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(44, 19).addBox(-1.0F, -0.5F, -5.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 24).addBox(-0.5F, -0.3F, -6.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 19).addBox(-2.7F, 0.0F, -2.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(52, 19).addBox(1.7F, 0.0F, -2.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(12, 19).addBox(-1.5F, -2.5F, -3.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(58, 19).addBox(-2.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(58, 19).addBox(1.4F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(8, 24).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(8, 24).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(24, 19).addBox(-1.0F, 1.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(14, 24).addBox(-1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 22.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(24, 19).addBox(-1.0F, 1.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(14, 24).addBox(-1.0F, 1.0F, -2.5F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 22.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(34, 19).addBox(-1.0F, 1.0F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(14, 24).addBox(-1.0F, 1.0F, -3.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.7F, 22.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(34, 19).addBox(-1.0F, 1.0F, -2.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(14, 24).addBox(-1.0F, 1.0F, -3.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.7F, 22.0F, 2.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
