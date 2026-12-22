package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PumaLayer {
	private PumaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -9.0F, 6.0F, 7.0F, 7.0F)
				.texOffs(26, 0).addBox(-2.5F, -2.8F, -2.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(0, 14).addBox(-3.0F, -3.0F, 4.0F, 6.0F, 7.0F, 5.0F)
				.texOffs(32, 36).addBox(-2.0F, 3.0F, -9.5F, 4.0F, 2.0F, 4.0F)
				.texOffs(12, 26).addBox(-2.5F, -3.6F, -11.0F, 5.0F, 6.0F, 3.0F)
				.texOffs(22, 14).addBox(-3.6F, -1.0F, 4.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(22, 14).addBox(2.6F, -1.0F, 4.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(12, 36).addBox(-3.6F, -2.0F, -8.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(12, 36).addBox(2.6F, -2.0F, -8.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(44, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 9.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_2", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.7854F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(34, 14).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(48, 36).addBox(-3.5F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(48, 36).addBox(2.5F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(28, 44).addBox(-1.5F, -0.5F, -7.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(46, 44).addBox(-1.0F, -0.8F, -7.8F, 2.0F, 1.0F, 1.0F)
				.texOffs(28, 26).addBox(-2.0F, -2.5F, -0.5F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -11.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 44).addBox(-1.5F, 0.0F, -3.8F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 44).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, -3.0F, -1.5F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 44).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, -3.0F, -1.5F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(56, 36).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(14, 44).addBox(-1.5F, 6.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.2F, 16.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(56, 36).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(14, 44).addBox(-1.5F, 6.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.2F, 16.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(56, 36).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(14, 44).addBox(-1.5F, 6.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.4F, 16.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(56, 36).addBox(-1.0F, 2.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(14, 44).addBox(-1.5F, 6.5F, -2.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.4F, 16.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
