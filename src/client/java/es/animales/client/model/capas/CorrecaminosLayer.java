package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CorrecaminosLayer {
	private CorrecaminosLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(32, 9).addBox(-1.8F, -1.9F, -3.75F, 3.5F, 4.0F, 3.0F)
				.texOffs(0, 9).addBox(-2.0F, -2.1F, -1.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(32, 17).addBox(-1.5F, -1.5F, 2.5F, 3.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(10, 17).addBox(-1.3F, -0.45F, -0.5F, 2.5F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 3.75F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(16, 9).addBox(-1.125F, -0.3F, -0.25F, 2.0F, 0.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.6F, 0.0F, 0.0F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(-2.0F, -1.9F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(13, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p6 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(26, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(2.0F, -1.9F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(39, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p8 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.2F, -3.4F, -1.1F, 2.5F, 4.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.9F, -3.0F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(45, 9).addBox(-1.5F, -2.6F, -1.9F, 3.0F, 3.0F, 3.5F)
				.texOffs(14, 24).addBox(-0.55F, -1.4F, -4.4F, 1.0F, 1.0F, 3.0F)
				.texOffs(46, 24).addBox(-0.4F, -1.3F, -5.9F, 1.0F, 1.0F, 2.0F)
				.texOffs(52, 24).addBox(-0.3F, -0.8F, -6.1F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(42, 17).addBox(-0.45F, -0.05F, -3.75F, 1.0F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(52, 17).addBox(-0.625F, -1.9F, -1.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(22, 24).addBox(-0.5F, -1.25F, 0.75F, 1.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.6F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-0.8F, -0.5F, -0.95F, 1.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(-1.1F, 17.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 24).addBox(-0.675F, 0.0F, -1.7F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(7, 24).addBox(-0.8F, -0.5F, -0.95F, 1.5F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(1.1F, 17.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 17).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 5.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(37, 24).addBox(-1.075F, 0.0F, -1.7F, 2.0F, 0.5F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
