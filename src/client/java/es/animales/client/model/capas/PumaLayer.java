package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PumaLayer {
	private PumaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -3.5F, -9.0F, 7.0F, 8.0F, 7.0F)
				.texOffs(28, 0).addBox(-3.0F, -3.3F, -2.0F, 6.0F, 7.0F, 6.0F)
				.texOffs(52, 0).addBox(-3.5F, -3.5F, 4.0F, 7.0F, 8.0F, 5.0F)
				.texOffs(106, 15).addBox(-2.5F, 2.5F, -9.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 15).addBox(-3.0F, -4.1F, -11.0F, 6.0F, 7.0F, 3.0F)
				.texOffs(100, 0).addBox(-4.1F, -1.0F, 4.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(100, 0).addBox(3.1F, -1.0F, 4.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(86, 15).addBox(-4.1F, -2.0F, -8.0F, 1.0F, 5.0F, 3.0F)
				.texOffs(86, 15).addBox(3.1F, -2.0F, -8.0F, 1.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, 9.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_2", CubeListBuilder.create()
				.texOffs(18, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(74, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.7854F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(76, 0).addBox(-3.5F, -4.0F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(18, 25).addBox(-4.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(18, 25).addBox(3.0F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(26, 25).addBox(-2.0F, -0.5F, -7.5F, 4.0F, 2.0F, 3.0F)
				.texOffs(62, 25).addBox(-1.5F, -0.8F, -7.8F, 3.0F, 1.0F, 1.0F)
				.texOffs(30, 15).addBox(-2.0F, -3.5F, -0.5F, 4.0F, 5.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.0F, -11.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(40, 25).addBox(-1.5F, 0.0F, -3.8F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(54, 25).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.9F, -4.0F, -1.5F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(54, 25).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.9F, -4.0F, -1.5F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(58, 15).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(94, 15).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 25).addBox(-2.0F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.6F, 16.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(58, 15).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(94, 15).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 25).addBox(-2.0F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.6F, 16.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(58, 15).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(94, 15).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 25).addBox(-2.0F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(-2.8F, 16.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(58, 15).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(94, 15).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(0, 25).addBox(-2.0F, 6.5F, -3.0F, 4.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(2.8F, 16.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
