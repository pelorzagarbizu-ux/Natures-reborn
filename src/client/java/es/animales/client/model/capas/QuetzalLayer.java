package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class QuetzalLayer {
	private QuetzalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(31, 20).addBox(-1.95F, -2.1F, -3.25F, 4.0F, 4.0F, 3.0F)
				.texOffs(0, 11).addBox(-2.125F, -2.25F, -0.5F, 4.0F, 4.5F, 4.0F)
				.texOffs(11, 35).addBox(-1.5F, -1.6F, 2.9F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 17.25F, 0.0F, -0.7679F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 28).addBox(-1.375F, 0.1F, -0.4F, 3.0F, 0.5F, 5.5F)
				.texOffs(31, 28).addBox(-1.45F, -0.6F, -0.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 3.4F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(16, 11).addBox(-1.3F, -0.25F, -0.3F, 1.0F, 0.5F, 7.0F)
				.texOffs(32, 11).addBox(0.2F, -0.35F, -0.3F, 1.0F, 0.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.2269F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(48, 11).addBox(-1.3F, -0.25F, -0.3F, 1.0F, 0.5F, 7.0F)
				.texOffs(0, 20).addBox(0.2F, -0.35F, -0.3F, 1.0F, 0.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.25F, 0.0873F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("tail_end", CubeListBuilder.create()
				.texOffs(45, 20).addBox(-1.3F, -0.25F, -0.3F, 1.0F, 0.5F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(0, 28).addBox(0.2F, -0.35F, -0.3F, 1.0F, 0.5F, 6.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.7F, 0.0F, 0.0F, 0.5F, 4.0F, 7.0F, new CubeDeformation(0.18F)),
			PartPose.offsetAndRotation(-2.15F, -2.25F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p8 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(15, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 4.0F, 7.0F),
			PartPose.offsetAndRotation(2.15F, -2.25F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p10 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 20).addBox(-1.75F, -3.25F, -2.1F, 3.5F, 3.5F, 4.0F)
				.texOffs(45, 28).addBox(-1.55F, 0.1F, -1.6F, 3.0F, 1.5F, 3.0F)
				.texOffs(9, 40).addBox(-0.75F, -1.4F, -3.25F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 13.75F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-0.875F, -1.25F, -1.75F, 2.0F, 1.5F, 3.5F)
				.texOffs(20, 35).addBox(-0.45F, -1.75F, -1.0F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -3.1F, -0.6F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p12 = p10.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(15, 40).addBox(-0.55F, -0.05F, -1.0F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.35F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(27, 35).addBox(-0.8F, -0.5F, -0.875F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.1F, 19.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(41, 35).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(49, 35).addBox(-0.875F, 0.0F, -1.55F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(34, 35).addBox(-0.8F, -0.5F, -0.875F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.1F, 19.75F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 35).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-0.875F, 0.0F, -1.55F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
