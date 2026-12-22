package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GuacharoLayer {
	private GuacharoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -3.0F, 7.0F, 6.0F, 6.0F)
				.texOffs(0, 12).addBox(-3.0F, 2.0F, -2.5F, 6.0F, 4.0F, 5.0F)
				.texOffs(62, 12).addBox(-2.5F, 6.0F, -2.0F, 5.0F, 2.0F, 4.0F)
				.texOffs(80, 12).addBox(-3.0F, -3.5F, -3.8F, 6.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.8727F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(26, 0).addBox(-2.0F, 0.0F, -1.5F, 1.0F, 5.0F, 5.0F)
				.texOffs(38, 0).addBox(-1.0F, 7.0F, 0.0F, 1.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(26, 0).addBox(0.0F, 0.0F, -1.0F, 1.0F, 7.0F, 5.0F)
				.texOffs(26, 0).addBox(1.0F, 0.0F, -1.5F, 1.0F, 5.0F, 5.0F)
				.texOffs(38, 0).addBox(0.0F, 7.0F, 0.0F, 1.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, -3.5F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(94, 12).addBox(-3.0F, 0.0F, -0.5F, 6.0F, 5.0F, 1.0F)
				.texOffs(94, 12).addBox(-3.5F, 4.0F, -0.5F, 7.0F, 4.0F, 1.0F)
				.texOffs(94, 12).addBox(-3.0F, 7.5F, -0.5F, 6.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-3.0F, -4.5F, -3.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(108, 12).addBox(-3.4F, -3.5F, -2.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(116, 12).addBox(2.4F, -3.5F, -2.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(0, 21).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 14.5F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(42, 21).addBox(-1.5F, -0.5F, -2.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(72, 21).addBox(-1.0F, 0.5F, -2.0F, 2.0F, 1.0F, 1.0F)
				.texOffs(78, 21).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(18, 21).addBox(-2.5F, -0.3F, -1.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(18, 21).addBox(1.5F, -0.3F, -1.5F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(26, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(30, 21).addBox(-1.5F, 2.5F, -2.5F, 3.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(-2.0F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(26, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(30, 21).addBox(-1.5F, 2.5F, -2.5F, 3.0F, 0.0F, 3.0F),
			PartPose.offsetAndRotation(2.0F, 21.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_flight", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-4.0F, -0.25F, -2.0F, 4.0F, 1.0F, 8.0F)
				.texOffs(52, 21).addBox(-4.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.5F, 12.5156F, -1.0532F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 8.0F)
				.texOffs(82, 21).addBox(-5.0F, 0.0F, -2.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(98, 21).addBox(-4.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(104, 21).addBox(-4.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(110, 21).addBox(-4.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(116, 21).addBox(-4.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(122, 21).addBox(-4.0F, 0.02F, 3.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(0, 26).addBox(-4.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(6, 26).addBox(-4.0F, 0.02F, 5.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_flight", CubeListBuilder.create()
				.texOffs(94, 0).addBox(0.0F, -0.25F, -2.0F, 4.0F, 1.0F, 8.0F)
				.texOffs(62, 21).addBox(0.0F, -0.5F, -2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.5F, 12.5156F, -1.0532F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tip", CubeListBuilder.create()
				.texOffs(42, 12).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 8.0F)
				.texOffs(90, 21).addBox(2.0F, 0.0F, -2.0F, 3.0F, 0.0F, 1.0F)
				.texOffs(12, 26).addBox(2.0F, 0.02F, -1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(18, 26).addBox(2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(24, 26).addBox(2.0F, 0.02F, 1.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(30, 26).addBox(2.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(36, 26).addBox(2.0F, 0.02F, 3.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(42, 26).addBox(2.0F, 0.0F, 4.0F, 2.0F, 0.0F, 1.0F)
				.texOffs(48, 26).addBox(2.0F, 0.02F, 5.0F, 2.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
