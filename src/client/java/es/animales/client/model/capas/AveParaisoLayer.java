package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AveParaisoLayer {
	private AveParaisoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(63, 23).addBox(-1.875F, -2.0F, -3.1F, 4.0F, 4.0F, 3.0F)
				.texOffs(48, 23).addBox(-2.0F, -2.1F, -0.5F, 4.0F, 4.0F, 3.5F)
				.texOffs(116, 23).addBox(-1.45F, -1.5F, 2.75F, 3.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 17.5F, 0.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("train", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, -0.6F, 1.5F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("plume_0", CubeListBuilder.create()
				.texOffs(29, 12).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 10.0F),
			PartPose.offsetAndRotation(-1.65F, 0.75F, 0.0F, -0.1571F, -0.2618F, -1.2566F));
		PartDefinition p4 = p2.addOrReplaceChild("plume_1", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 10.5F),
			PartPose.offsetAndRotation(-1.1F, 0.5F, 0.0F, -0.1047F, -0.1745F, -0.8378F));
		PartDefinition p5 = p2.addOrReplaceChild("plume_2", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 11.5F),
			PartPose.offsetAndRotation(-0.55F, 0.25F, 0.0F, -0.0524F, -0.0873F, -0.4189F));
		PartDefinition p6 = p2.addOrReplaceChild("plume_3", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p2.addOrReplaceChild("plume_4", CubeListBuilder.create()
				.texOffs(63, 0).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 11.5F),
			PartPose.offsetAndRotation(0.55F, 0.25F, 0.0F, -0.0524F, 0.0873F, 0.4189F));
		PartDefinition p8 = p2.addOrReplaceChild("plume_5", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 10.5F),
			PartPose.offsetAndRotation(1.1F, 0.5F, 0.0F, -0.1047F, 0.1745F, 0.8378F));
		PartDefinition p9 = p2.addOrReplaceChild("plume_6", CubeListBuilder.create()
				.texOffs(57, 12).addBox(-2.0F, -0.06F, 0.0F, 4.0F, 0.0F, 10.0F),
			PartPose.offsetAndRotation(1.65F, 0.75F, 0.0F, -0.1571F, 0.2618F, 1.2566F));
		PartDefinition p10 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(91, 23).addBox(-1.25F, -0.3F, -0.4F, 2.5F, 1.0F, 4.0F)
				.texOffs(85, 12).addBox(-0.625F, 0.0F, 3.0F, 0.0F, 0.0F, 10.0F)
				.texOffs(105, 12).addBox(0.375F, 0.0F, 3.0F, 0.0F, 0.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 3.25F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-0.7F, 0.0F, 0.0F, 0.5F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(-2.1F, -2.1F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(26, 23).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p13 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(13, 23).addBox(0.0F, 0.0F, 0.0F, 0.5F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(2.1F, -2.1F, -2.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(37, 23).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.65F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p15 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(77, 23).addBox(-1.7F, -3.1F, -2.0F, 3.5F, 3.5F, 3.5F)
				.texOffs(104, 23).addBox(-1.5F, 0.1F, -1.5F, 3.0F, 1.5F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 33).addBox(-0.625F, -1.5F, -4.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 14.6F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(47, 33).addBox(-0.5F, -0.05F, -2.1F, 1.0F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.45F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(7, 33).addBox(-0.8F, -0.5F, -0.875F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.1F, 19.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(21, 33).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(29, 33).addBox(-0.95F, 0.0F, -1.65F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 33).addBox(-0.8F, -0.5F, -0.875F, 1.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.1F, 19.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(25, 33).addBox(-0.375F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 33).addBox(-0.95F, 0.0F, -1.65F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
