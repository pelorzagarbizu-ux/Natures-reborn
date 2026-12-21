package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PinguinoMacaroniLayer {
	private PinguinoMacaroniLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -10.0F, -2.5F, 7.0F, 10.0F, 5.0F)
				.texOffs(32, 0).addBox(-3.0F, -8.5F, -3.3F, 6.0F, 8.0F, 1.0F)
				.texOffs(46, 0).addBox(-3.0F, -9.5F, 2.3F, 6.0F, 8.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-2.5F, -4.0F, -2.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(20, 23).addBox(-1.0F, -4.6F, -2.1F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -10.0F, -0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(44, 15).addBox(-1.0F, -0.8F, -2.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(28, 23).addBox(-1.0F, 1.2F, -2.2F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.8F, -2.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("right_crest", CubeListBuilder.create()
				.texOffs(18, 15).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F)
				.texOffs(54, 15).addBox(-0.5F, -0.5F, 3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(12, 23).addBox(-0.5F, 0.5F, 1.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-1.6F, -3.4F, -1.5F, -0.3491F, 0.4363F, 0.0F));
		PartDefinition p5 = p2.addOrReplaceChild("left_crest", CubeListBuilder.create()
				.texOffs(18, 15).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F)
				.texOffs(54, 15).addBox(-0.5F, -0.5F, 3.5F, 1.0F, 2.0F, 3.0F)
				.texOffs(12, 23).addBox(-0.5F, 0.5F, 1.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.6F, -3.4F, -1.5F, -0.3491F, -0.4363F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.0F, 0.0F, -1.5F, 1.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(-3.5F, -8.5F, 0.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(0.0F, 0.0F, -1.5F, 1.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(3.5F, -8.5F, 0.0F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p8 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 2.5F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(36, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(28, 15).addBox(-2.0F, 1.0F, -2.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(44, 23).addBox(-2.0F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 23).addBox(-0.5F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 23).addBox(1.0F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, 22.0F, -0.8F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(36, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(28, 15).addBox(-2.0F, 1.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(44, 23).addBox(-2.0F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(44, 23).addBox(-0.5F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(44, 23).addBox(1.0F, 1.2F, -3.4F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, 22.0F, -0.8F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
