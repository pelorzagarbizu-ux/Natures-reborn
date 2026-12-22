package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class YakLayer {
	private YakLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.5F, -9.0F, 13.0F, 12.0F, 18.0F)
				.texOffs(0, 45).addBox(-5.5F, -9.5F, -9.0F, 11.0F, 4.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(28, 65).addBox(-4.0F, -10.5F, -8.0F, 8.0F, 1.0F, 5.0F)
				.texOffs(62, 0).addBox(-7.1F, 1.0F, -9.2F, 1.0F, 6.0F, 18.0F)
				.texOffs(62, 0).addBox(6.1F, 1.0F, -9.2F, 1.0F, 6.0F, 18.0F)
				.texOffs(60, 57).addBox(-6.5F, 1.5F, -9.7F, 13.0F, 6.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(0, 65).addBox(-6.5F, 1.5F, 8.7F, 13.0F, 5.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(54, 65).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(32, 30).addBox(-2.0F, 2.0F, -1.5F, 4.0F, 11.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("bags", CubeListBuilder.create()
				.texOffs(74, 30).addBox(-8.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(74, 30).addBox(6.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(86, 65).addBox(-6.0F, -3.3F, -2.0F, 12.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-4.5F, -4.5F, -6.0F, 9.0F, 8.0F, 7.0F)
				.texOffs(110, 57).addBox(-3.0F, -0.8F, -9.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(88, 57).addBox(-3.0F, -5.6F, -5.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(0, 57).addBox(-3.0F, 3.5F, -5.0F, 6.0F, 4.0F, 4.0F)
				.texOffs(38, 45).addBox(-5.5F, -3.5F, -2.0F, 11.0F, 9.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(62, 65).addBox(-5.9F, 0.5F, -4.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(62, 65).addBox(3.9F, 0.5F, -4.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -10.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(74, 65).addBox(-4.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-4.2F, -3.5F, -2.5F, 0.0F, -0.1745F, 0.1396F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(70, 65).addBox(0.0F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.2618F));
		PartDefinition p7 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(74, 65).addBox(0.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(4.2F, -3.5F, -2.5F, 0.0F, 0.1745F, -0.1396F));
		PartDefinition p8 = p7.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(70, 65).addBox(-1.0F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.2618F));
		PartDefinition p9 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(114, 65).addBox(-3.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, -0.5F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p10 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(114, 65).addBox(0.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, -0.5F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(66, 45).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(20, 57).addBox(-2.5F, 4.0F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(90, 45).addBox(-2.8F, 6.0F, -3.1F, 6.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(-4.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(66, 45).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(20, 57).addBox(-2.5F, 4.0F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(90, 45).addBox(-2.8F, 6.0F, -3.1F, 6.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(4.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 30).addBox(-3.0F, -2.0F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.05F))
				.texOffs(40, 57).addBox(-2.5F, 4.0F, -2.1F, 5.0F, 3.0F, 5.0F)
				.texOffs(90, 45).addBox(-2.8F, 6.0F, -3.1F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-4.2F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(48, 30).addBox(-3.0F, -2.0F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.05F))
				.texOffs(40, 57).addBox(-2.5F, 4.0F, -2.1F, 5.0F, 3.0F, 5.0F)
				.texOffs(90, 45).addBox(-2.8F, 6.0F, -3.1F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(4.2F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
