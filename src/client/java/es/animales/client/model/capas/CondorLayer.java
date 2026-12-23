package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CondorLayer {
	private CondorLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -3.25F, -4.75F, 6.0F, 7.0F, 4.0F)
				.texOffs(92, 0).addBox(-3.625F, -3.75F, -1.25F, 7.0F, 7.5F, 6.0F)
				.texOffs(20, 19).addBox(-2.75F, -2.75F, 4.25F, 5.5F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, -0.4538F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 19).addBox(-2.5F, -0.6F, -0.5F, 5.0F, 1.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, -1.1F, 6.0F, 0.2269F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.1F, 0.0F, 0.0F, 1.0F, 7.0F, 12.0F),
			PartPose.offsetAndRotation(-3.7F, -3.6F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 9.0F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 7.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(26, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 7.0F, 12.0F),
			PartPose.offsetAndRotation(3.7F, -3.6F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(72, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 9.0F, 9.5F),
			PartPose.offsetAndRotation(0.0F, 7.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(57, 19).addBox(-2.5F, -1.1F, -2.4F, 5.0F, 2.0F, 5.0F)
				.texOffs(0, 30).addBox(-1.875F, -1.9F, -1.9F, 4.0F, 1.0F, 4.0F)
				.texOffs(44, 30).addBox(-1.125F, -4.0F, -1.1F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 11.75F, -3.6F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(77, 19).addBox(-1.5F, -2.75F, -2.25F, 3.0F, 3.0F, 4.0F)
				.texOffs(68, 30).addBox(-0.8F, -1.6F, -4.5F, 1.5F, 1.5F, 2.5F)
				.texOffs(83, 30).addBox(-0.625F, -1.25F, -5.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.1F, 0.0F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(52, 30).addBox(-0.45F, -1.4F, -1.6F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(76, 30).addBox(-0.55F, 0.0F, -2.4F, 1.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(91, 19).addBox(-1.375F, -0.5F, -1.55F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-1.9F, 18.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(60, 30).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 30).addBox(-1.5F, 0.0F, -2.65F, 3.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(103, 19).addBox(-1.375F, -0.5F, -1.55F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(1.9F, 18.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(64, 30).addBox(-0.625F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 30).addBox(-1.5F, 0.0F, -2.65F, 3.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
