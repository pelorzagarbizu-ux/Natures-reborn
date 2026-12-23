package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BufaloLayer {
	private BufaloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-6.5F, -6.5F, -9.5F, 13.0F, 13.5F, 9.5F)
				.texOffs(0, 0).addBox(-6.125F, -5.75F, 0.0F, 12.0F, 12.5F, 12.0F)
				.texOffs(86, 25).addBox(-4.0F, -8.0F, -8.0F, 8.0F, 2.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(25, 40).addBox(-0.625F, 0.0F, -0.5F, 1.0F, 8.5F, 1.0F)
				.texOffs(0, 59).addBox(-1.0F, 8.0F, -0.75F, 2.0F, 3.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 12.0F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(93, 0).addBox(-4.0F, -4.25F, -6.0F, 8.0F, 8.0F, 7.5F)
				.texOffs(0, 40).addBox(-3.25F, -0.75F, -11.5F, 6.5F, 5.0F, 6.0F)
				.texOffs(0, 51).addBox(-4.25F, -5.75F, -6.5F, 8.5F, 2.5F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -10.5F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(29, 40).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 7.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(28, 51).addBox(-1.25F, -5.0F, -1.25F, 2.5F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(-3.6F, -4.6F, -2.5F, 0.0F, 0.0F, -1.9548F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_mid", CubeListBuilder.create()
				.texOffs(48, 51).addBox(-0.875F, -4.0F, -0.9F, 2.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.6F, 0.0F, 0.0F, 0.0F, 1.3614F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(24, 59).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.7F, 0.0F, 0.0F, 0.0F, 0.9076F));
		PartDefinition p8 = p3.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(38, 51).addBox(-1.25F, -5.0F, -1.25F, 2.5F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(3.6F, -4.6F, -2.5F, 0.0F, 0.0F, 1.9548F));
		PartDefinition p9 = p8.addOrReplaceChild("left_horn_mid", CubeListBuilder.create()
				.texOffs(56, 51).addBox(-0.875F, -4.0F, -0.9F, 2.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -4.6F, 0.0F, 0.0F, 0.0F, -1.3614F));
		PartDefinition p10 = p9.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(28, 59).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.7F, 0.0F, 0.0F, 0.0F, -0.9076F));
		PartDefinition p11 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(8, 59).addBox(-1.375F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.8F, -1.0F, 0.0F, 0.0F, 0.0F, -1.885F));
		PartDefinition p12 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(16, 59).addBox(-1.375F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.8F, -1.0F, 0.0F, 0.0F, 0.0F, 1.885F));
		PartDefinition p13 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-2.5F, -4.0F, -2.75F, 5.0F, 8.5F, 5.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-4.0F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 40).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(64, 51).addBox(-2.0F, 0.0F, -2.25F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(65, 25).addBox(-2.5F, -4.0F, -2.75F, 5.0F, 8.5F, 5.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(4.0F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(68, 40).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(80, 51).addBox(-2.0F, 0.0F, -2.25F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.5F, -4.0F, -3.0F, 5.0F, 8.5F, 6.0F),
			PartPose.offsetAndRotation(-3.8F, 14.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 40).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(96, 51).addBox(-2.0F, 0.0F, -2.25F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-2.5F, -4.0F, -3.0F, 5.0F, 8.5F, 6.0F),
			PartPose.offsetAndRotation(3.8F, 14.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(96, 40).addBox(-1.75F, -1.0F, -1.75F, 3.5F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = p23.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(112, 51).addBox(-2.0F, 0.0F, -2.25F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
