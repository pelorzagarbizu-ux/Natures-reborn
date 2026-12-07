package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JirafaLayer {
	private JirafaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(16, 0).addBox(-4.0F, -4.5F, -7.0F, 8.0F, 9.0F, 14.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F)
				.texOffs(60, 0).addBox(0.0F, -21.0F, 2.0F, 0.0F, 20.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, -5.5F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 26).addBox(-2.0F, -3.0F, -5.0F, 4.0F, 4.0F, 6.0F)
				.texOffs(40, 26).addBox(-1.5F, -1.5F, -8.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(14, 45).addBox(-1.5F, -5.0F, -1.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(18, 45).addBox(0.5F, -5.0F, -1.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -21.5F, 0.0F, -0.4363F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 45).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 45).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.5F, 0.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 45).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.5F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p7 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 9.0F, 1.0F)
				.texOffs(52, 26).addBox(-1.0F, 9.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 7.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, 6.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, 6.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(8, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F),
			PartPose.offsetAndRotation(-2.5F, 8.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(8, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F),
			PartPose.offsetAndRotation(2.5F, 8.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
