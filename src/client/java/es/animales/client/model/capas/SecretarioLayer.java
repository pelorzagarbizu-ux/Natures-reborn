package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SecretarioLayer {
	private SecretarioLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-2.45F, -2.6F, -4.75F, 5.0F, 5.0F, 4.0F)
				.texOffs(76, 0).addBox(-2.8F, -2.9F, -1.5F, 5.5F, 6.0F, 5.0F)
				.texOffs(65, 14).addBox(-2.125F, -2.1F, 3.0F, 4.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.75F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(113, 14).addBox(-1.625F, -0.5F, -0.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 4.75F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(105, 0).addBox(-0.875F, -0.35F, -0.25F, 2.0F, 1.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.5F, 9.0F),
			PartPose.offsetAndRotation(-2.8F, -2.6F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.0F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p6 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.5F, 9.0F),
			PartPose.offsetAndRotation(2.8F, -2.6F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(58, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.0F, 8.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p8 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(55, 14).addBox(-1.3F, -4.25F, -1.2F, 2.5F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 6.9F, -3.6F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-1.8F, -3.0F, -2.1F, 3.5F, 3.5F, 4.0F)
				.texOffs(42, 23).addBox(-0.75F, -1.5F, -3.75F, 1.5F, 1.5F, 2.0F)
				.texOffs(85, 23).addBox(-0.5F, -1.2F, -4.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, -0.1F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(49, 23).addBox(-0.6F, -0.05F, -1.6F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.05F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("quill_0", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.375F, -0.3F, -0.25F, 1.0F, 0.5F, 4.5F)
				.texOffs(55, 23).addBox(-0.625F, -0.45F, 3.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-0.9F, -2.6F, 1.5F, 0.5236F, -0.2199F, 0.0F));
		PartDefinition p12 = p9.addOrReplaceChild("quill_1", CubeListBuilder.create()
				.texOffs(11, 23).addBox(-0.375F, -0.3F, -0.25F, 1.0F, 0.5F, 4.5F)
				.texOffs(61, 23).addBox(-0.625F, -0.45F, 3.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.9F, -2.6F, 1.5F, 0.5236F, 0.2199F, 0.0F));
		PartDefinition p13 = p9.addOrReplaceChild("quill_2", CubeListBuilder.create()
				.texOffs(77, 14).addBox(-0.375F, -0.3F, -0.25F, 1.0F, 0.5F, 5.0F)
				.texOffs(67, 23).addBox(-0.625F, -0.45F, 3.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 1.5F, 0.8029F, 0.0F, 0.0F));
		PartDefinition p14 = p9.addOrReplaceChild("quill_3", CubeListBuilder.create()
				.texOffs(89, 14).addBox(-0.375F, -0.3F, -0.25F, 1.0F, 0.5F, 5.0F)
				.texOffs(73, 23).addBox(-0.625F, -0.45F, 3.25F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-0.6F, -1.4F, 1.5F, 0.0698F, -0.1466F, 0.0F));
		PartDefinition p15 = p9.addOrReplaceChild("quill_4", CubeListBuilder.create()
				.texOffs(101, 14).addBox(-0.375F, -0.3F, -0.25F, 1.0F, 0.5F, 5.0F)
				.texOffs(79, 23).addBox(-0.625F, -0.45F, 3.25F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.6F, -1.4F, 1.5F, 0.0698F, 0.1466F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(18, 14).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, 10.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(97, 0).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 8.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 23).addBox(-1.125F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(29, 14).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(1.5F, 10.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 8.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 23).addBox(-1.125F, 0.0F, -1.8F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
