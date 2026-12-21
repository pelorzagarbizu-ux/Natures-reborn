package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TejonLayer {
	private TejonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-3.0F, -2.8F, -8.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(68, 0).addBox(-3.6F, -3.1F, -3.0F, 7.0F, 6.0F, 6.0F)
				.texOffs(94, 0).addBox(-3.4F, -2.9F, 3.0F, 7.0F, 5.0F, 5.0F)
				.texOffs(22, 14).addBox(-3.8F, -3.3F, -1.0F, 8.0F, 2.0F, 6.0F)
				.texOffs(38, 0).addBox(-1.0F, -3.8F, -7.0F, 2.0F, 1.0F, 13.0F)
				.texOffs(0, 0).addBox(-3.0F, 2.2F, -7.0F, 6.0F, 1.0F, 13.0F)
				.texOffs(96, 14).addBox(-3.9F, -1.5F, -7.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(96, 14).addBox(2.9F, -1.5F, -7.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(104, 14).addBox(-4.1F, -1.5F, 3.5F, 1.0F, 3.0F, 3.0F)
				.texOffs(104, 14).addBox(3.1F, -1.5F, 3.5F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 14).addBox(-1.5F, -0.5F, 0.0F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 8.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(72, 24).addBox(-1.0F, -0.3F, 0.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.1047F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 14).addBox(-2.5F, -2.2F, -4.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(84, 14).addBox(-1.5F, -1.2F, -7.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(100, 24).addBox(-1.0F, -0.7F, -8.0F, 2.0F, 2.0F, 1.0F)
				.texOffs(20, 24).addBox(-2.0F, 1.5F, -4.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(80, 24).addBox(-3.3F, -0.4F, -3.6F, 1.0F, 2.0F, 2.0F)
				.texOffs(80, 24).addBox(2.3F, -0.4F, -3.6F, 1.0F, 2.0F, 2.0F)
				.texOffs(68, 14).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 4.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(34, 24).addBox(-2.0F, -2.7F, -3.5F, 4.0F, 1.0F, 3.0F)
				.texOffs(86, 24).addBox(-2.9F, -0.7F, -3.0F, 1.0F, 2.0F, 2.0F)
				.texOffs(86, 24).addBox(1.9F, -0.7F, -3.0F, 1.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(114, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -2.0F, -1.0F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(114, 24).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -2.0F, -1.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(48, 24).addBox(-1.3F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(106, 24).addBox(-1.3F, 2.4F, -3.0F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 21.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(12, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(48, 24).addBox(-1.3F, 2.4F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(106, 24).addBox(-1.3F, 2.4F, -3.0F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 21.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 24).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(60, 24).addBox(-1.3F, 2.4F, -1.6F, 3.0F, 1.0F, 3.0F)
				.texOffs(106, 24).addBox(-1.3F, 2.4F, -2.6F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.4F, 21.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F)
				.texOffs(92, 24).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(60, 24).addBox(-1.3F, 2.4F, -1.6F, 3.0F, 1.0F, 3.0F)
				.texOffs(106, 24).addBox(-1.3F, 2.4F, -2.6F, 3.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.4F, 21.0F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
