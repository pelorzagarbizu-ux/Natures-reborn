package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OlmLayer {
	private OlmLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 12.0F)
				.texOffs(42, 14).addBox(-1.0F, -0.7F, -7.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(32, 14).addBox(-1.5F, -1.5F, 4.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-1.5F, -1.2F, 0.0F, 3.0F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.0F, -0.7F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(24, 14).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.0F, -1.0F, -4.0F, 2.0F, 2.0F, 4.0F)
				.texOffs(8, 20).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(50, 14).addBox(-1.0F, -2.0F, -3.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(12, 14).addBox(-0.5F, 1.0F, -5.5F, 1.0F, 1.0F, 5.0F)
				.texOffs(14, 20).addBox(-2.0F, -1.5F, -3.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(20, 20).addBox(1.0F, -1.5F, -3.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(26, 20).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 21.9F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 20).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(36, 20).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 20).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 22.7F, -4.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p7 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 20).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(36, 20).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 20).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 22.7F, -4.0F, 0.0F, 0.0F, 0.9599F));
		PartDefinition p8 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 20).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(36, 20).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 20).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.3F, 22.7F, 4.0F, 0.0F, 0.0F, -0.9599F));
		PartDefinition p9 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(32, 20).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F)
				.texOffs(0, 20).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(36, 20).addBox(-1.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F)
				.texOffs(36, 20).addBox(0.0F, 0.5F, -2.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.3F, 22.7F, 4.0F, 0.0F, 0.0F, 0.9599F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
