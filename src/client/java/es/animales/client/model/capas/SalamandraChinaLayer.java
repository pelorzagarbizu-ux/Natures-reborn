package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SalamandraChinaLayer {
	private SalamandraChinaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -1.5F, -7.0F, 6.0F, 3.0F, 14.0F),
			PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-2.0F, -1.7F, 0.0F, 4.0F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.5F, -1.2F, 0.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(38, 17).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(16, 17).addBox(-3.0F, -1.0F, -5.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(48, 17).addBox(-2.5F, -0.5F, -7.0F, 5.0F, 1.0F, 2.0F)
				.texOffs(8, 25).addBox(-4.0F, -2.0F, -4.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(14, 25).addBox(3.0F, -2.0F, -4.5F, 1.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 20.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 25).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.9F, 21.2F, -5.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 25).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.9F, 21.2F, -5.0F, 0.0F, 0.0F, 0.9599F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 25).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(-2.9F, 21.2F, 5.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 25).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 25).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(2.9F, 21.2F, 5.0F, 0.0F, 0.0F, 0.9599F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
