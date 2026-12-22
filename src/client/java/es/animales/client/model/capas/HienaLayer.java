package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class HienaLayer {
	private HienaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-3.5F, -4.0F, -8.0F, 7.0F, 8.0F, 8.0F)
				.texOffs(60, 0).addBox(-3.0F, -3.5F, 0.0F, 6.0F, 7.0F, 7.0F)
				.texOffs(26, 18).addBox(-2.5F, -4.6F, -6.5F, 5.0F, 1.0F, 5.0F)
				.texOffs(62, 18).addBox(-3.0F, -3.0F, -8.6F, 6.0F, 5.0F, 1.0F)
				.texOffs(110, 18).addBox(-2.5F, 3.6F, -6.0F, 5.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(0, 0).addBox(0.0F, -3.0F, 0.0F, 0.0F, 3.0F, 15.0F),
			PartPose.offsetAndRotation(0.0F, -3.1F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(42, 26).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(34, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(98, 0).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(76, 18).addBox(-2.0F, -0.5F, -8.0F, 4.0F, 3.0F, 3.0F)
				.texOffs(0, 26).addBox(-2.5F, -3.5F, -4.5F, 5.0F, 1.0F, 4.0F)
				.texOffs(102, 18).addBox(-3.4F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(102, 18).addBox(2.4F, -0.5F, -4.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(18, 26).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(46, 26).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -3.0F, -1.5F, 0.0F, 0.0F, -0.3491F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(46, 26).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -3.0F, -1.5F, 0.0F, 0.0F, 0.3491F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 11.0F, 3.0F)
				.texOffs(90, 18).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F))
				.texOffs(46, 18).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.2F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 11.0F, 3.0F)
				.texOffs(90, 18).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.35F))
				.texOffs(46, 18).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.2F, 13.0F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F)
				.texOffs(14, 18).addBox(-1.5F, 4.0F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(46, 18).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.2F, 16.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F)
				.texOffs(14, 18).addBox(-1.5F, 4.0F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(46, 18).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.2F, 16.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
