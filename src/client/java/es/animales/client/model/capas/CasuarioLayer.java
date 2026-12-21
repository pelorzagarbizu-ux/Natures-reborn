package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CasuarioLayer {
	private CasuarioLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -4.5F, -6.5F, 10.0F, 9.0F, 13.0F)
				.texOffs(0, 22).addBox(-4.0F, -6.0F, -5.0F, 8.0F, 2.0F, 10.0F, new CubeDeformation(0.2F))
				.texOffs(46, 0).addBox(-5.5F, 1.0F, -6.5F, 1.0F, 6.0F, 13.0F)
				.texOffs(46, 0).addBox(4.5F, 1.0F, -6.5F, 1.0F, 6.0F, 13.0F)
				.texOffs(90, 22).addBox(-5.0F, 1.0F, 6.2F, 10.0F, 6.0F, 1.0F)
				.texOffs(22, 34).addBox(-4.0F, 1.0F, -7.0F, 8.0F, 6.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(-5.0F, -3.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(74, 0).addBox(0.0F, 0.0F, -1.0F, 1.0F, 6.0F, 7.0F),
			PartPose.offsetAndRotation(5.0F, -3.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(80, 34).addBox(-3.0F, 0.0F, 0.0F, 6.0F, 2.0F, 3.0F)
				.texOffs(102, 34).addBox(-3.0F, 1.5F, 0.5F, 6.0F, 4.0F, 0.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 5.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(90, 0).addBox(-2.0F, -9.0F, -2.0F, 4.0F, 9.0F, 4.0F)
				.texOffs(56, 34).addBox(-2.3F, -5.0F, -1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(56, 34).addBox(1.3F, -5.0F, -1.5F, 1.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, -5.5F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 22).addBox(-2.5F, -4.0F, -2.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(40, 34).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 2.0F, 5.0F)
				.texOffs(64, 34).addBox(-1.0F, -8.0F, -2.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(74, 22).addBox(-1.0F, -0.5F, -6.0F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -2.5F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p8 = p6.addOrReplaceChild("wattles", CubeListBuilder.create()
				.texOffs(76, 34).addBox(-1.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(98, 34).addBox(0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(56, 22).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 4.0F, 5.0F)
				.texOffs(106, 0).addBox(-1.5F, 1.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 34).addBox(-2.5F, 10.5F, -4.0F, 5.0F, 1.0F, 6.0F)
				.texOffs(114, 34).addBox(-2.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(114, 34).addBox(-0.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(114, 34).addBox(1.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(120, 34).addBox(-0.5F, 9.5F, -6.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-3.0F, 13.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(56, 22).addBox(-2.0F, -3.0F, -2.5F, 4.0F, 4.0F, 5.0F)
				.texOffs(106, 0).addBox(-1.5F, 1.0F, -1.5F, 3.0F, 10.0F, 3.0F)
				.texOffs(0, 34).addBox(-2.5F, 10.5F, -4.0F, 5.0F, 1.0F, 6.0F)
				.texOffs(114, 34).addBox(-2.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(114, 34).addBox(-0.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(114, 34).addBox(1.5F, 10.5F, -5.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(120, 34).addBox(-0.5F, 9.5F, -6.2F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(3.0F, 13.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
