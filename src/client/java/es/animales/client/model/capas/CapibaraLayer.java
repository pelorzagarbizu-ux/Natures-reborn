package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CapibaraLayer {
	private CapibaraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -5.5F, -8.0F, 10.0F, 10.0F, 15.0F)
				.texOffs(38, 38).addBox(-4.5F, -5.0F, 7.0F, 9.0F, 9.0F, 2.0F)
				.texOffs(0, 25).addBox(-4.5F, -6.3F, -6.0F, 9.0F, 1.0F, 12.0F)
				.texOffs(50, 0).addBox(-5.5F, -3.5F, -5.0F, 11.0F, 6.0F, 10.0F, new CubeDeformation(0.1F))
				.texOffs(42, 25).addBox(-4.5F, 3.5F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.03F))
				.texOffs(74, 38).addBox(-6.1F, -2.0F, -7.0F, 1.0F, 5.0F, 4.0F)
				.texOffs(74, 38).addBox(5.1F, -2.0F, -7.0F, 1.0F, 5.0F, 4.0F)
				.texOffs(84, 38).addBox(-6.1F, -2.0F, 3.0F, 1.0F, 5.0F, 4.0F)
				.texOffs(84, 38).addBox(5.1F, -2.0F, 3.0F, 1.0F, 5.0F, 4.0F)
				.texOffs(84, 25).addBox(-4.0F, -6.1F, -6.5F, 8.0F, 1.0F, 12.0F)
				.texOffs(22, 50).addBox(-4.5F, -4.5F, -8.6F, 9.0F, 6.0F, 1.0F)
				.texOffs(0, 38).addBox(-4.0F, 3.1F, -6.0F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(92, 0).addBox(-4.0F, -4.0F, -8.0F, 8.0F, 7.0F, 8.0F)
				.texOffs(42, 50).addBox(-3.0F, -3.0F, -10.0F, 6.0F, 5.0F, 2.0F)
				.texOffs(0, 57).addBox(-1.5F, -5.1F, -9.5F, 3.0F, 1.0F, 2.0F)
				.texOffs(0, 50).addBox(-2.5F, -4.6F, -9.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(74, 50).addBox(-4.4F, -0.5F, -6.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(74, 50).addBox(3.4F, -0.5F, -6.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(94, 38).addBox(-2.5F, -4.5F, -7.5F, 5.0F, 1.0F, 7.0F)
				.texOffs(60, 38).addBox(-4.4F, -0.5F, -7.0F, 1.0F, 3.0F, 6.0F)
				.texOffs(60, 38).addBox(3.4F, -0.5F, -7.0F, 1.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(10, 57).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.6F, -4.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(10, 57).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.6F, -4.0F, -1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(102, 50).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(84, 50).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(114, 50).addBox(-2.0F, 4.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.4F, 19.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(102, 50).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(84, 50).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(114, 50).addBox(-2.0F, 4.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.4F, 19.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(58, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(102, 50).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(84, 50).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(114, 50).addBox(-2.0F, 4.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.4F, 19.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(58, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(102, 50).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(84, 50).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 1.0F, 5.0F)
				.texOffs(114, 50).addBox(-2.0F, 4.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.4F, 19.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
