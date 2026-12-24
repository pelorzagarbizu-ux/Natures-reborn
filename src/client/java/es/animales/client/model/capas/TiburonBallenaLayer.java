package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TiburonBallenaLayer {
	private TiburonBallenaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7.25F, -4.9F, -10.0F, 14.5F, 9.5F, 8.0F)
				.texOffs(45, 0).addBox(-7.0F, -5.4F, -2.25F, 14.0F, 10.0F, 6.5F, new CubeDeformation(0.03F))
				.texOffs(34, 18).addBox(-5.5F, -4.6F, 4.0F, 11.0F, 9.0F, 6.5F)
				.texOffs(86, 0).addBox(-3.875F, -5.9F, -9.0F, 1.0F, 1.0F, 16.0F)
				.texOffs(0, 35).addBox(-7.475F, -2.5F, -8.0F, 1.0F, 1.0F, 15.0F)
				.texOffs(0, 18).addBox(3.125F, -5.9F, -9.0F, 1.0F, 1.0F, 16.0F)
				.texOffs(32, 35).addBox(6.725F, -2.5F, -8.0F, 1.0F, 1.0F, 15.0F),
			PartPose.offsetAndRotation(0.0F, 16.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(73, 35).addBox(-7.0F, -4.25F, -5.0F, 14.0F, 7.0F, 6.0F)
				.texOffs(36, 51).addBox(-6.5F, -3.5F, -10.0F, 13.0F, 4.5F, 5.5F)
				.texOffs(52, 63).addBox(-5.5F, 0.75F, -8.5F, 11.0F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(81, 51).addBox(-6.25F, -0.1F, -6.0F, 12.5F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(24, 51).addBox(-0.625F, -4.5F, -1.5F, 1.0F, 5.5F, 5.0F)
				.texOffs(84, 63).addBox(-0.5F, -6.75F, 0.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -5.25F, 2.0F, -0.4538F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(69, 18).addBox(-3.75F, -3.5F, -1.5F, 7.5F, 6.5F, 9.0F)
				.texOffs(120, 63).addBox(-0.5F, -5.0F, 3.0F, 1.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, 10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 51).addBox(-2.125F, -2.0F, -0.75F, 4.0F, 4.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, 6.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("lobe_up", CubeListBuilder.create()
				.texOffs(64, 35).addBox(-0.55F, -10.5F, -1.0F, 1.0F, 11.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("lobe_down", CubeListBuilder.create()
				.texOffs(73, 51).addBox(-0.55F, -0.5F, -1.0F, 1.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 63).addBox(-8.0F, -0.7F, 0.0F, 8.0F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(-6.75F, 2.25F, -6.0F, 0.0F, 0.4189F, -0.384F));
		PartDefinition p11 = p10.addOrReplaceChild("right_fin_tip", CubeListBuilder.create()
				.texOffs(92, 63).addBox(-3.5F, -0.56F, 0.0F, 3.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(-7.6F, 0.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(26, 63).addBox(0.0F, -0.7F, 0.0F, 8.0F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(6.75F, 2.25F, -6.0F, 0.0F, -0.4189F, 0.384F));
		PartDefinition p13 = p12.addOrReplaceChild("left_fin_tip", CubeListBuilder.create()
				.texOffs(106, 63).addBox(0.0F, -0.56F, 0.0F, 3.5F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(7.6F, 0.0F, 0.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
