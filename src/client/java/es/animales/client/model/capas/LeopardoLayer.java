package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeopardoLayer {
	private LeopardoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -6.5F, 6.0F, 6.0F, 4.0F)
				.texOffs(20, 0).addBox(-2.0F, -2.5F, -2.5F, 4.0F, 4.0F, 6.0F)
				.texOffs(36, 10).addBox(-2.5F, -2.5F, 3.5F, 5.0F, 5.0F, 3.0F)
				.texOffs(44, 27).addBox(-2.5F, -3.5F, -5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(44, 27).addBox(0.5F, -3.5F, -5.0F, 2.0F, 1.0F, 3.0F)
				.texOffs(16, 19).addBox(-2.5F, -2.0F, -9.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(32, 19).addBox(-1.5F, 2.5F, -2.5F, 3.0F, 1.0F, 5.0F)
				.texOffs(40, 0).addBox(-3.5F, -2.0F, 2.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.06F))
				.texOffs(40, 0).addBox(2.5F, -2.0F, 2.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 15.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F)
				.texOffs(48, 19).addBox(-1.0F, -0.5F, 7.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(34, 27).addBox(-1.0F, -1.0F, 11.0F, 2.0F, 2.0F, 3.0F)
				.texOffs(0, 33).addBox(-1.0F, -2.0F, 14.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 10).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 4.0F)
				.texOffs(54, 27).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 2.0F)
				.texOffs(30, 33).addBox(-1.0F, 1.7F, -5.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(0, 37).addBox(-0.5F, -0.5F, -6.6F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 33).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(12, 27).addBox(-3.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(12, 27).addBox(2.5F, -0.5F, -3.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(4, 37).addBox(-0.5F, 1.2F, -6.1F, 1.0F, 1.0F, 1.0F)
				.texOffs(50, 33).addBox(-4.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(50, 33).addBox(2.5F, 0.3F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(50, 33).addBox(-4.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(50, 33).addBox(2.5F, 1.2F, -4.5F, 2.0F, 1.0F, 1.0F)
				.texOffs(38, 33).addBox(-3.0F, -4.0F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(44, 33).addBox(1.0F, -4.0F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(8, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 27).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 37).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
				.texOffs(8, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 27).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 37).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.0F, 18.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(8, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 27).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 37).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(56, 33).addBox(-1.0F, 2.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-1.5F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(8, 33).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(20, 27).addBox(-1.5F, 5.0F, -2.5F, 3.0F, 1.0F, 4.0F)
				.texOffs(8, 37).addBox(-1.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(-0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(8, 37).addBox(0.5F, 5.0F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(56, 33).addBox(-1.0F, 2.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(1.5F, 18.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
