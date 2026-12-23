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
				.texOffs(20, 0).addBox(-2.125F, -2.5F, -4.75F, 4.0F, 4.5F, 5.0F)
				.texOffs(0, 0).addBox(-2.375F, -2.75F, 0.0F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(16, 10).addBox(-1.0F, -1.0F, -0.25F, 2.0F, 2.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, -1.75F, 4.25F, 0.9076F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.15F, -1.15F, -0.25F, 2.5F, 2.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.05F, -1.05F, -0.25F, 2.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2.375F, -3.0F, -3.25F, 5.0F, 4.0F, 4.0F)
				.texOffs(54, 18).addBox(-1.0F, -0.6F, -5.5F, 2.0F, 2.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(36, 25).addBox(-0.875F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, -2.6F, -0.6F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(42, 25).addBox(-0.875F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.9F, -2.6F, -0.6F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(14, 18).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-1.5F, 18.0F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-0.875F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 18).addBox(-0.875F, -1.5F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(1.5F, 18.0F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(9, 25).addBox(-0.875F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(31, 10).addBox(-1.05F, -1.75F, -1.5F, 2.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 17.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 25).addBox(-0.875F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(41, 10).addBox(-1.05F, -1.75F, -1.5F, 2.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 17.5F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(48, 18).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(27, 25).addBox(-0.875F, 0.0F, -1.5F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
