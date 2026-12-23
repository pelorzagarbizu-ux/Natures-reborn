package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CisneLayer {
	private CisneLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-3.25F, -2.75F, -6.0F, 6.5F, 6.0F, 4.0F)
				.texOffs(96, 0).addBox(-4.0F, -3.5F, -3.0F, 8.0F, 7.0F, 7.5F)
				.texOffs(21, 17).addBox(-3.25F, -3.0F, 4.0F, 6.5F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.25F, 0.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(83, 17).addBox(-2.25F, -1.25F, -0.5F, 4.5F, 2.5F, 2.5F)
				.texOffs(0, 27).addBox(-1.5F, -0.75F, 1.5F, 3.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.25F, 6.5F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 11.5F),
			PartPose.offsetAndRotation(-3.75F, -3.75F, -4.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.5F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 5.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(25, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 11.5F),
			PartPose.offsetAndRotation(3.75F, -3.75F, -4.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(73, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.5F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 5.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(48, 17).addBox(-1.55F, -3.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(75, 17).addBox(-1.125F, -6.75F, -1.1F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.75F, -5.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(40, 17).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -6.25F, 0.0F, -0.6283F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 17).addBox(-1.75F, -2.5F, -2.25F, 3.5F, 3.0F, 4.0F)
				.texOffs(10, 27).addBox(-1.125F, -0.9F, -5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 27).addBox(-0.625F, -1.75F, -3.1F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.75F, 0.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(20, 27).addBox(-0.95F, 0.0F, -2.75F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(30, 27).addBox(-1.05F, -0.5F, -1.125F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.9F, 20.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(97, 17).addBox(-1.5F, -0.15F, -2.05F, 3.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(38, 27).addBox(-1.05F, -0.5F, -1.125F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.9F, 20.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(109, 17).addBox(-1.5F, -0.15F, -2.05F, 3.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.65F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
