package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BabirusaLayer {
	private BabirusaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.875F, -4.25F, -8.0F, 8.0F, 9.0F, 8.0F)
				.texOffs(32, 0).addBox(-4.125F, -4.5F, 0.0F, 8.0F, 9.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-0.5F, -0.9F, -4.5F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -4.3F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(106, 17).addBox(-0.4F, 0.0F, -0.35F, 1.0F, 5.0F, 1.0F)
				.texOffs(62, 28).addBox(-0.55F, 4.4F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 6.75F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(62, 0).addBox(-3.0F, -3.4F, -4.75F, 6.0F, 6.5F, 6.0F)
				.texOffs(15, 17).addBox(-1.8F, -1.1F, -9.25F, 3.5F, 4.0F, 5.0F)
				.texOffs(110, 17).addBox(-1.95F, -1.25F, -9.9F, 4.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 11.75F, -6.6F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(50, 28).addBox(-0.875F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -3.0F, -0.6F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 28).addBox(-0.875F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -3.0F, -0.6F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(90, 17).addBox(-1.375F, -0.1F, -4.6F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_low_tusk", CubeListBuilder.create()
				.texOffs(44, 28).addBox(-0.35F, -2.9F, -0.35F, 0.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.9F, 0.3F, -4.6F, -0.2793F, 0.0F, -0.2443F));
		PartDefinition p9 = p8.addOrReplaceChild("right_low_tusk_tip", CubeListBuilder.create()
				.texOffs(66, 28).addBox(-0.275F, -1.6F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p10 = p7.addOrReplaceChild("left_low_tusk", CubeListBuilder.create()
				.texOffs(47, 28).addBox(-0.35F, -2.9F, -0.35F, 0.5F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.9F, 0.3F, -4.6F, -0.2793F, 0.0F, 0.2443F));
		PartDefinition p11 = p10.addOrReplaceChild("left_low_tusk_tip", CubeListBuilder.create()
				.texOffs(68, 28).addBox(-0.275F, -1.6F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p12 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(36, 28).addBox(-0.375F, -2.6F, -0.4F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-1.35F, -1.1F, -6.6F, -0.2443F, 0.0F, -0.1396F));
		PartDefinition p13 = p12.addOrReplaceChild("right_tusk_mid", CubeListBuilder.create()
				.texOffs(70, 28).addBox(-0.325F, -2.3F, -0.35F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.0F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("right_tusk_tip", CubeListBuilder.create()
				.texOffs(72, 28).addBox(-0.275F, -1.6F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.1F, 0.0F, -0.9076F, 0.0F, 0.0F));
		PartDefinition p15 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(40, 28).addBox(-0.375F, -2.6F, -0.4F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(1.35F, -1.1F, -6.6F, -0.2443F, 0.0F, 0.1396F));
		PartDefinition p16 = p15.addOrReplaceChild("left_tusk_mid", CubeListBuilder.create()
				.texOffs(74, 28).addBox(-0.325F, -2.3F, -0.35F, 0.5F, 2.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.4F, 0.0F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("left_tusk_tip", CubeListBuilder.create()
				.texOffs(76, 28).addBox(-0.275F, -1.6F, -0.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -2.1F, 0.0F, -0.9076F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(32, 17).addBox(-1.375F, -2.75F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(-2.3F, 16.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(58, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 28).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(45, 17).addBox(-1.375F, -2.75F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(2.3F, 16.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(66, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(9, 28).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p24 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(108, 0).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(-2.3F, 16.5F, 5.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p25 = p24.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(74, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.6F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(18, 28).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.5F),
			PartPose.offsetAndRotation(2.3F, 16.5F, 5.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = p27.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 17).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.6F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(27, 28).addBox(-1.125F, 0.0F, -1.5F, 2.0F, 1.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
