package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PangolinLayer {
	private PangolinLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(26, 14).addBox(-3.0F, -3.0F, -7.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -3.0F, 7.0F, 7.0F, 7.0F)
				.texOffs(20, 25).addBox(-3.0F, -3.0F, 4.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(0, 14).addBox(-1.5F, -4.3F, -5.0F, 3.0F, 1.0F, 10.0F)
				.texOffs(28, 0).addBox(-2.5F, 3.0F, -6.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 7.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_2", CubeListBuilder.create()
				.texOffs(38, 25).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(40, 34).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(0, 41).addBox(-1.0F, -0.5F, -6.5F, 2.0F, 2.0F, 3.0F)
				.texOffs(52, 34).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(16, 34).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(22, 41).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(30, 41).addBox(-1.5F, 2.0F, -3.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(30, 41).addBox(0.5F, 2.0F, -3.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.2F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(16, 34).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(22, 41).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(30, 41).addBox(-1.5F, 2.0F, -3.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(30, 41).addBox(0.5F, 2.0F, -3.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.2F, 21.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(28, 34).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(38, 41).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(10, 41).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.8F, 21.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(28, 34).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(38, 41).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(10, 41).addBox(-1.5F, 2.0F, -2.5F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.8F, 21.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
