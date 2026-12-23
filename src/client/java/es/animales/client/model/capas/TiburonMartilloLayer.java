package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TiburonMartilloLayer {
	private TiburonMartilloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-2.875F, -2.9F, -8.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(0, 0).addBox(-3.25F, -3.4F, -3.25F, 6.5F, 7.0F, 6.0F)
				.texOffs(0, 13).addBox(-2.75F, -3.0F, 2.25F, 5.5F, 6.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-2.5F, -1.75F, -3.25F, 5.0F, 4.0F, 4.0F)
				.texOffs(14, 32).addBox(-4.0F, -1.25F, -5.75F, 8.0F, 2.0F, 3.0F)
				.texOffs(42, 24).addBox(-7.275F, -1.35F, -5.4F, 4.0F, 2.5F, 3.0F)
				.texOffs(0, 32).addBox(3.525F, -1.35F, -5.4F, 4.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.25F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(18, 38).addBox(-1.8F, -0.2F, -2.6F, 3.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.4F, -1.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(18, 24).addBox(-0.5F, -3.75F, -0.5F, 1.0F, 4.0F, 4.0F)
				.texOffs(28, 24).addBox(-0.4F, -6.75F, 0.75F, 1.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.9F, -2.5F, -0.4189F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(21, 13).addBox(-2.125F, -2.25F, -1.0F, 4.0F, 4.5F, 6.0F)
				.texOffs(31, 38).addBox(-0.375F, -3.5F, 2.5F, 1.0F, 2.0F, 2.0F)
				.texOffs(37, 38).addBox(-0.375F, 1.75F, 2.0F, 1.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(41, 13).addBox(-1.2F, -1.4F, -0.5F, 2.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.1F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("lobe_up", CubeListBuilder.create()
				.texOffs(25, 0).addBox(-0.4F, -8.0F, -0.75F, 1.0F, 8.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -0.6632F, 0.0F, 0.0F));
		PartDefinition p9 = p7.addOrReplaceChild("lobe_down", CubeListBuilder.create()
				.texOffs(36, 24).addBox(-0.4F, -0.5F, -0.75F, 1.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.6283F, 0.0F, 0.0F));
		PartDefinition p10 = p1.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(36, 32).addBox(-6.0F, -0.45F, 0.0F, 6.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.75F, 1.75F, -3.75F, 0.0F, 0.4538F, -0.4189F));
		PartDefinition p11 = p10.addOrReplaceChild("right_fin_tip", CubeListBuilder.create()
				.texOffs(43, 38).addBox(-2.5F, -0.36F, 0.0F, 2.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(-5.6F, 0.0F, 0.3F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p1.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 38).addBox(0.0F, -0.45F, 0.0F, 6.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.75F, 1.75F, -3.75F, 0.0F, -0.4538F, 0.4189F));
		PartDefinition p13 = p12.addOrReplaceChild("left_fin_tip", CubeListBuilder.create()
				.texOffs(52, 38).addBox(0.0F, -0.36F, 0.0F, 2.5F, 0.5F, 2.0F),
			PartPose.offsetAndRotation(5.6F, 0.0F, 0.3F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
