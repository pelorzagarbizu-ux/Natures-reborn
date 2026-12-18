package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class FlamencoLayer {
	private FlamencoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -4.5F, 7.0F, 7.0F, 4.0F)
				.texOffs(22, 0).addBox(-3.0F, -3.5F, -0.5F, 6.0F, 6.0F, 5.0F)
				.texOffs(26, 11).addBox(-2.5F, -2.5F, 4.5F, 5.0F, 4.0F, 4.0F)
				.texOffs(10, 29).addBox(-2.0F, 0.5F, 8.5F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(4, 11).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F)
				.texOffs(14, 22).addBox(-1.0F, 0.5F, 6.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(44, 0).addBox(-1.5F, 1.5F, 0.5F, 1.0F, 3.0F, 8.0F),
			PartPose.offsetAndRotation(-3.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(4, 11).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 6.0F)
				.texOffs(14, 22).addBox(0.0F, 0.5F, 6.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(44, 0).addBox(0.5F, 1.5F, 0.5F, 1.0F, 3.0F, 8.0F),
			PartPose.offsetAndRotation(3.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(18, 11).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(32, 22).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -4.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("neck_upper", CubeListBuilder.create()
				.texOffs(44, 11).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(44, 22).addBox(-1.0F, -0.5F, -3.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -2.5F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("beak_tip", CubeListBuilder.create()
				.texOffs(54, 22).addBox(-1.0F, -0.5F, -2.5F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(24, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(0, 11).addBox(-0.5F, 3.0F, -0.5F, 1.0F, 10.0F, 1.0F)
				.texOffs(0, 29).addBox(-1.5F, 13.0F, -3.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(0, 29).addBox(-0.5F, 13.0F, -4.5F, 1.0F, 1.0F, 5.0F)
				.texOffs(0, 29).addBox(0.5F, 13.0F, -3.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(0, 29).addBox(-0.5F, 13.0F, 0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(24, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(0, 11).addBox(-0.5F, 3.0F, -0.5F, 1.0F, 10.0F, 1.0F)
				.texOffs(0, 29).addBox(-1.5F, 13.0F, -3.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(0, 29).addBox(-0.5F, 13.0F, -4.5F, 1.0F, 1.0F, 5.0F)
				.texOffs(0, 29).addBox(0.5F, 13.0F, -3.5F, 1.0F, 1.0F, 4.0F)
				.texOffs(0, 29).addBox(-0.5F, 13.0F, 0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
