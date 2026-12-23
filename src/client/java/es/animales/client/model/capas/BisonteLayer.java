package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BisonteLayer {
	private BisonteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.75F, -6.5F, -9.0F, 11.5F, 13.0F, 9.5F)
				.texOffs(42, 0).addBox(-4.75F, -5.0F, 0.0F, 9.5F, 10.5F, 9.0F)
				.texOffs(20, 23).addBox(-4.25F, -9.5F, -8.0F, 8.5F, 3.5F, 8.0F)
				.texOffs(74, 37).addBox(-3.0F, -7.25F, -0.5F, 6.0F, 2.5F, 4.5F)
				.texOffs(91, 23).addBox(-4.0F, 5.5F, -8.0F, 8.0F, 2.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.0698F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 37).addBox(-0.625F, 0.0F, -0.5F, 1.0F, 6.5F, 1.0F)
				.texOffs(77, 46).addBox(-1.0F, 6.0F, -0.75F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 9.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(79, 0).addBox(-4.0F, -4.5F, -6.0F, 8.0F, 8.5F, 6.5F)
				.texOffs(52, 37).addBox(-3.0F, -5.5F, -5.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(95, 37).addBox(-2.5F, 0.25F, -8.75F, 5.0F, 4.0F, 3.0F)
				.texOffs(111, 37).addBox(-2.0F, 4.0F, -5.5F, 4.0F, 3.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(97, 46).addBox(-0.875F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.7F, -2.0F, -1.5F, 0.0F, 0.0F, -1.2566F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(103, 46).addBox(-0.875F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.7F, -2.0F, -1.5F, 0.0F, 0.0F, 1.2566F));
		PartDefinition p6 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(85, 46).addBox(-0.75F, -3.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-4.0F, -3.0F, -3.0F, 0.0F, 0.0F, -1.0821F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_t", CubeListBuilder.create()
				.texOffs(109, 46).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, 0.0F, 0.0F, 1.1519F));
		PartDefinition p8 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(91, 46).addBox(-0.75F, -3.0F, -0.75F, 1.5F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(4.0F, -3.0F, -3.0F, 0.0F, 0.0F, 1.0821F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_t", CubeListBuilder.create()
				.texOffs(113, 46).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, 0.0F, 0.0F, -1.1519F));
		PartDefinition p10 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(62, 46).addBox(-2.0F, 0.0F, -3.25F, 4.0F, 1.0F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 4.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(53, 23).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(-3.3F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 37).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-1.875F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(72, 23).addBox(-2.25F, -3.0F, -2.5F, 4.5F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(3.3F, 14.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(12, 37).addBox(-1.625F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(16, 46).addBox(-1.875F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(108, 0).addBox(-2.0F, -4.0F, -2.75F, 4.0F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(-3.2F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(24, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(32, 46).addBox(-1.75F, 0.0F, -2.25F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-2.0F, -4.0F, -2.75F, 4.0F, 8.0F, 6.0F),
			PartPose.offsetAndRotation(3.2F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(36, 37).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(47, 46).addBox(-1.75F, 0.0F, -2.25F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
