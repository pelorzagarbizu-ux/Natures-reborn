package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RenoLayer {
	private RenoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.75F, -9.0F, 8.0F, 9.5F, 9.0F)
				.texOffs(34, 0).addBox(-3.875F, -4.25F, 0.0F, 8.0F, 9.0F, 8.5F)
				.texOffs(36, 31).addBox(-2.5F, -5.5F, -8.0F, 5.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(84, 40).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(67, 0).addBox(-2.5F, -9.5F, -2.25F, 5.0F, 11.0F, 5.0F)
				.texOffs(87, 0).addBox(-3.0F, -5.5F, -4.0F, 6.0F, 8.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, -7.5F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -3.5F, -4.25F, 6.0F, 6.0F, 6.0F)
				.texOffs(84, 19).addBox(-2.25F, -1.25F, -8.75F, 4.5F, 4.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(90, 40).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -2.4F, 0.3F, 0.0F, 0.1745F, -1.0123F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(96, 40).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -2.4F, 0.3F, 0.0F, -0.1745F, 1.0123F));
		PartDefinition p7 = p4.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(20, 31).addBox(-0.625F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F)
				.texOffs(86, 31).addBox(-0.625F, -8.0F, -0.5F, 1.0F, 1.0F, 5.5F)
				.texOffs(28, 31).addBox(-0.625F, -14.0F, 4.0F, 1.0F, 7.0F, 1.0F)
				.texOffs(58, 31).addBox(-0.625F, -15.0F, -0.5F, 1.0F, 1.0F, 6.0F)
				.texOffs(102, 40).addBox(-0.5F, -17.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(106, 40).addBox(-0.5F, -17.0F, 2.0F, 1.0F, 2.5F, 1.0F)
				.texOffs(52, 40).addBox(-0.5F, -11.5F, 1.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(6, 46).addBox(-0.5F, -13.5F, 1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(118, 40).addBox(-0.5F, -10.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(60, 40).addBox(-0.5F, -4.5F, -3.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(42, 40).addBox(-0.5F, -7.0F, -4.25F, 1.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(-1.6F, -3.0F, -1.2F, -0.1745F, 0.0F, -0.384F));
		PartDefinition p8 = p4.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(24, 31).addBox(-0.625F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F)
				.texOffs(99, 31).addBox(-0.625F, -8.0F, -0.5F, 1.0F, 1.0F, 5.5F)
				.texOffs(32, 31).addBox(-0.625F, -14.0F, 4.0F, 1.0F, 7.0F, 1.0F)
				.texOffs(72, 31).addBox(-0.625F, -15.0F, -0.5F, 1.0F, 1.0F, 6.0F)
				.texOffs(110, 40).addBox(-0.5F, -17.5F, -0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(114, 40).addBox(-0.5F, -17.0F, 2.0F, 1.0F, 2.5F, 1.0F)
				.texOffs(68, 40).addBox(-0.5F, -11.5F, 1.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(10, 46).addBox(-0.5F, -13.5F, 1.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 46).addBox(-0.5F, -10.0F, 5.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(76, 40).addBox(-0.5F, -4.5F, -3.5F, 1.0F, 1.0F, 3.0F)
				.texOffs(47, 40).addBox(-0.5F, -7.0F, -4.25F, 1.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(1.6F, -3.0F, -1.2F, -0.1745F, 0.0F, 0.384F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(56, 19).addBox(-1.625F, -3.0F, -1.75F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(103, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(112, 31).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(70, 19).addBox(-1.625F, -3.0F, -1.75F, 3.0F, 6.5F, 4.0F),
			PartPose.offsetAndRotation(2.5F, 14.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(113, 19).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(24, 19).addBox(-1.625F, -3.5F, -2.25F, 3.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(-2.4F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 40).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(40, 19).addBox(-1.625F, -3.5F, -2.25F, 3.0F, 7.0F, 5.0F),
			PartPose.offsetAndRotation(2.4F, 14.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 31).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 6.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 40).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
