package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboIbericoLayer {
	private LoboIbericoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 8.0F, 7.0F)
				.texOffs(66, 0).addBox(-3.0F, -3.3F, -1.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(24, 16).addBox(-3.5F, -3.5F, 5.0F, 7.0F, 7.0F, 4.0F)
				.texOffs(0, 0).addBox(-2.0F, -4.3F, -7.0F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.03F))
				.texOffs(90, 0).addBox(-4.2F, -4.8F, -9.5F, 8.0F, 9.0F, 4.0F)
				.texOffs(94, 27).addBox(-3.0F, 2.5F, -9.2F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(78, 16).addBox(-4.0F, -1.0F, 4.5F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(78, 16).addBox(3.0F, -1.0F, 4.5F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.97F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(104, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(46, 16).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(74, 27).addBox(-1.5F, 9.0F, -1.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-3.5F, -4.0F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(30, 27).addBox(-4.5F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(30, 27).addBox(3.5F, -1.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(12, 27).addBox(-2.0F, -0.5F, -10.0F, 4.0F, 2.0F, 5.0F)
				.texOffs(8, 35).addBox(-1.5F, -0.8F, -10.3F, 3.0F, 1.0F, 1.0F)
				.texOffs(62, 16).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 5.0F, 4.0F)
				.texOffs(90, 0).addBox(-4.5F, -3.0F, -2.0F, 9.0F, 6.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(86, 27).addBox(-4.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(86, 27).addBox(2.9F, -1.0F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 9.97F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(58, 27).addBox(-1.5F, 0.0F, -4.8F, 3.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.7F, -4.0F, -1.5F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-1.5F, -4.0F, -0.5F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.7F, -4.0F, -1.5F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(88, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(116, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(112, 27).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(38, 27).addBox(-2.5F, 7.0F, -3.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.6F, 15.97F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(88, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(116, 16).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(112, 27).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(38, 27).addBox(-2.5F, 7.0F, -3.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.6F, 15.97F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(88, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(112, 27).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(38, 27).addBox(-2.5F, 7.0F, -3.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.6F, 15.97F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(88, 16).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(0, 27).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(112, 27).addBox(-2.0F, 7.0F, -2.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(38, 27).addBox(-2.5F, 7.0F, -3.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.6F, 15.97F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
