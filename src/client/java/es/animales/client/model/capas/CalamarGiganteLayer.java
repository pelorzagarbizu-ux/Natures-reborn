package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CalamarGiganteLayer {
	private CalamarGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 9.0F)
				.texOffs(66, 0).addBox(-3.5F, -3.5F, 9.0F, 7.0F, 7.0F, 5.0F)
				.texOffs(20, 17).addBox(-2.5F, -2.5F, 14.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, -1.5F, 18.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("fins", CubeListBuilder.create()
				.texOffs(56, 17).addBox(-4.0F, -0.5F, 1.0F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.03F))
				.texOffs(12, 27).addBox(-8.0F, -0.5F, 3.0F, 16.0F, 1.0F, 4.0F)
				.texOffs(70, 27).addBox(-5.0F, -0.5F, 7.0F, 10.0F, 1.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(90, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 5.0F)
				.texOffs(62, 27).addBox(-1.0F, 0.5F, -6.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(52, 27).addBox(-1.0F, 3.5F, -3.5F, 2.0F, 1.0F, 3.0F)
				.texOffs(86, 17).addBox(-5.5F, -2.0F, -4.5F, 2.0F, 4.0F, 4.0F)
				.texOffs(98, 17).addBox(3.5F, -2.0F, -4.5F, 2.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("arm0", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(2.3F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("arm0_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("arm1", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.63F, 13.63F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("arm1_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("arm2", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 14.3F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("arm2_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("arm3", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.63F, 13.63F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("arm3_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("arm4", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-2.3F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("arm4_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("arm5", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.12F)),
			PartPose.offsetAndRotation(-1.63F, 10.37F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("arm5_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("arm6", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 9.7F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("arm6_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("arm7", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.63F, 10.37F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("arm7_tip", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("tentacle_r", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-0.5F, -0.5F, -15.0F, 1.0F, 1.0F, 15.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(-1.3F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("club_r", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-1.5F, -1.5F, -6.0F, 3.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -15.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("tentacle_l", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-0.5F, -0.5F, -15.0F, 1.0F, 1.0F, 15.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.3F, 12.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("club_l", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-1.5F, -1.5F, -6.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, -15.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
