package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraEscamasPiernasLayer {
	private ArmaduraEscamasPiernasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-4.4F, 8.2F, -2.5F, 9.0F, 4.0F, 5.0F)
				.texOffs(31, 24).addBox(-2.5F, 9.0F, -2.7F, 5.0F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.45F, -0.42F, -2.465F, 5.0F, 10.0F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("q142", CubeListBuilder.create()
				.texOffs(11, 24).addBox(-1.9F, -1.4F, -0.8F, 4.0F, 3.5F, 1.0F)
				.texOffs(42, 24).addBox(-0.7F, -0.6F, -1.2F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.38F, -2.365F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("q143", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-0.75F, 0.0F, -2.6F, 1.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(-2.2F, 0.18F, 0.035F, 0.0F, 0.0F, 0.14F));
		PartDefinition p8 = p5.addOrReplaceChild("q144", CubeListBuilder.create()
				.texOffs(52, 15).addBox(-0.7F, 0.0F, -2.3F, 1.0F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(-2.3F, 2.18F, 0.035F, 0.0F, 0.0F, 0.1F));
		PartDefinition p9 = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.45F, -0.4F, -2.5F, 5.0F, 10.0F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("q145", CubeListBuilder.create()
				.texOffs(21, 24).addBox(-1.9F, -1.4F, -0.8F, 4.0F, 3.5F, 1.0F)
				.texOffs(46, 24).addBox(-0.7F, -0.6F, -1.2F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 4.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p10.addOrReplaceChild("q146", CubeListBuilder.create()
				.texOffs(40, 15).addBox(-0.15F, 0.0F, -2.6F, 1.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(2.2F, 0.2F, 0.0F, 0.0F, 0.0F, -0.14F));
		PartDefinition p13 = p10.addOrReplaceChild("q147", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.1F, 0.0F, -2.3F, 1.0F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(2.3F, 2.2F, 0.0F, 0.0F, 0.0F, -0.1F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
