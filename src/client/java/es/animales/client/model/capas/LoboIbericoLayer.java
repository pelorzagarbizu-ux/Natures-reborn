package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LoboIbericoLayer {
	private LoboIbericoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5F, -4.0F, -7.0F, 7.0F, 8.0F, 14.0F)
				.texOffs(42, 0).addBox(-2.5F, -4.6F, -5.5F, 5.0F, 1.0F, 11.0F)
				.texOffs(0, 33).addBox(-3.0F, -3.0F, -7.6F, 6.0F, 5.0F, 1.0F)
				.texOffs(98, 0).addBox(-2.5F, 3.6F, -5.0F, 5.0F, 1.0F, 10.0F)
				.texOffs(30, 22).addBox(-4.0F, -4.5F, -8.0F, 8.0F, 6.0F, 3.0F, new CubeDeformation(0.2F))
				.texOffs(46, 33).addBox(-3.0F, -1.0F, -8.3F, 6.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 9.0F)
				.texOffs(60, 33).addBox(-1.5F, -1.5F, 7.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.05F))
				.texOffs(52, 22).addBox(-2.0F, -1.5F, 2.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -2.5F, 6.5F, -1.0472F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(8, 22).addBox(-3.0F, -2.5F, -5.0F, 6.0F, 5.0F, 5.0F)
				.texOffs(28, 33).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 1.0F, 4.0F)
				.texOffs(70, 33).addBox(-3.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(70, 33).addBox(2.4F, 0.0F, -4.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(102, 22).addBox(-1.5F, -0.5F, -9.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(82, 22).addBox(-3.6F, -1.0F, -5.0F, 7.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(14, 33).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(96, 33).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -2.5F, -2.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(96, 33).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -2.5F, -2.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(78, 33).addBox(-1.3F, -1.5F, -1.3F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(0, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(86, 33).addBox(-1.0F, 9.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(78, 33).addBox(-1.3F, -1.5F, -1.3F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(0, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(86, 33).addBox(-1.0F, 9.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(70, 22).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(86, 33).addBox(-1.0F, 9.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(-2.5F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(70, 22).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
				.texOffs(0, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(86, 33).addBox(-1.0F, 9.0F, -1.5F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(2.5F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
