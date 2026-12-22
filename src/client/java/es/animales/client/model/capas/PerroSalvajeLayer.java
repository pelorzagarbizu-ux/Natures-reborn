package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PerroSalvajeLayer {
	private PerroSalvajeLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 6.0F, 9.0F)
				.texOffs(28, 0).addBox(-2.0F, 0.5F, -3.5F, 4.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 13.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(34, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 4.5F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(46, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(24, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(46, 30).addBox(-3.5F, -2.0F, -2.5F, 1.0F, 3.0F, 2.0F)
				.texOffs(46, 30).addBox(2.5F, -2.0F, -2.5F, 1.0F, 3.0F, 2.0F)
				.texOffs(14, 30).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 2.0F, 3.0F)
				.texOffs(52, 30).addBox(-1.0F, -0.8F, -5.4F, 2.0F, 1.0F, 1.0F)
				.texOffs(38, 30).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(16, 15).addBox(-3.5F, -2.0F, -2.0F, 7.0F, 5.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(48, 23).addBox(-3.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(48, 23).addBox(1.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(36, 23).addBox(-2.5F, -5.0F, -0.5F, 5.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(-1.7F, -3.0F, -1.0F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(36, 23).addBox(-2.5F, -5.0F, -0.5F, 5.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(1.7F, -3.0F, -1.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(26, 30).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 23).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.7F, 15.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 23).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.7F, 15.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 23).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.7F, 15.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(12, 23).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 30).addBox(-1.5F, 8.0F, -2.0F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.7F, 15.0F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
