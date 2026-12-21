package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SuricataLayer {
	private SuricataLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.5F, -7.5F, 3.0F, 3.0F, 5.0F)
				.texOffs(32, 0).addBox(-1.5F, -1.7F, -2.5F, 3.0F, 3.0F, 4.0F)
				.texOffs(16, 0).addBox(-1.0F, 1.0F, -7.0F, 2.0F, 1.0F, 6.0F)
				.texOffs(20, 8).addBox(-2.2F, -1.2F, -7.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(20, 8).addBox(1.2F, -1.2F, -7.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(28, 8).addBox(-2.2F, -1.2F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(28, 8).addBox(1.2F, -1.2F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 20.5F, 2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(36, 8).addBox(-1.0F, -0.3F, -4.7F, 2.0F, 2.0F, 2.0F)
				.texOffs(34, 13).addBox(-0.5F, -0.3F, -5.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(0, 13).addBox(-2.2F, 0.0F, -2.6F, 1.0F, 2.0F, 2.0F)
				.texOffs(0, 13).addBox(1.2F, 0.0F, -2.6F, 1.0F, 2.0F, 2.0F)
				.texOffs(6, 13).addBox(-1.0F, -2.2F, -2.4F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(26, 13).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.6F, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(26, 13).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(1.6F, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(14, 13).addBox(-0.5F, 2.0F, -1.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(38, 13).addBox(-0.5F, 2.0F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 1.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 13).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(14, 13).addBox(-0.5F, 2.0F, -1.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(38, 13).addBox(-0.5F, 2.0F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 1.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 1.5F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(10, 8).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F)
				.texOffs(20, 13).addBox(-0.5F, -0.5F, 4.0F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(52, 8).addBox(-0.5F, 2.0F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(38, 13).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.2F, 21.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(44, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(52, 8).addBox(-0.5F, 2.0F, -2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(38, 13).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.2F, 21.0F, 1.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
