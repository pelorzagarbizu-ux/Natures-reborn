package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ElefanteMarinoLayer {
	private ElefanteMarinoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-5.75F, -5.5F, -8.5F, 11.5F, 12.5F, 7.0F)
				.texOffs(0, 0).addBox(-6.625F, -6.0F, -2.0F, 13.0F, 14.0F, 8.0F)
				.texOffs(79, 0).addBox(-5.625F, -3.75F, 5.25F, 11.0F, 12.0F, 5.0F)
				.texOffs(51, 22).addBox(-4.0F, -0.5F, 9.75F, 8.0F, 8.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(71, 44).addBox(-1.0F, -0.6F, -0.5F, 2.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 13.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-4.25F, -3.75F, -2.75F, 8.5F, 8.0F, 4.5F)
				.texOffs(26, 22).addBox(-3.5F, -4.25F, -5.25F, 7.0F, 7.0F, 5.5F)
				.texOffs(36, 44).addBox(-2.625F, -0.25F, -7.0F, 5.0F, 3.0F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 11.5F, -7.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(80, 35).addBox(-2.125F, -1.0F, -3.1F, 4.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -2.4F, -5.25F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk_tip", CubeListBuilder.create()
				.texOffs(12, 35).addBox(-1.8F, -0.5F, -2.0F, 3.5F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.6F, -2.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p6 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(25, 35).addBox(-2.25F, -0.2F, -4.75F, 4.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.6F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(75, 22).addBox(-1.875F, -2.5F, -2.25F, 3.0F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(-5.0F, 17.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(105, 22).addBox(-2.15F, -1.0F, -2.0F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-4.125F, 0.0F, -2.85F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(90, 22).addBox(-0.875F, -2.5F, -2.25F, 3.0F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(5.0F, 17.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 35).addBox(0.05F, -1.0F, -2.0F, 2.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 44).addBox(-0.125F, 0.0F, -2.85F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(96, 35).addBox(-1.45F, -2.0F, -2.0F, 2.5F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(-2.75F, 20.5F, 11.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(51, 44).addBox(-1.4F, -1.0F, -1.5F, 2.0F, 2.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 1.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(44, 35).addBox(-2.125F, 0.0F, -1.6F, 3.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(109, 35).addBox(-1.05F, -2.0F, -2.0F, 2.5F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(2.75F, 20.5F, 11.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(61, 44).addBox(-0.6F, -1.0F, -1.5F, 2.0F, 2.5F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.0F, 1.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(62, 35).addBox(-0.625F, 0.0F, -1.6F, 3.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
