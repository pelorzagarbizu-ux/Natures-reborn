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
				.texOffs(0, 0).addBox(-6.0F, -2.0F, -7.0F, 12.0F, 4.0F, 14.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-5.0F, -1.5F, -2.0F, 10.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(24, 46).addBox(-1.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-3.5F, 0.0F, -2.0F, 0.0F, 0.2618F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(24, 46).addBox(0.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, 0.0F, -2.0F, 0.0F, -0.2618F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-8.0F, -1.0F, -7.0F, 8.0F, 2.0F, 13.0F),
			PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
				.texOffs(26, 33).addBox(-7.0F, -0.5F, -3.0F, 7.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(-8.0F, 0.0F, -1.0F, 0.0F, 0.4887F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 18).addBox(0.0F, -1.0F, -7.0F, 8.0F, 2.0F, 13.0F),
			PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
				.texOffs(26, 33).addBox(0.0F, -0.5F, -3.0F, 7.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(8.0F, 0.0F, -1.0F, 0.0F, -0.4887F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
