package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoPolarLayer {
	private OsoPolarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(45, 0).addBox(-5.5F, -5.0F, -10.5F, 11.0F, 10.5F, 10.0F)
				.texOffs(0, 0).addBox(-6.0F, -5.5F, -0.5F, 12.0F, 11.5F, 10.5F)
				.texOffs(87, 0).addBox(-4.0F, -6.25F, -5.0F, 8.0F, 1.5F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(97, 47).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 36).addBox(-3.5F, -3.25F, -1.5F, 7.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(46, 22).addBox(-3.5F, -3.5F, -7.0F, 7.0F, 6.5F, 6.0F)
				.texOffs(66, 47).addBox(-1.75F, -0.5F, -11.0F, 3.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(82, 47).addBox(-1.25F, -0.5F, -4.25F, 2.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(104, 47).addBox(-1.0F, -1.25F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.8F, -3.2F, -3.2F, 0.0F, 0.0F, -0.2793F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(110, 47).addBox(-1.0F, -1.25F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.8F, -3.2F, -3.2F, 0.0F, 0.0F, 0.2793F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(72, 22).addBox(-2.625F, -3.0F, -2.75F, 5.0F, 6.0F, 5.5F),
			PartPose.offsetAndRotation(-3.3F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-2.25F, -1.0F, -2.25F, 4.5F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(92, 36).addBox(-2.625F, 0.0F, -3.5F, 5.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(93, 22).addBox(-2.625F, -3.0F, -2.75F, 5.0F, 6.0F, 5.5F),
			PartPose.offsetAndRotation(3.3F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 36).addBox(-2.25F, -1.0F, -2.25F, 4.5F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 47).addBox(-2.625F, 0.0F, -3.5F, 5.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-2.75F, -3.5F, -3.0F, 5.5F, 7.5F, 6.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(56, 36).addBox(-2.25F, -1.0F, -2.25F, 4.5F, 5.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(22, 47).addBox(-2.625F, 0.0F, -3.5F, 5.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(23, 22).addBox(-2.75F, -3.5F, -3.0F, 5.5F, 7.5F, 6.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(74, 36).addBox(-2.25F, -1.0F, -2.25F, 4.5F, 5.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(44, 47).addBox(-2.625F, 0.0F, -3.5F, 5.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
