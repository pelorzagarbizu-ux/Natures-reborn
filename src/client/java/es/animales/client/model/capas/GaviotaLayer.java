package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class GaviotaLayer {
	private GaviotaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(39, 13).addBox(-2.2F, -2.4F, -4.0F, 4.5F, 4.5F, 3.0F)
				.texOffs(19, 13).addBox(-2.5F, -2.6F, -1.25F, 5.0F, 5.0F, 5.0F)
				.texOffs(27, 26).addBox(-1.8F, -1.9F, 3.0F, 3.5F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.25F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 26).addBox(-1.5F, -0.45F, -0.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.9F, 4.5F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.75F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(-2.5F, -2.3F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 3.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 3.8F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(2.5F, -2.3F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 13).addBox(0.0F, 0.0F, 0.3F, 0.5F, 3.5F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 3.8F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(15, 26).addBox(-1.45F, -3.1F, -1.4F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 15.75F, -3.25F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.75F, -2.9F, -2.0F, 3.5F, 3.5F, 4.0F)
				.texOffs(22, 34).addBox(-0.7F, -1.4F, -4.4F, 1.5F, 1.0F, 3.0F)
				.texOffs(55, 34).addBox(-0.55F, -1.25F, -5.25F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(31, 34).addBox(-0.6F, -0.05F, -2.9F, 1.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.35F, -1.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(39, 34).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-1.3F, 19.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 26).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.25F, 0.0F, -2.0F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(47, 34).addBox(-0.875F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(1.3F, 19.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 26).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 34).addBox(-1.25F, 0.0F, -2.0F, 2.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
