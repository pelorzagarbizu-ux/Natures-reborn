package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PerezosoLayer {
	private PerezosoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 9.0F)
				.texOffs(30, 0).addBox(-3.5F, -2.0F, -4.0F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.2F))
				.texOffs(0, 15).addBox(-3.0F, 2.5F, -4.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(0, 25).addBox(-2.5F, -3.8F, -4.0F, 5.0F, 1.0F, 7.0F)
				.texOffs(14, 40).addBox(-2.5F, 0.5F, -5.2F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(56, 25).addBox(-3.8F, -2.0F, -5.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(56, 25).addBox(2.8F, -2.0F, -5.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(0, 33).addBox(-3.8F, -2.0F, 1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(0, 33).addBox(2.8F, -2.0F, 1.5F, 1.0F, 4.0F, 3.0F)
				.texOffs(24, 25).addBox(-2.0F, -3.6F, -3.5F, 4.0F, 1.0F, 6.0F)
				.texOffs(26, 40).addBox(-2.5F, -2.0F, -5.6F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(8, 33).addBox(-2.0F, 2.6F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 16.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(28, 15).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(26, 33).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(56, 40).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 2.0F, 1.0F)
				.texOffs(4, 44).addBox(-1.0F, 0.2F, -5.6F, 2.0F, 1.0F, 1.0F)
				.texOffs(0, 40).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(38, 40).addBox(-2.9F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(38, 40).addBox(1.9F, -0.5F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(44, 33).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(44, 40).addBox(-2.0F, 6.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(0, 44).addBox(-2.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(1.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 15.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(44, 33).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(44, 40).addBox(-2.0F, 6.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(0, 44).addBox(-2.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(1.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 15.0F, -2.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(44, 33).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(44, 40).addBox(-2.0F, 6.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(0, 44).addBox(-2.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(1.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, 15.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(44, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(44, 33).addBox(-1.0F, 3.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(44, 40).addBox(-2.0F, 6.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.09F))
				.texOffs(0, 44).addBox(-2.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(-0.5F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 44).addBox(1.0F, 7.0F, -1.4F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, 15.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
