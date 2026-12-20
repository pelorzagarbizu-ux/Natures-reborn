package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class MurcielagoVampiroLayer {
	private MurcielagoVampiroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(18, 0).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 5.0F)
				.texOffs(0, 16).addBox(-2.0F, -1.5F, -2.5F, 4.0F, 2.0F, 2.0F)
				.texOffs(12, 16).addBox(-1.5F, -2.0F, -1.0F, 3.0F, 1.0F, 3.0F)
				.texOffs(34, 16).addBox(-1.0F, 0.5F, -3.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 10.0F, 6.0F)
				.texOffs(14, 0).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 10.0F, 1.0F)
				.texOffs(12, 20).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 16).addBox(-1.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-1.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 10.0F, 6.0F)
				.texOffs(14, 0).addBox(0.5F, 0.0F, 0.0F, 1.0F, 10.0F, 1.0F)
				.texOffs(12, 20).addBox(0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 16).addBox(0.5F, -2.0F, 0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(56, 16).addBox(-1.0F, -0.5F, -3.6F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 20).addBox(-1.0F, 0.5F, -3.4F, 2.0F, 1.0F, 1.0F)
				.texOffs(24, 16).addBox(-1.5F, 1.0F, -2.5F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(6, 20).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(16, 20).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(20, 20).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, -1.5F, -0.5F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 16).addBox(0.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F)
				.texOffs(16, 20).addBox(0.5F, -3.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(20, 20).addBox(0.5F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, -1.5F, -0.5F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p9 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(24, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 16).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(28, 20).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.0F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(24, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(46, 16).addBox(-0.5F, 1.0F, -1.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(28, 20).addBox(-0.5F, 1.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.0F, 22.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
