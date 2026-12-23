package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GuacharoLayer {
	private GuacharoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-2.375F, -2.4F, -3.75F, 5.0F, 5.0F, 3.0F)
				.texOffs(15, 14).addBox(-2.625F, -2.6F, -1.0F, 5.0F, 5.0F, 4.5F)
				.texOffs(37, 27).addBox(-2.0F, -1.9F, 3.0F, 4.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.75F, -0.5F, -0.5F, 3.5F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, -0.9F, 4.5F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8F, 0.0F, 0.0F, 1.0F, 4.5F, 9.0F),
			PartPose.offsetAndRotation(-2.7F, -2.6F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 5.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 4.4F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.5F, 9.0F),
			PartPose.offsetAndRotation(2.7F, -2.6F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 14).addBox(0.0F, 0.0F, 0.3F, 0.5F, 5.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 4.4F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 14).addBox(-2.25F, -3.75F, -2.5F, 4.5F, 4.0F, 4.5F)
				.texOffs(0, 35).addBox(-1.0F, -2.0F, -4.25F, 2.0F, 1.5F, 2.0F)
				.texOffs(7, 39).addBox(-0.625F, -1.6F, -5.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(32, 35).addBox(-2.125F, -1.4F, -3.4F, 4.0F, 2.0F, 0.5F)
				.texOffs(49, 27).addBox(-2.0F, 0.1F, -2.0F, 4.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 14.9F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-0.8F, 0.0F, -1.75F, 1.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(8, 35).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 20.4F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 35).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 35).addBox(-1.0F, -0.1F, -1.5F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(16, 35).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 20.4F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(28, 35).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(50, 35).addBox(-1.0F, -0.1F, -1.5F, 2.0F, 0.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
