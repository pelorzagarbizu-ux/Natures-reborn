package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GarzaRealLayer {
	private GarzaRealLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(107, 0).addBox(-2.375F, -2.5F, -4.75F, 5.0F, 5.0F, 4.0F)
				.texOffs(78, 0).addBox(-2.625F, -2.75F, -1.4F, 5.0F, 5.5F, 5.5F)
				.texOffs(43, 14).addBox(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F)
				.texOffs(12, 23).addBox(-1.5F, 1.6F, -5.0F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.625F, -0.5F, -0.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, 5.25F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(-2.6F, -2.6F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 4.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(2.6F, -2.6F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(59, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 4.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.05F, -5.5F, -1.1F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.5F, -4.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(8, 14).addBox(-0.875F, -6.25F, -0.95F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -5.1F, 0.0F, -0.733F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(30, 14).addBox(-1.3F, -2.4F, -2.0F, 2.5F, 2.5F, 4.0F)
				.texOffs(92, 14).addBox(-0.625F, -1.25F, -5.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(20, 23).addBox(-0.45F, -1.1F, -8.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -6.25F, 0.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(55, 14).addBox(-0.6F, -0.2F, -0.2F, 0.5F, 0.5F, 5.0F)
				.texOffs(102, 14).addBox(0.2F, 0.1F, -0.2F, 0.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.1F, 1.4F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p11 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(16, 14).addBox(-0.45F, -0.05F, -5.75F, 1.0F, 0.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(111, 14).addBox(-0.95F, -0.5F, -1.1F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 12.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(99, 0).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 9.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(66, 14).addBox(-1.3F, -0.2F, -2.75F, 2.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(119, 14).addBox(-0.95F, -0.5F, -1.1F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 12.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(103, 0).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 9.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(79, 14).addBox(-1.3F, -0.2F, -2.75F, 2.5F, 0.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 8.7F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
