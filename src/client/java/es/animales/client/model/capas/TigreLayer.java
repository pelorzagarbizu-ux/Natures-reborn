package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TigreLayer {
	private TigreLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.5F, -5.5F, -11.0F, 11.0F, 11.0F, 9.0F)
				.texOffs(40, 0).addBox(-5.0F, -5.0F, -2.0F, 10.0F, 10.0F, 7.0F)
				.texOffs(74, 0).addBox(-5.2F, -5.5F, 5.0F, 10.0F, 10.0F, 6.0F)
				.texOffs(0, 35).addBox(-4.0F, 3.0F, -7.0F, 8.0F, 2.0F, 12.0F, new CubeDeformation(0.03F))
				.texOffs(46, 78).addBox(-4.0F, -6.5F, -10.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(62, 78).addBox(1.0F, -6.5F, -10.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(96, 49).addBox(-5.7F, -5.0F, -12.0F, 11.0F, 7.0F, 2.0F)
				.texOffs(66, 70).addBox(-4.5F, -6.1F, -9.5F, 9.0F, 1.0F, 6.0F)
				.texOffs(24, 70).addBox(-5.0F, -4.5F, -11.6F, 10.0F, 7.0F, 1.0F)
				.texOffs(0, 78).addBox(-4.5F, 4.1F, -9.0F, 9.0F, 1.0F, 5.0F)
				.texOffs(82, 61).addBox(-3.5F, -6.5F, -9.0F, 7.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(40, 35).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 11.0F, 0.9599F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(84, 49).addBox(-1.3F, 0.0F, -1.3F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.2F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-5.0F, -4.0F, -7.0F, 10.0F, 8.0F, 7.0F)
				.texOffs(46, 61).addBox(-6.0F, -0.5F, -6.0F, 2.0F, 5.0F, 4.0F)
				.texOffs(58, 61).addBox(4.0F, -0.5F, -6.0F, 2.0F, 5.0F, 4.0F)
				.texOffs(28, 78).addBox(-3.0F, 0.5F, -10.0F, 6.0F, 3.0F, 3.0F)
				.texOffs(28, 84).addBox(-3.5F, -3.0F, -7.5F, 7.0F, 1.0F, 1.0F)
				.texOffs(0, 84).addBox(-7.0F, 1.0F, -6.5F, 14.0F, 3.0F, 0.0F)
				.texOffs(96, 70).addBox(-4.0F, -4.5F, -6.5F, 8.0F, 1.0F, 6.0F)
				.texOffs(70, 61).addBox(-5.4F, -0.5F, -6.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(70, 61).addBox(4.4F, -0.5F, -6.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(24, 49).addBox(-6.0F, -3.0F, -3.0F, 12.0F, 8.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(78, 78).addBox(-6.4F, 1.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.06F))
				.texOffs(78, 78).addBox(4.4F, 1.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 8.0F, -12.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(86, 78).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 4.0F)
				.texOffs(44, 84).addBox(-1.5F, -0.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(48, 84).addBox(0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 3.5F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(102, 78).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -4.0F, -3.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition p7 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(102, 78).addBox(-2.0F, -4.0F, -0.5F, 4.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -4.0F, -3.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(84, 35).addBox(-2.8F, 0.0F, -3.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(46, 70).addBox(-2.5F, 5.5F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(0, 61).addBox(-3.0F, 9.0F, -4.0F, 6.0F, 2.0F, 7.0F)
				.texOffs(0, 70).addBox(-2.8F, -0.5F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.35F))
				.texOffs(54, 49).addBox(-3.5F, 8.0F, -5.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.4F, 13.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 49).addBox(-2.8F, 0.0F, -3.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(46, 70).addBox(-2.5F, 5.5F, -2.5F, 5.0F, 3.0F, 5.0F)
				.texOffs(0, 61).addBox(-3.0F, 9.0F, -4.0F, 6.0F, 2.0F, 7.0F)
				.texOffs(0, 70).addBox(-2.8F, -0.5F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.35F))
				.texOffs(54, 49).addBox(-3.5F, 8.0F, -5.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(3.4F, 13.0F, -7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(34, 20).addBox(-3.0F, -1.0F, -3.5F, 6.0F, 7.0F, 8.0F)
				.texOffs(26, 61).addBox(-2.3F, 5.5F, -1.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(0, 61).addBox(-3.0F, 10.0F, -3.5F, 6.0F, 2.0F, 7.0F)
				.texOffs(52, 35).addBox(-3.5F, -1.8F, -4.0F, 7.0F, 3.0F, 9.0F)
				.texOffs(54, 49).addBox(-3.5F, 9.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.4F, 12.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(62, 20).addBox(-3.0F, -1.0F, -3.5F, 6.0F, 7.0F, 8.0F)
				.texOffs(26, 61).addBox(-2.3F, 5.5F, -1.5F, 5.0F, 4.0F, 5.0F)
				.texOffs(0, 61).addBox(-3.0F, 10.0F, -3.5F, 6.0F, 2.0F, 7.0F)
				.texOffs(52, 35).addBox(-3.5F, -1.8F, -4.0F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.03F))
				.texOffs(54, 49).addBox(-3.5F, 9.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(3.4F, 12.0F, 7.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
