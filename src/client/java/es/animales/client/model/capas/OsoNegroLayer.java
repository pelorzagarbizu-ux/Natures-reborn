package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoNegroLayer {
	private OsoNegroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.0F, -5.5F, 9.0F, 8.0F, 11.0F)
				.texOffs(0, 27).addBox(-3.5F, -5.0F, -5.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(64, 0).addBox(-4.0F, -4.0F, -6.5F, 8.0F, 7.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(86, 0).addBox(-4.0F, -3.5F, 4.0F, 8.0F, 7.0F, 2.0F)
				.texOffs(0, 19).addBox(-3.5F, 2.5F, -3.0F, 7.0F, 1.0F, 7.0F)
				.texOffs(28, 19).addBox(-3.5F, -5.0F, -5.0F, 7.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 14.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(60, 27).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 7.0F, 4.0F)
				.texOffs(106, 19).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(66, 27).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(44, 27).addBox(-3.0F, -4.5F, -3.2F, 6.0F, 1.0F, 2.0F)
				.texOffs(22, 27).addBox(-4.5F, 0.0F, -2.5F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(22, 27).addBox(3.5F, 0.0F, -2.5F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(28, 27).addBox(-4.5F, -5.5F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(36, 27).addBox(2.5F, -5.5F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 19).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(54, 19).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(74, 27).addBox(-1.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(-0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.9F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 19).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(54, 19).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(74, 27).addBox(-1.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(-0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.9F, 18.0F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 19).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(54, 19).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(74, 27).addBox(-1.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(-0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.9F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(74, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(90, 19).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(54, 19).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 6.0F)
				.texOffs(74, 27).addBox(-1.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(-0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(74, 27).addBox(0.5F, 5.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.9F, 18.0F, 3.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
