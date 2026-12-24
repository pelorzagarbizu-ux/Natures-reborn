package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CalaoLayer {
	private CalaoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(31, 14).addBox(-2.5F, -2.6F, -3.75F, 5.0F, 5.0F, 3.0F)
				.texOffs(70, 0).addBox(-2.75F, -2.75F, -0.75F, 5.5F, 6.0F, 5.0F)
				.texOffs(79, 14).addBox(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.75F, 0.0F, -0.4538F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(91, 0).addBox(-1.7F, -0.45F, -0.5F, 3.5F, 1.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, -0.9F, 4.75F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(-2.75F, -2.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(2.75F, -2.75F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(55, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 4.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.8F, -3.4F, -1.75F, 3.5F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 13.5F, -2.6F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(47, 14).addBox(-1.95F, -3.5F, -2.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(91, 14).addBox(-1.0F, -2.5F, -5.5F, 2.0F, 2.0F, 4.0F)
				.texOffs(0, 23).addBox(-0.875F, -2.1F, -8.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(40, 23).addBox(-0.7F, -1.4F, -9.5F, 1.5F, 1.5F, 2.0F)
				.texOffs(63, 14).addBox(-1.2F, -4.6F, -5.5F, 2.5F, 2.0F, 5.5F)
				.texOffs(47, 23).addBox(-0.95F, -4.25F, -6.25F, 2.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.75F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(14, 14).addBox(-0.75F, -0.05F, -6.75F, 1.5F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("fruit", CubeListBuilder.create()
				.texOffs(53, 23).addBox(-0.75F, -0.75F, -0.75F, 1.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(103, 14).addBox(-1.05F, -0.5F, -1.2F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-1.5F, 18.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 23).addBox(-1.2F, 0.0F, -1.9F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(112, 14).addBox(-1.05F, -0.5F, -1.2F, 2.0F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(1.5F, 18.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 23).addBox(-1.2F, 0.0F, -1.9F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.55F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
