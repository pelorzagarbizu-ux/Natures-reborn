package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RapeAbisalLayer {
	private RapeAbisalLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -1.75F, 7.0F, 8.0F, 4.5F)
				.texOffs(22, 13).addBox(-2.625F, -3.25F, 2.5F, 5.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-3.625F, -3.75F, -3.0F, 7.0F, 4.0F, 4.0F)
				.texOffs(0, 27).addBox(-3.0F, -1.4F, -4.75F, 6.0F, 1.5F, 2.0F)
				.texOffs(43, 21).addBox(-3.2F, 0.1F, -2.5F, 6.5F, 0.5F, 3.0F)
				.texOffs(58, 27).addBox(-2.8F, 0.1F, -4.3F, 0.5F, 1.5F, 0.5F)
				.texOffs(40, 27).addBox(-1.8F, 0.1F, -4.6F, 0.5F, 2.0F, 0.5F)
				.texOffs(60, 27).addBox(-0.7F, 0.1F, -4.7F, 0.5F, 1.5F, 0.5F)
				.texOffs(42, 27).addBox(0.4F, 0.1F, -4.7F, 0.5F, 2.0F, 0.5F)
				.texOffs(62, 27).addBox(1.4F, 0.1F, -4.6F, 0.5F, 1.5F, 0.5F)
				.texOffs(44, 27).addBox(2.4F, 0.1F, -4.3F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -1.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("lure", CubeListBuilder.create()
				.texOffs(39, 21).addBox(-0.25F, -4.0F, -0.25F, 0.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.4F, -2.2F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("lure_tip", CubeListBuilder.create()
				.texOffs(41, 21).addBox(-0.2F, -4.0F, -0.2F, 0.5F, 4.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.75F, 0.0F, 1.2915F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("bulb", CubeListBuilder.create()
				.texOffs(22, 27).addBox(-0.7F, -1.2F, -0.7F, 1.5F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(23, 0).addBox(-3.75F, 0.2F, -5.6F, 7.5F, 2.5F, 6.5F)
				.texOffs(0, 21).addBox(-3.3F, 0.1F, -5.1F, 6.5F, 0.5F, 5.5F)
				.texOffs(46, 27).addBox(-3.2F, -2.4F, -4.6F, 0.5F, 2.5F, 0.5F)
				.texOffs(48, 27).addBox(-2.3F, -1.6F, -5.1F, 0.5F, 2.0F, 0.5F)
				.texOffs(16, 27).addBox(-1.3F, -2.9F, -5.3F, 0.5F, 3.0F, 0.5F)
				.texOffs(50, 27).addBox(-0.2F, -1.7F, -5.4F, 0.5F, 2.0F, 0.5F)
				.texOffs(18, 27).addBox(0.9F, -2.6F, -5.3F, 0.5F, 3.0F, 0.5F)
				.texOffs(52, 27).addBox(1.9F, -1.5F, -5.1F, 0.5F, 2.0F, 0.5F)
				.texOffs(20, 27).addBox(2.8F, -2.5F, -4.6F, 0.5F, 3.0F, 0.5F)
				.texOffs(54, 27).addBox(-3.5F, -1.6F, -3.0F, 0.5F, 2.0F, 0.5F)
				.texOffs(56, 27).addBox(3.1F, -1.6F, -3.0F, 0.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.2F, 0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(36, 13).addBox(-1.7F, -2.1F, -0.75F, 3.5F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(31, 21).addBox(-1.0F, -1.25F, -0.5F, 2.0F, 2.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(51, 0).addBox(-0.1F, -2.6F, 0.0F, 0.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(24, 21).addBox(-0.1F, -2.0F, -0.5F, 0.0F, 2.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -3.6F, 2.2F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p11 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(28, 27).addBox(-2.75F, -1.1F, 0.0F, 3.0F, 2.5F, 0.0F),
			PartPose.offsetAndRotation(-3.25F, 1.0F, 0.5F, 0.0F, 0.5934F, -0.1745F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(34, 27).addBox(0.0F, -1.1F, 0.0F, 3.0F, 2.5F, 0.0F),
			PartPose.offsetAndRotation(3.25F, 1.0F, 0.5F, 0.0F, -0.5934F, 0.1745F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
