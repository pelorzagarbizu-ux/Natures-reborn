package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CerdoHormigueroLayer {
	private CerdoHormigueroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(26, 0).addBox(-3.25F, -3.0F, -7.0F, 6.5F, 7.0F, 5.5F)
				.texOffs(0, 0).addBox(-3.75F, -4.25F, -2.0F, 7.5F, 9.0F, 5.5F)
				.texOffs(50, 0).addBox(-3.5F, -3.5F, 3.0F, 7.0F, 7.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.875F, -1.75F, -0.5F, 4.0F, 3.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.75F, 7.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(82, 15).addBox(-1.375F, -1.25F, -0.25F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0698F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(39, 24).addBox(-0.875F, -0.75F, -0.25F, 2.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.75F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(101, 0).addBox(-2.375F, -2.5F, -4.0F, 5.0F, 5.0F, 5.0F)
				.texOffs(96, 15).addBox(-1.5F, -0.75F, -7.25F, 3.0F, 3.0F, 4.0F)
				.texOffs(63, 24).addBox(-1.625F, -0.6F, -8.25F, 3.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -6.5F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(51, 24).addBox(-1.125F, -5.0F, -0.5F, 2.0F, 5.0F, 1.0F)
				.texOffs(71, 24).addBox(-0.625F, -5.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.2F, 0.2F, 0.0F, 0.1745F, -0.2793F));
		PartDefinition p7 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(57, 24).addBox(-1.125F, -5.0F, -0.5F, 2.0F, 5.0F, 1.0F)
				.texOffs(75, 24).addBox(-0.625F, -5.75F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.2F, 0.2F, 0.0F, -0.1745F, 0.2793F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 15).addBox(-1.375F, -2.75F, -1.6F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(-2.2F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 15).addBox(-1.2F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(110, 15).addBox(-1.375F, 0.0F, -1.9F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 15).addBox(-1.375F, -2.75F, -1.6F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(2.2F, 15.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(52, 15).addBox(-1.2F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 2.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.375F, 0.0F, -1.9F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(73, 0).addBox(-1.625F, -3.0F, -2.0F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(-2.3F, 14.75F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(62, 15).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(13, 24).addBox(-1.375F, 0.0F, -1.85F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(87, 0).addBox(-1.625F, -3.0F, -2.0F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(2.3F, 14.75F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 15).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 5.5F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(26, 24).addBox(-1.375F, 0.0F, -1.85F, 3.0F, 2.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
