package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FlamencoLayer {
	private FlamencoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-2.375F, -2.4F, -4.0F, 5.0F, 5.0F, 3.5F)
				.texOffs(0, 12).addBox(-2.75F, -2.75F, -1.25F, 5.5F, 5.5F, 5.0F)
				.texOffs(45, 23).addBox(-2.0F, -2.0F, 3.25F, 4.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.375F, -0.5F, -0.5F, 3.0F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.0F, 8.0F),
			PartPose.offsetAndRotation(-2.75F, -2.4F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(21, 12).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 3.8F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(18, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 8.0F),
			PartPose.offsetAndRotation(2.75F, -2.4F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(36, 12).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 3.8F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(17, 23).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.75F, -3.5F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("neck_up", CubeListBuilder.create()
				.texOffs(39, 23).addBox(-0.85F, -4.75F, -0.85F, 1.5F, 5.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.6F, 0.0F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(25, 23).addBox(-1.75F, -3.0F, -1.9F, 3.5F, 3.0F, 3.5F)
				.texOffs(48, 32).addBox(-1.0F, -1.1F, -3.25F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 37).addBox(-0.95F, -0.7F, -4.5F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(56, 32).addBox(-0.8F, 0.0F, -2.6F, 1.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(12, 32).addBox(-0.95F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 11.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 11.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 32).addBox(-1.125F, 0.0F, -1.65F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 32).addBox(-0.95F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 11.25F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 11.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(38, 32).addBox(-1.125F, 0.0F, -1.65F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
