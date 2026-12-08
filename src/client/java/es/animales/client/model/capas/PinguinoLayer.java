package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PinguinoLayer {
	private PinguinoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -13.0F, -3.0F, 7.0F, 13.0F, 6.0F)
				.texOffs(42, 19).addBox(-3.0F, -1.0F, -2.5F, 6.0F, 1.0F, 5.0F)
				.texOffs(26, 0).addBox(-3.0F, -11.0F, -3.6F, 6.0F, 10.0F, 1.0F)
				.texOffs(20, 19).addBox(-3.0F, -14.0F, -2.6F, 6.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -13.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(14, 29).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(40, 29).addBox(-0.5F, 0.3F, -2.6F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, -2.5F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-1.0F, 0.0F, -1.5F, 1.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(-3.5F, -11.0F, 0.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p5 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(40, 0).addBox(0.0F, 0.0F, -1.5F, 1.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, -11.0F, 0.0F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(22, 29).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(32, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 29).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-1.5F, 22.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(32, 29).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 29).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(1.5F, 22.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
