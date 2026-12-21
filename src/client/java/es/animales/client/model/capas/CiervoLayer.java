package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CiervoLayer {
	private CiervoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -8.0F, 7.0F, 9.0F, 8.0F)
				.texOffs(30, 0).addBox(-3.5F, -4.0F, 0.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(100, 17).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 8.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-2.0F, -9.5F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.1F))
				.texOffs(76, 0).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 7.0F, 5.0F)
				.texOffs(34, 17).addBox(-2.0F, -8.0F, -3.5F, 4.0F, 8.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -6.5F, 0.5934F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(50, 17).addBox(-1.5F, -1.2F, -8.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.384F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(106, 17).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-2.0F, -2.0F, 0.5F, 0.0F, -0.2618F, -1.0123F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(106, 17).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(2.0F, -2.0F, 0.5F, 0.0F, 0.2618F, 1.0123F));
		PartDefinition p7 = p4.addOrReplaceChild("antlers", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(46, 17).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2F))
				.texOffs(80, 17).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(-1.4F, -2.8F, -1.2F, -0.4189F, 0.0F, -0.4538F));
		PartDefinition p9 = p8.addOrReplaceChild("right_antler_t1", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p10 = p8.addOrReplaceChild("right_antler_t2", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
		PartDefinition p11 = p8.addOrReplaceChild("right_antler_up", CubeListBuilder.create()
				.texOffs(84, 17).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.4538F, 0.0F, 0.1396F));
		PartDefinition p12 = p11.addOrReplaceChild("right_antler_t3", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.6981F, 0.0F, 0.1745F));
		PartDefinition p13 = p11.addOrReplaceChild("right_antler_t4", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.2618F, 0.0F, -0.6109F));
		PartDefinition p14 = p7.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(46, 17).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2F))
				.texOffs(80, 17).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(1.4F, -2.8F, -1.2F, -0.4189F, 0.0F, 0.4538F));
		PartDefinition p15 = p14.addOrReplaceChild("left_antler_t1", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 1.0821F, 0.0F, 0.0F));
		PartDefinition p16 = p14.addOrReplaceChild("left_antler_t2", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
		PartDefinition p17 = p14.addOrReplaceChild("left_antler_up", CubeListBuilder.create()
				.texOffs(84, 17).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)),
			PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.4538F, 0.0F, -0.1396F));
		PartDefinition p18 = p17.addOrReplaceChild("left_antler_t3", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.6981F, 0.0F, -0.1745F));
		PartDefinition p19 = p17.addOrReplaceChild("left_antler_t4", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -0.2618F, 0.0F, 0.6109F));
		PartDefinition p20 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(64, 17).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(88, 17).addBox(-1.3F, 10.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(-2.2F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(22, 17).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(64, 17).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(88, 17).addBox(-1.3F, 10.0F, -1.6F, 3.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(2.2F, 12.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(72, 17).addBox(-1.0F, 6.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(88, 17).addBox(-1.3F, 10.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.2F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(72, 17).addBox(-1.0F, 6.0F, -0.6F, 2.0F, 5.0F, 2.0F)
				.texOffs(88, 17).addBox(-1.3F, 10.0F, -1.6F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.2F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
