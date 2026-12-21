package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LemurLayer {
	private LemurLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -8.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(0, 20).addBox(-2.5F, -7.0F, -1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(0, 20).addBox(1.5F, -7.0F, -1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(42, 12).addBox(-2.5F, -2.0F, -2.0F, 5.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 1.309F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 2.5F, -1.0472F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_2", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_3", CubeListBuilder.create()
				.texOffs(16, 12).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-3.0F, -4.5F, -2.0F, 6.0F, 5.0F, 4.0F)
				.texOffs(28, 20).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(46, 27).addBox(-1.0F, -2.3F, -5.6F, 2.0F, 1.0F, 1.0F)
				.texOffs(8, 27).addBox(-2.5F, -5.0F, -1.5F, 5.0F, 1.0F, 3.0F)
				.texOffs(34, 27).addBox(-3.5F, -2.5F, -0.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(34, 27).addBox(2.5F, -2.5F, -0.5F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-1.5F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.5F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-0.5F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.5F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(52, 20).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(24, 27).addBox(-1.0F, 6.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(52, 27).addBox(-1.0F, 6.5F, -2.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 27).addBox(0.0F, 6.5F, -2.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 16.3F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(8, 20).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(52, 20).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(24, 27).addBox(-1.0F, 6.5F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(52, 27).addBox(-1.0F, 6.5F, -2.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 27).addBox(0.0F, 6.5F, -2.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 16.3F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(32, 12).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 5.0F, 3.0F)
				.texOffs(0, 27).addBox(-1.0F, 3.5F, -1.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(40, 20).addBox(-1.0F, 6.5F, -3.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.75F, 16.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(32, 12).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 5.0F, 3.0F)
				.texOffs(0, 27).addBox(-1.0F, 3.5F, -1.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(40, 20).addBox(-1.0F, 6.5F, -3.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.75F, 16.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
