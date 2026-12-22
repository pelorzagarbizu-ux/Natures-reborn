package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class JabaliLayer {
	private JabaliLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.5F, -5.0F, -8.0F, 11.0F, 10.0F, 15.0F)
				.texOffs(42, 25).addBox(-6.0F, -7.0F, -8.5F, 12.0F, 5.0F, 8.0F)
				.texOffs(0, 25).addBox(-4.5F, -5.6F, -6.5F, 9.0F, 1.0F, 12.0F)
				.texOffs(84, 38).addBox(-5.0F, -4.0F, -8.6F, 10.0F, 6.0F, 1.0F)
				.texOffs(82, 25).addBox(-4.5F, 3.6F, -6.0F, 9.0F, 1.0F, 11.0F)
				.texOffs(0, 38).addBox(-4.0F, -7.0F, -8.0F, 8.0F, 3.0F, 7.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 13.47F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(52, 0).addBox(0.0F, -3.0F, -5.0F, 0.0F, 3.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(48, 48).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(94, 48).addBox(-1.0F, 4.0F, -0.5F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(78, 0).addBox(-4.5F, -4.5F, -6.0F, 9.0F, 8.0F, 6.0F)
				.texOffs(66, 38).addBox(-2.5F, -0.5F, -10.0F, 5.0F, 4.0F, 4.0F)
				.texOffs(82, 48).addBox(-2.5F, -0.5F, -10.5F, 5.0F, 3.0F, 1.0F)
				.texOffs(10, 48).addBox(-3.0F, -5.0F, -5.5F, 6.0F, 1.0F, 5.0F)
				.texOffs(0, 48).addBox(-4.9F, -0.5F, -5.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(0, 48).addBox(3.9F, -0.5F, -5.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 11.97F, -7.2F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(66, 48).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -4.5F, -2.0F, 0.0F, 0.0F, -0.4363F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(74, 48).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -4.5F, -2.0F, 0.0F, 0.0F, 0.4363F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(52, 48).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(102, 48).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1849F)),
			PartPose.offsetAndRotation(-3.2F, 2.0F, -8.5F, -0.3491F, 0.0F, -0.1745F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(102, 48).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1849F)),
			PartPose.offsetAndRotation(3.2F, 2.0F, -8.5F, -0.3491F, 0.0F, 0.1745F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(32, 48).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(106, 38).addBox(-2.5F, 4.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 17.97F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(32, 48).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.35F))
				.texOffs(106, 38).addBox(-2.5F, 4.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 17.97F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(46, 38).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(106, 38).addBox(-2.5F, 4.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 17.97F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(30, 38).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(46, 38).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(106, 38).addBox(-2.5F, 4.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 17.97F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
