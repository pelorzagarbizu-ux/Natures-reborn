package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CaballitoMarLayer {
	private CaballitoMarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-1.125F, -3.75F, -1.2F, 2.0F, 4.0F, 2.5F)
				.texOffs(0, 0).addBox(-1.55F, 0.0F, -2.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(35, 0).addBox(-1.3F, 3.0F, -1.6F, 2.5F, 2.5F, 3.0F)
				.texOffs(48, 7).addBox(-0.2F, -2.6F, 1.2F, 0.5F, 0.5F, 0.5F)
				.texOffs(50, 7).addBox(-0.2F, -1.0F, 1.2F, 0.5F, 0.5F, 0.5F)
				.texOffs(52, 7).addBox(-0.2F, 0.6F, 1.8F, 0.5F, 0.5F, 0.5F)
				.texOffs(54, 7).addBox(-0.2F, 2.2F, 1.8F, 0.5F, 0.5F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.1047F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(23, 0).addBox(-1.5F, -3.0F, -1.9F, 3.0F, 3.0F, 3.0F)
				.texOffs(54, 0).addBox(-0.55F, -1.4F, -5.1F, 1.0F, 1.0F, 3.5F)
				.texOffs(27, 7).addBox(-0.7F, -1.5F, -5.6F, 1.5F, 1.5F, 1.0F)
				.texOffs(21, 7).addBox(-0.7F, -4.1F, -0.3F, 1.5F, 1.5F, 1.5F)
				.texOffs(42, 7).addBox(-0.7F, -4.8F, -0.2F, 0.5F, 1.0F, 0.5F)
				.texOffs(44, 7).addBox(0.3F, -4.8F, -0.2F, 0.5F, 1.0F, 0.5F)
				.texOffs(46, 7).addBox(-0.2F, -4.8F, 0.7F, 0.5F, 1.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.5F, -0.2F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(15, 7).addBox(-0.075F, -0.9F, 0.0F, 0.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(-1.25F, -0.9F, 0.3F, 0.0F, 0.5934F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(18, 7).addBox(-0.075F, -0.9F, 0.0F, 0.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(1.25F, -0.9F, 0.3F, 0.0F, -0.5934F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-1.05F, -0.4F, -1.1F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.0F, 0.2F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-0.8F, -0.3F, -0.85F, 1.5F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 3.3F, 0.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(6, 7).addBox(-0.625F, -0.2F, -0.65F, 1.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 2.8F, 0.0F, -1.0123F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_end", CubeListBuilder.create()
				.texOffs(32, 7).addBox(-0.475F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 2.3F, 0.0F, -1.3265F, 0.0F, 0.0F));
		PartDefinition p9 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(11, 7).addBox(-0.075F, -1.25F, 0.0F, 0.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(36, 7).addBox(-0.075F, -0.75F, 0.0F, 0.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(-1.1F, -2.4F, 0.4F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(39, 7).addBox(-0.075F, -0.75F, 0.0F, 0.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(1.1F, -2.4F, 0.4F, 0.0F, -0.5236F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
