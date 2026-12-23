package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraColosoPiernasLayer {
	private ArmaduraColosoPiernasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-4.4F, 8.2F, -2.5F, 9.0F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("q187", CubeListBuilder.create()
				.texOffs(46, 24).addBox(-1.9F, 0.0F, -0.5F, 4.0F, 4.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -2.8F, -0.05F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.45F, -0.42F, -2.465F, 5.0F, 10.0F, 5.0F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("q188", CubeListBuilder.create()
				.texOffs(24, 24).addBox(-2.1F, -1.8F, -1.0F, 4.0F, 4.0F, 1.5F)
				.texOffs(56, 24).addBox(-0.8F, -0.6F, -2.0F, 1.5F, 1.5F, 1.0F)
				.texOffs(5, 32).addBox(-0.45F, -0.2F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.38F, -2.365F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("q189", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-1.0F, -0.2F, -2.9F, 1.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(-2.2F, -0.02F, 0.035F, 0.0F, 0.0F, 0.14F));
		PartDefinition p9 = p6.addOrReplaceChild("q190", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.9F, 0.0F, -2.6F, 1.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(-2.4F, 2.58F, 0.035F, 0.0F, 0.0F, 0.1F));
		PartDefinition p10 = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.45F, -0.4F, -2.5F, 5.0F, 10.0F, 5.0F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("q191", CubeListBuilder.create()
				.texOffs(35, 24).addBox(-2.1F, -1.8F, -1.0F, 4.0F, 4.0F, 1.5F)
				.texOffs(0, 32).addBox(-0.8F, -0.6F, -2.0F, 1.5F, 1.5F, 1.0F)
				.texOffs(9, 32).addBox(-0.45F, -0.2F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 4.4F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p11.addOrReplaceChild("q192", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-0.2F, -0.2F, -2.9F, 1.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(2.2F, 0.0F, 0.0F, 0.0F, 0.0F, -0.14F));
		PartDefinition p14 = p11.addOrReplaceChild("q193", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-0.1F, 0.0F, -2.6F, 1.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(2.4F, 2.6F, 0.0F, 0.0F, 0.0F, -0.1F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
