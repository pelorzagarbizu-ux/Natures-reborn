package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MantaRayaLayer {
	private MantaRayaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -2.0F, -6.0F, 10.0F, 4.0F, 13.0F)
				.texOffs(82, 0).addBox(-7.0F, -1.5F, -3.0F, 14.0F, 3.0F, 8.0F)
				.texOffs(0, 26).addBox(-0.5F, -3.5F, 3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(64, 17).addBox(-5.0F, -1.5F, -3.0F, 10.0F, 3.0F, 3.0F)
				.texOffs(8, 26).addBox(-5.5F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(12, 26).addBox(4.5F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-1.5F, -0.5F, -4.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 0.0F, -3.0F, 0.0F, 0.2618F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-0.5F, -0.5F, -4.0F, 2.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 0.0F, -3.0F, 0.0F, -0.2618F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-6.0F, -1.0F, -6.0F, 6.0F, 2.0F, 12.0F),
			PartPose.offsetAndRotation(-7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-6.0F, -0.5F, -3.0F, 6.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(-6.0F, 0.0F, -1.0F, 0.0F, 0.3491F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_wing_tip2", CubeListBuilder.create()
				.texOffs(90, 17).addBox(-5.0F, -0.5F, -1.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, 0.384F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(46, 0).addBox(0.0F, -1.0F, -6.0F, 6.0F, 2.0F, 12.0F),
			PartPose.offsetAndRotation(7.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(0, 17).addBox(0.0F, -0.5F, -3.0F, 6.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(6.0F, 0.0F, -1.0F, 0.0F, -0.3491F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("left_wing_tip2", CubeListBuilder.create()
				.texOffs(90, 17).addBox(0.0F, -0.5F, -1.5F, 5.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, -0.384F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(28, 17).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(48, 17).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
