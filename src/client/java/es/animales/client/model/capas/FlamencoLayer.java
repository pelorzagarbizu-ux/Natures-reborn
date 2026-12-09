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
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -4.5F, 7.0F, 7.0F, 10.0F)
				.texOffs(32, 17).addBox(-2.5F, -2.5F, 5.5F, 5.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(-3.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 17).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 9.0F),
			PartPose.offsetAndRotation(3.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(24, 17).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -4.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("neck_upper", CubeListBuilder.create()
				.texOffs(50, 17).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(28, 31).addBox(-1.0F, -0.5F, -3.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(38, 31).addBox(-1.0F, -0.3F, -4.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -2.5F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(20, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F)
				.texOffs(14, 31).addBox(-1.5F, 13.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 17).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F)
				.texOffs(14, 31).addBox(-1.5F, 13.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 10.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
