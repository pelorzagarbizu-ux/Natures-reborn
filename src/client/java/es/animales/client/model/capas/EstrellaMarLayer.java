package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class EstrellaMarLayer {
	private EstrellaMarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.75F, -1.4F, -1.75F, 3.5F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 22.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(57, 12).addBox(-0.75F, -2.0F, -0.75F, 1.5F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("ray0", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-1.5F, -1.1F, -3.4F, 3.0F, 2.0F, 4.0F)
				.texOffs(0, 17).addBox(-0.975F, -1.75F, -1.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(4, 17).addBox(0.125F, -1.7F, -2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, -1.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("raya0", CubeListBuilder.create()
				.texOffs(28, 6).addBox(-1.0F, -0.75F, -3.0F, 2.0F, 1.5F, 3.5F, new CubeDeformation(0.03F))
				.texOffs(8, 17).addBox(-0.375F, -1.3F, -1.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("rayb0", CubeListBuilder.create()
				.texOffs(22, 12).addBox(-0.55F, -0.5F, -2.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("ray1", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.5F, -1.1F, -3.4F, 3.0F, 2.0F, 4.0F)
				.texOffs(12, 17).addBox(-0.975F, -1.75F, -1.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(16, 17).addBox(0.125F, -1.7F, -2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(1.4266F, 0.1F, -0.4635F, 0.0F, -1.2566F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("raya1", CubeListBuilder.create()
				.texOffs(39, 6).addBox(-1.0F, -0.75F, -3.0F, 2.0F, 1.5F, 3.5F)
				.texOffs(20, 17).addBox(-0.375F, -1.3F, -1.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("rayb1", CubeListBuilder.create()
				.texOffs(29, 12).addBox(-0.55F, -0.5F, -2.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("ray2", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-1.5F, -1.1F, -3.4F, 3.0F, 2.0F, 4.0F)
				.texOffs(24, 17).addBox(-0.975F, -1.75F, -1.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(28, 17).addBox(0.125F, -1.7F, -2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.8817F, 0.1F, 1.2135F, 0.0F, -2.5133F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("raya2", CubeListBuilder.create()
				.texOffs(50, 6).addBox(-1.0F, -0.75F, -3.0F, 2.0F, 1.5F, 3.5F)
				.texOffs(32, 17).addBox(-0.375F, -1.3F, -1.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("rayb2", CubeListBuilder.create()
				.texOffs(36, 12).addBox(-0.55F, -0.5F, -2.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("ray3", CubeListBuilder.create()
				.texOffs(0, 6).addBox(-1.5F, -1.1F, -3.4F, 3.0F, 2.0F, 4.0F)
				.texOffs(36, 17).addBox(-0.975F, -1.75F, -1.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(40, 17).addBox(0.125F, -1.7F, -2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-0.8817F, 0.1F, 1.2135F, 0.0F, -3.7699F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("raya3", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.0F, -0.75F, -3.0F, 2.0F, 1.5F, 3.5F)
				.texOffs(44, 17).addBox(-0.375F, -1.3F, -1.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("rayb3", CubeListBuilder.create()
				.texOffs(43, 12).addBox(-0.55F, -0.5F, -2.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -2.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p1.addOrReplaceChild("ray4", CubeListBuilder.create()
				.texOffs(14, 6).addBox(-1.5F, -1.1F, -3.4F, 3.0F, 2.0F, 4.0F)
				.texOffs(48, 17).addBox(-0.975F, -1.75F, -1.4F, 1.0F, 1.0F, 1.0F)
				.texOffs(52, 17).addBox(0.125F, -1.7F, -2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-1.4266F, 0.1F, -0.4635F, 0.0F, -5.0265F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("raya4", CubeListBuilder.create()
				.texOffs(11, 12).addBox(-1.0F, -0.75F, -3.0F, 2.0F, 1.5F, 3.5F)
				.texOffs(56, 17).addBox(-0.375F, -1.3F, -1.6F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -3.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("rayb4", CubeListBuilder.create()
				.texOffs(50, 12).addBox(-0.55F, -0.5F, -2.25F, 1.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.15F, -2.75F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
