package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PajaroCarpinteroLayer {
	private PajaroCarpinteroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 9).addBox(-1.8F, -1.9F, -3.0F, 3.5F, 4.0F, 3.0F)
				.texOffs(46, 0).addBox(-1.95F, -2.0F, -0.5F, 4.0F, 4.0F, 3.0F)
				.texOffs(0, 16).addBox(-1.375F, -1.4F, 2.5F, 3.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 18.25F, 0.0F, -0.5585F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 9).addBox(-1.0F, -0.4F, -0.25F, 2.0F, 1.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 3.5F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.6F, 0.0F, 0.0F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(-2.0F, -2.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(13, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(2.0F, -2.0F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(36, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(13, 9).addBox(-1.5F, -3.4F, -2.0F, 3.0F, 3.0F, 3.5F)
				.texOffs(39, 9).addBox(-1.25F, -0.75F, -1.25F, 2.5F, 2.0F, 2.5F)
				.texOffs(9, 16).addBox(-0.5F, -1.75F, -5.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 15.5F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(17, 16).addBox(-0.4F, -0.05F, -3.0F, 1.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.9F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(49, 9).addBox(-0.75F, -1.6F, -1.0F, 1.5F, 2.0F, 3.0F)
				.texOffs(25, 16).addBox(-0.55F, -1.5F, 1.4F, 1.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.1F, -0.5F, 0.384F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(31, 16).addBox(-0.7F, -0.5F, -0.8F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.0F, 20.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(43, 16).addBox(-0.35F, -1.0F, -0.25F, 0.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 16).addBox(-0.875F, 0.0F, -1.35F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(37, 16).addBox(-0.7F, -0.5F, -0.8F, 1.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.0F, 20.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(45, 16).addBox(-0.35F, -1.0F, -0.25F, 0.5F, 3.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-0.875F, 0.0F, -1.35F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
