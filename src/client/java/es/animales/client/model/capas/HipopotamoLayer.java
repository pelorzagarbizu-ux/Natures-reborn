package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HipopotamoLayer {
	private HipopotamoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -5.0F, -8.0F, 12.0F, 10.0F, 16.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 26).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(56, 0).addBox(-4.5F, -4.5F, -6.0F, 9.0F, 7.0F, 6.0F)
				.texOffs(86, 0).addBox(-5.0F, -2.5F, -12.0F, 10.0F, 4.0F, 6.0F)
				.texOffs(50, 26).addBox(-3.5F, -5.5F, -4.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(58, 26).addBox(1.5F, -5.5F, -4.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(16, 26).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 2.0F, 6.0F)
				.texOffs(66, 26).addBox(-4.0F, -2.0F, -5.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(70, 26).addBox(3.0F, -2.0F, -5.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(74, 26).addBox(-1.0F, -1.5F, 0.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(74, 26).addBox(0.0F, -1.5F, 0.0F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.5F, -2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 18.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 18.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-3.5F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(3.5F, 18.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
