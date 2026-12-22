package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AlceLayer {
	private AlceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -6.0F, -12.0F, 10.0F, 12.5F, 12.0F)
				.texOffs(44, 0).addBox(-4.75F, -5.0F, 0.0F, 9.5F, 10.5F, 12.5F)
				.texOffs(66, 41).addBox(-3.5F, -9.0F, -11.0F, 7.0F, 3.5F, 9.0F)
				.texOffs(58, 65).addBox(-2.25F, -10.0F, -9.0F, 4.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(59, 74).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 12.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-3.0F, -8.0F, -3.5F, 6.0F, 10.0F, 7.5F)
				.texOffs(40, 25).addBox(-3.5F, -4.0F, -4.5F, 7.0F, 6.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -10.0F, 1.2915F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(72, 25).addBox(-3.25F, -4.0F, -5.0F, 6.5F, 7.0F, 6.5F)
				.texOffs(98, 41).addBox(-2.5F, -1.75F, -10.0F, 5.0F, 5.0F, 5.5F)
				.texOffs(56, 55).addBox(-2.875F, -1.25F, -12.5F, 6.0F, 6.0F, 3.5F)
				.texOffs(50, 65).addBox(-0.625F, 2.5F, -4.5F, 1.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, -0.9076F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(15, 74).addBox(-1.125F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -3.2F, 0.0F, 0.0F, 0.1745F, -1.0123F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(21, 74).addBox(-1.125F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -3.2F, 0.0F, 0.0F, -0.1745F, 1.0123F));
		PartDefinition p7 = p4.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(97, 74).addBox(-4.5F, -0.75F, -0.25F, 5.0F, 1.5F, 1.5F)
				.texOffs(0, 65).addBox(-8.0F, -1.5F, -3.0F, 5.0F, 1.0F, 7.5F)
				.texOffs(0, 55).addBox(-13.0F, -2.75F, -3.5F, 5.0F, 1.0F, 9.0F)
				.texOffs(75, 55).addBox(-14.0F, -4.5F, -2.5F, 1.5F, 2.5F, 7.5F)
				.texOffs(65, 74).addBox(-14.0F, -7.0F, -2.25F, 1.0F, 3.0F, 1.0F)
				.texOffs(69, 74).addBox(-14.0F, -7.5F, 0.25F, 1.0F, 3.0F, 1.0F)
				.texOffs(73, 74).addBox(-14.0F, -7.0F, 2.75F, 1.0F, 3.0F, 1.0F)
				.texOffs(27, 74).addBox(-5.25F, -2.0F, -5.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(35, 74).addBox(-8.25F, -3.0F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(77, 74).addBox(-10.0F, -5.0F, -3.75F, 1.0F, 2.5F, 1.0F)
				.texOffs(123, 74).addBox(-10.0F, -4.75F, 4.75F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.0F, -2.5F, -0.4538F, 0.0F, -0.2094F));
		PartDefinition p8 = p4.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(110, 74).addBox(-0.5F, -0.75F, -0.25F, 5.0F, 1.5F, 1.5F)
				.texOffs(25, 65).addBox(3.0F, -1.5F, -3.0F, 5.0F, 1.0F, 7.5F)
				.texOffs(28, 55).addBox(8.0F, -2.75F, -3.5F, 5.0F, 1.0F, 9.0F)
				.texOffs(93, 55).addBox(12.5F, -4.5F, -2.5F, 1.5F, 2.5F, 7.5F)
				.texOffs(81, 74).addBox(13.0F, -7.0F, -2.25F, 1.0F, 3.0F, 1.0F)
				.texOffs(85, 74).addBox(13.0F, -7.5F, 0.25F, 1.0F, 3.0F, 1.0F)
				.texOffs(89, 74).addBox(13.0F, -7.0F, 2.75F, 1.0F, 3.0F, 1.0F)
				.texOffs(43, 74).addBox(4.0F, -2.0F, -5.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(51, 74).addBox(7.0F, -3.0F, -6.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(93, 74).addBox(9.0F, -5.0F, -3.75F, 1.0F, 2.5F, 1.0F)
				.texOffs(0, 80).addBox(9.0F, -4.75F, 4.75F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.0F, -2.5F, -0.4538F, 0.0F, 0.2094F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(98, 25).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(-3.2F, 7.0F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(18, 41).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 10.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(77, 65).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 9.0F, 5.0F),
			PartPose.offsetAndRotation(3.2F, 7.0F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(30, 41).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 10.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(92, 65).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.0F, -4.0F, -2.75F, 4.0F, 10.0F, 6.0F),
			PartPose.offsetAndRotation(-3.0F, 7.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(42, 41).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 10.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(107, 65).addBox(-1.75F, 0.0F, -2.25F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-2.0F, -4.0F, -2.75F, 4.0F, 10.0F, 6.0F),
			PartPose.offsetAndRotation(3.0F, 7.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 41).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 10.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 74).addBox(-1.75F, 0.0F, -2.25F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
