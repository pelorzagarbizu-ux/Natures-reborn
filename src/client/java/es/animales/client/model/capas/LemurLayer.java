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
				.texOffs(26, 0).addBox(-2.5F, -6.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(40, 23).addBox(-2.0F, -3.5F, -3.4F, 4.0F, 4.0F, 1.0F)
				.texOffs(0, 23).addBox(-2.0F, -6.8F, -2.0F, 4.0F, 1.0F, 4.0F)
				.texOffs(48, 13).addBox(-3.0F, -5.0F, -2.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(48, 13).addBox(2.0F, -5.0F, -2.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 2.5F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, -1.1345F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(20, 13).addBox(-2.5F, -4.0F, -2.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(16, 23).addBox(-1.5F, -2.5F, -5.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(40, 28).addBox(-1.0F, -2.8F, -5.4F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 28).addBox(-2.6F, -4.6F, -1.5F, 5.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 11.4F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(34, 28).addBox(-1.5F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(34, 28).addBox(-0.5F, -1.5F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(56, 13).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(50, 23).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 28).addBox(-1.0F, 6.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(46, 28).addBox(-1.0F, 6.5F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 28).addBox(0.0F, 6.5F, -2.3F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 13.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(56, 13).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(50, 23).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 28).addBox(-1.0F, 6.0F, -1.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(46, 28).addBox(-1.0F, 6.5F, -2.3F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 28).addBox(0.0F, 6.5F, -2.3F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 13.0F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(38, 13).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 4.0F, 3.0F)
				.texOffs(26, 28).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(28, 23).addBox(-1.0F, 6.0F, -2.5F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.75F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(38, 13).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 4.0F, 3.0F)
				.texOffs(26, 28).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(28, 23).addBox(-1.0F, 6.0F, -2.5F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.75F, 17.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
