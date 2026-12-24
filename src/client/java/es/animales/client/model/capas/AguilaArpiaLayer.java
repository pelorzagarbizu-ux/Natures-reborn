package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AguilaArpiaLayer {
	private AguilaArpiaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-3.25F, -3.5F, -5.0F, 6.5F, 7.0F, 4.0F)
				.texOffs(86, 0).addBox(-3.625F, -3.75F, -1.25F, 7.0F, 7.5F, 5.5F)
				.texOffs(58, 18).addBox(-2.75F, -2.75F, 3.75F, 5.5F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 14.75F, 0.0F, -0.5585F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 29).addBox(-2.125F, -0.6F, -0.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(101, 18).addBox(-2.5F, -0.5F, 3.0F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 5.5F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.1F, 0.0F, 0.0F, 1.0F, 7.0F, 11.0F),
			PartPose.offsetAndRotation(-3.6F, -3.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.45F, 0.0F, 0.3F, 0.5F, 7.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 6.9F, 0.0F, 0.0F, 0.0F, -3.1067F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 7.0F, 11.0F),
			PartPose.offsetAndRotation(3.6F, -3.6F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(67, 0).addBox(0.0F, 0.0F, 0.3F, 0.5F, 7.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 6.9F, 0.0F, 0.0F, 0.0F, 3.1067F));
		PartDefinition p7 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(21, 18).addBox(-2.3F, -3.0F, -2.1F, 4.5F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 11.75F, -3.3F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(39, 18).addBox(-2.2F, -3.4F, -2.5F, 4.5F, 4.0F, 5.0F)
				.texOffs(80, 29).addBox(-2.3F, -3.5F, -2.9F, 1.5F, 1.0F, 3.0F)
				.texOffs(89, 29).addBox(0.7F, -3.5F, -2.9F, 1.5F, 1.0F, 3.0F)
				.texOffs(98, 29).addBox(-0.95F, -1.4F, -4.4F, 2.0F, 2.0F, 2.0F)
				.texOffs(19, 35).addBox(-0.625F, -1.1F, -5.25F, 1.0F, 1.5F, 1.0F)
				.texOffs(23, 35).addBox(-0.45F, 0.25F, -5.2F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 29).addBox(-2.3F, -2.5F, 1.75F, 4.5F, 4.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -2.6F, -0.4F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_crest", CubeListBuilder.create()
				.texOffs(113, 29).addBox(-0.95F, -2.6F, -0.5F, 2.0F, 3.0F, 1.0F)
				.texOffs(7, 35).addBox(-1.875F, -1.9F, -0.2F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, -3.25F, 1.0F, -0.6632F, -0.1745F, -0.4189F));
		PartDefinition p10 = p8.addOrReplaceChild("left_crest", CubeListBuilder.create()
				.texOffs(119, 29).addBox(-0.95F, -2.6F, -0.5F, 2.0F, 3.0F, 1.0F)
				.texOffs(13, 35).addBox(0.125F, -1.9F, -0.2F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, -3.25F, 1.0F, -0.6632F, 0.1745F, 0.4189F));
		PartDefinition p11 = p8.addOrReplaceChild("crest", CubeListBuilder.create()
				.texOffs(106, 29).addBox(-1.2F, -2.5F, -0.5F, 2.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.4F, 1.2F, -0.6981F, 0.0F, 0.0F));
		PartDefinition p12 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-0.7F, -0.05F, -2.0F, 1.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, -2.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(75, 18).addBox(-1.55F, -0.5F, -1.8F, 3.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(-2.1F, 17.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(64, 29).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-1.875F, 0.0F, -3.4F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(88, 18).addBox(-1.55F, -0.5F, -1.8F, 3.0F, 4.0F, 3.5F),
			PartPose.offsetAndRotation(2.1F, 17.25F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 29).addBox(-0.875F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.75F, 0.125F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 29).addBox(-1.875F, 0.0F, -3.4F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
