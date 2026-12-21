package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JaguarLayer {
	private JaguarLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.5F, -8.0F, 8.0F, 9.0F, 7.0F)
				.texOffs(56, 0).addBox(-3.5F, -4.0F, -1.0F, 7.0F, 8.0F, 4.0F)
				.texOffs(30, 0).addBox(-3.7F, -4.3F, 3.0F, 7.0F, 8.0F, 6.0F)
				.texOffs(46, 16).addBox(-3.5F, 2.5F, -2.0F, 7.0F, 2.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(0, 25).addBox(-3.0F, -5.5F, -8.0F, 6.0F, 1.0F, 5.0F)
				.texOffs(0, 16).addBox(-3.0F, -4.0F, -10.5F, 6.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(72, 16).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.1F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, -0.6632F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(78, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 6.0F, 5.0F)
				.texOffs(88, 16).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 3.0F, 4.0F)
				.texOffs(78, 25).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 2.0F, 3.0F)
				.texOffs(106, 25).addBox(-2.5F, 1.0F, -7.0F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(120, 25).addBox(-1.0F, -1.5F, -6.5F, 2.0F, 1.0F, 2.0F)
				.texOffs(42, 25).addBox(-3.0F, -4.0F, -4.5F, 6.0F, 1.0F, 4.0F)
				.texOffs(34, 25).addBox(-3.9F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F)
				.texOffs(34, 25).addBox(2.9F, -1.0F, -4.0F, 1.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 8.5F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(92, 25).addBox(-2.0F, 0.0F, -2.8F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, -1.5F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, -1.5F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 16).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(34, 16).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(62, 25).addBox(-2.0F, 9.5F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(18, 16).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F)
				.texOffs(34, 16).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(62, 25).addBox(-2.0F, 9.5F, -2.5F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.5F, 13.5F, -5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-2.0F, -0.5F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(114, 16).addBox(-1.5F, 5.5F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(62, 25).addBox(-2.0F, 9.5F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(-2.5F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-2.0F, -0.5F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(114, 16).addBox(-1.5F, 5.5F, -1.0F, 3.0F, 4.0F, 3.0F)
				.texOffs(62, 25).addBox(-2.0F, 9.5F, -2.0F, 4.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(2.5F, 13.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
