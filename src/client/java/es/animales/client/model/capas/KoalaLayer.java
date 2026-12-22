package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KoalaLayer {
	private KoalaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -5.0F, -5.0F, 8.0F, 8.0F, 10.0F)
				.texOffs(36, 0).addBox(-4.5F, -3.5F, -4.0F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.1F))
				.texOffs(0, 18).addBox(-3.5F, -5.8F, -4.0F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(32, 18).addBox(-3.0F, 3.0F, -4.0F, 6.0F, 1.0F, 8.0F)
				.texOffs(48, 36).addBox(-3.5F, 1.5F, -5.6F, 7.0F, 3.0F, 1.0F)
				.texOffs(60, 18).addBox(-4.5F, -3.0F, 2.0F, 9.0F, 6.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(110, 18).addBox(-5.0F, -2.0F, -4.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(110, 18).addBox(4.0F, -2.0F, -4.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(84, 18).addBox(-3.0F, -5.6F, -3.5F, 6.0F, 1.0F, 7.0F)
				.texOffs(94, 28).addBox(-3.5F, -4.0F, -5.6F, 7.0F, 5.0F, 1.0F)
				.texOffs(18, 28).addBox(-3.0F, 2.6F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(70, 0).addBox(-4.5F, -4.0F, -5.0F, 9.0F, 8.0F, 6.0F)
				.texOffs(92, 36).addBox(-3.5F, 1.5F, -5.5F, 7.0F, 2.0F, 1.0F)
				.texOffs(38, 36).addBox(-1.5F, -0.5F, -6.8F, 3.0F, 3.0F, 2.0F)
				.texOffs(64, 36).addBox(-2.5F, 3.3F, -5.3F, 5.0F, 1.0F, 3.0F)
				.texOffs(10, 28).addBox(-5.3F, -1.0F, -3.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(10, 28).addBox(4.3F, -1.0F, -3.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(68, 28).addBox(-4.0F, -4.5F, -4.5F, 8.0F, 1.0F, 5.0F)
				.texOffs(0, 28).addBox(-4.9F, -0.5F, -4.0F, 1.0F, 4.0F, 4.0F)
				.texOffs(0, 28).addBox(3.9F, -0.5F, -4.0F, 1.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(110, 28).addBox(-3.0F, -3.5F, -1.0F, 6.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-4.0F, -2.5F, -1.5F, 0.0F, 0.0F, -0.8727F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(110, 28).addBox(-3.0F, -3.5F, -1.0F, 6.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(4.0F, -2.5F, -1.5F, 0.0F, 0.0F, 0.8727F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(56, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 36).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(80, 36).addBox(-1.5F, 6.4F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(114, 36).addBox(-1.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(114, 36).addBox(-0.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(114, 36).addBox(0.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(56, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(0, 36).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.06F))
				.texOffs(80, 36).addBox(-1.5F, 6.4F, -1.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(114, 36).addBox(-1.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(114, 36).addBox(-0.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(114, 36).addBox(0.5F, 7.4F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(42, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(12, 36).addBox(-1.5F, 2.5F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(24, 36).addBox(-1.5F, 5.4F, -2.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(108, 36).addBox(-1.0F, 6.4F, -2.6F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(42, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.06F))
				.texOffs(12, 36).addBox(-1.5F, 2.5F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.09F))
				.texOffs(24, 36).addBox(-1.5F, 5.4F, -2.0F, 3.0F, 1.0F, 4.0F)
				.texOffs(108, 36).addBox(-1.0F, 6.4F, -2.6F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
