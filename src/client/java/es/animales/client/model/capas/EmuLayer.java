package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EmuLayer {
	private EmuLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(29, 0).addBox(-3.5F, -3.4F, -6.25F, 7.0F, 7.0F, 5.0F)
				.texOffs(0, 0).addBox(-4.25F, -4.0F, -2.4F, 8.5F, 8.5F, 6.0F)
				.texOffs(53, 0).addBox(-3.625F, -3.0F, 3.25F, 7.0F, 7.5F, 4.0F)
				.texOffs(74, 15).addBox(-2.875F, -0.5F, 5.75F, 6.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(115, 15).addBox(-2.25F, -0.75F, -0.5F, 4.5F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(75, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(-4.0F, -2.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(89, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(4.0F, -2.75F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(54, 15).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.7F, -3.25F, -1.75F, 3.5F, 5.0F, 3.5F)
				.texOffs(105, 15).addBox(-1.2F, -7.0F, -1.25F, 2.5F, 5.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, -5.75F, 0.384F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(66, 15).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(90, 15).addBox(-1.75F, -3.0F, -2.0F, 3.5F, 3.5F, 4.0F)
				.texOffs(39, 24).addBox(-1.2F, -1.0F, -4.25F, 2.5F, 1.0F, 2.5F)
				.texOffs(28, 24).addBox(-1.25F, -3.75F, -1.5F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -5.75F, 0.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(49, 24).addBox(-1.0F, -0.1F, -2.3F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.05F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(14, 15).addBox(-1.5F, -0.5F, -1.875F, 3.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 11.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(103, 0).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 9.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.5F, 0.0F, -2.9F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-1.5F, -0.5F, -1.875F, 3.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 11.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(109, 0).addBox(-0.7F, -1.0F, -0.75F, 1.5F, 9.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 24).addBox(-1.5F, 0.0F, -2.9F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.85F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
