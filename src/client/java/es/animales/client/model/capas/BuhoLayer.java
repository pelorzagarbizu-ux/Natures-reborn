package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BuhoLayer {
	private BuhoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-3.0F, -2.75F, -4.0F, 6.0F, 5.5F, 3.5F)
				.texOffs(15, 14).addBox(-3.375F, -3.0F, -1.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(19, 27).addBox(-2.5F, -2.4F, 3.5F, 5.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.25F, -1.0821F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 36).addBox(-2.0F, -0.5F, -0.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 4.5F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(-3.4F, -2.9F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 5.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(3.4F, -2.9F, -3.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 14).addBox(0.0F, 0.0F, 0.3F, 0.5F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 5.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(39, 14).addBox(-3.625F, -5.0F, -2.9F, 7.0F, 5.5F, 5.0F)
				.texOffs(22, 36).addBox(-3.0F, -5.5F, -2.0F, 6.0F, 1.0F, 4.0F)
				.texOffs(58, 42).addBox(-0.5F, -2.25F, -3.6F, 1.0F, 1.5F, 1.0F)
				.texOffs(33, 27).addBox(-3.0F, -0.2F, -2.4F, 6.0F, 1.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.1F, -0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(38, 42).addBox(-0.75F, -1.6F, -0.5F, 1.5F, 2.0F, 1.0F)
				.texOffs(0, 46).addBox(-0.6F, -2.75F, -0.35F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -4.6F, -1.2F, -0.2443F, 0.0F, -0.2793F));
		PartDefinition p9 = p7.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(43, 42).addBox(-0.75F, -1.6F, -0.5F, 1.5F, 2.0F, 1.0F)
				.texOffs(4, 46).addBox(-0.3F, -2.75F, -0.35F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -4.6F, -1.2F, -0.2443F, 0.0F, 0.2793F));
		PartDefinition p10 = p7.addOrReplaceChild("lids", CubeListBuilder.create()
				.texOffs(48, 42).addBox(-2.6F, -0.5F, 0.0F, 2.0F, 2.0F, 0.5F)
				.texOffs(53, 42).addBox(0.5F, -0.5F, 0.0F, 2.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p7.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(8, 46).addBox(-0.375F, -0.1F, -0.6F, 1.0F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.9F, -2.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(-1.7F, 20.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(22, 42).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.25F, 0.0F, -1.9F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(11, 36).addBox(-1.25F, -0.5F, -1.375F, 2.5F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(1.7F, 20.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 42).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(11, 42).addBox(-1.25F, 0.0F, -1.9F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
