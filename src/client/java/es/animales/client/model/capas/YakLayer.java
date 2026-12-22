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
				.texOffs(0, 0).addBox(-6.0F, -6.0F, -9.0F, 12.0F, 11.0F, 18.0F)
				.texOffs(46, 29).addBox(-5.0F, -9.0F, -9.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(16, 51).addBox(-4.0F, -10.0F, -8.0F, 8.0F, 1.0F, 5.0F)
				.texOffs(60, 0).addBox(-6.6F, 1.0F, -9.2F, 1.0F, 6.0F, 18.0F)
				.texOffs(60, 0).addBox(5.6F, 1.0F, -9.2F, 1.0F, 6.0F, 18.0F)
				.texOffs(20, 43).addBox(-6.0F, 2.0F, -9.7F, 12.0F, 6.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(42, 51).addBox(-6.0F, 2.0F, 8.7F, 12.0F, 5.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(68, 51).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F)
				.texOffs(98, 0).addBox(-2.0F, 2.0F, -1.5F, 4.0F, 11.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -4.0F, 9.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("bags", CubeListBuilder.create()
				.texOffs(28, 29).addBox(-8.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(28, 29).addBox(6.0F, 0.0F, -3.0F, 2.0F, 6.0F, 7.0F)
				.texOffs(92, 51).addBox(-6.0F, -3.3F, -2.0F, 12.0F, 1.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-3.5F, -3.5F, -6.0F, 7.0F, 7.0F, 7.0F)
				.texOffs(88, 43).addBox(-2.5F, -0.8F, -9.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(46, 43).addBox(-3.0F, -4.6F, -5.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(0, 43).addBox(-3.0F, 3.5F, -5.0F, 6.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -10.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(80, 51).addBox(-4.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-3.2F, -2.5F, -2.5F, 0.0F, -0.1745F, 0.1396F));
		PartDefinition p6 = p5.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(76, 51).addBox(0.0F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.2618F));
		PartDefinition p7 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(80, 51).addBox(0.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(3.2F, -2.5F, -2.5F, 0.0F, 0.1745F, -0.1396F));
		PartDefinition p8 = p7.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(76, 51).addBox(-1.0F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.2618F));
		PartDefinition p9 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(120, 51).addBox(-3.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 0.5F, -0.5F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p10 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(120, 51).addBox(0.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 0.5F, -0.5F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p11 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(104, 29).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(104, 43).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(68, 43).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.8F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(104, 29).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(104, 43).addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(68, 43).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.8F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(82, 29).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(0, 51).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(68, 43).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.8F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(82, 29).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.05F))
				.texOffs(0, 51).addBox(-2.0F, 4.0F, -1.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(68, 43).addBox(-2.3F, 6.0F, -2.6F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.8F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
