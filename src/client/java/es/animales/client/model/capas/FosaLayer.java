package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FosaLayer {
	private FosaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.5F, -2.75F, -7.5F, 5.0F, 5.5F, 6.0F)
				.texOffs(22, 0).addBox(-2.2F, -2.4F, -1.75F, 4.5F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(41, 0).addBox(-2.5F, -2.9F, 3.0F, 5.0F, 5.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 14.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 12).addBox(-0.875F, -0.9F, -0.25F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -1.6F, 7.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-0.8F, -0.8F, -0.25F, 1.5F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(15, 21).addBox(-0.75F, -0.75F, -0.25F, 1.5F, 1.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-2.2F, -2.6F, -4.0F, 4.5F, 4.5F, 4.5F)
				.texOffs(35, 29).addBox(-1.3F, -0.5F, -6.0F, 2.5F, 2.0F, 2.5F)
				.texOffs(24, 29).addBox(-1.8F, -1.6F, 0.25F, 3.5F, 4.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.25F, -7.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(45, 29).addBox(-1.05F, 0.15F, -2.6F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 36).addBox(-0.875F, -1.6F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.75F, -2.2F, -1.2F, 0.0F, 0.0F, -0.4538F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(46, 36).addBox(-0.875F, -1.6F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.75F, -2.2F, -1.2F, 0.0F, 0.0F, 0.4538F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 21).addBox(-1.05F, -2.1F, -1.25F, 2.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, 16.0F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 21).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-1.125F, -0.25F, -1.7F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 21).addBox(-1.05F, -2.1F, -1.25F, 2.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, 16.0F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(10, 36).addBox(-1.125F, -0.25F, -1.7F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(18, 12).addBox(-1.125F, -2.1F, -1.75F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(-1.6F, 15.75F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 29).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1.125F, 0.0F, -1.85F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(30, 12).addBox(-1.125F, -2.1F, -1.75F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(1.6F, 15.75F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 29).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(30, 36).addBox(-1.125F, 0.0F, -1.85F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
