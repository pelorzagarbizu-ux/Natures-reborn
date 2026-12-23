package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CuervoLayer {
	private CuervoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.25F, -2.4F, -4.0F, 4.5F, 5.0F, 3.0F)
				.texOffs(16, 13).addBox(-2.5F, -2.6F, -1.25F, 5.0F, 5.0F, 4.5F)
				.texOffs(28, 25).addBox(-1.875F, -1.9F, 2.75F, 4.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.3142F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(40, 25).addBox(-1.5F, -0.45F, -0.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(34, 33).addBox(-1.75F, -0.35F, 2.75F, 3.5F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 4.25F, 0.0349F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(-2.5F, -2.4F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 4.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 4.15F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(20, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 9.0F),
			PartPose.offsetAndRotation(2.5F, -2.4F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 13).addBox(0.0F, 0.0F, 0.3F, 0.5F, 4.5F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 4.15F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(15, 25).addBox(-1.625F, -2.75F, -1.6F, 3.0F, 4.0F, 3.5F)
				.texOffs(10, 38).addBox(-1.125F, -0.6F, -2.1F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -3.1F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 13).addBox(-1.875F, -3.1F, -2.1F, 4.0F, 3.5F, 4.0F)
				.texOffs(54, 25).addBox(-0.875F, -1.75F, -4.75F, 2.0F, 1.5F, 3.0F)
				.texOffs(16, 38).addBox(-0.625F, -1.5F, -6.0F, 1.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -2.25F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-0.7F, -0.05F, -3.5F, 1.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -0.35F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(10, 33).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(-1.4F, 18.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 33).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(46, 33).addBox(-1.05F, 0.0F, -2.0F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(18, 33).addBox(-1.0F, -0.5F, -1.125F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(1.4F, 18.75F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 33).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 3.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-1.05F, 0.0F, -2.0F, 2.0F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
