package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OrangutanLayer {
	private OrangutanLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.5F, -11.0F, -3.5F, 11.0F, 11.0F, 7.0F)
				.texOffs(100, 30).addBox(-4.5F, -6.5F, -4.5F, 9.0F, 6.0F, 1.0F)
				.texOffs(68, 30).addBox(-5.0F, -11.8F, -3.0F, 10.0F, 1.0F, 6.0F)
				.texOffs(76, 18).addBox(-6.0F, -10.0F, -3.0F, 1.0F, 5.0F, 5.0F)
				.texOffs(76, 18).addBox(5.0F, -10.0F, -3.0F, 1.0F, 5.0F, 5.0F)
				.texOffs(0, 30).addBox(-6.0F, -6.0F, -4.0F, 12.0F, 7.0F, 1.0F)
				.texOffs(20, 18).addBox(-6.0F, -7.0F, 3.0F, 12.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 18.5F, 0.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-4.0F, -7.5F, -2.5F, 8.0F, 8.0F, 5.0F)
				.texOffs(52, 38).addBox(-2.5F, -3.5F, -4.5F, 5.0F, 3.0F, 2.0F)
				.texOffs(60, 30).addBox(-6.0F, -6.5F, -3.5F, 2.0F, 6.0F, 2.0F)
				.texOffs(60, 30).addBox(4.0F, -6.5F, -3.5F, 2.0F, 6.0F, 2.0F)
				.texOffs(88, 18).addBox(-4.0F, -8.6F, -3.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(0.03F))
				.texOffs(66, 38).addBox(-2.5F, -0.8F, -4.4F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(26, 30).addBox(-3.8F, -6.5F, 1.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 8.2F, -2.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(86, 38).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-4.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(86, 38).addBox(0.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(4.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 7.0F, 5.0F)
				.texOffs(46, 18).addBox(-2.0F, 5.5F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 38).addBox(-2.5F, 11.0F, -2.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(78, 38).addBox(-2.0F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(78, 38).addBox(-0.5F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(78, 38).addBox(1.0F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(82, 38).addBox(-2.5F, 12.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(62, 18).addBox(-3.0F, 2.0F, -3.0F, 6.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(-7.4F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("umbrella", CubeListBuilder.create()
				.texOffs(62, 0).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 0.0F, 12.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 7.0F, 5.0F)
				.texOffs(46, 18).addBox(-2.0F, 5.5F, -2.0F, 4.0F, 6.0F, 4.0F)
				.texOffs(0, 38).addBox(-2.5F, 11.0F, -2.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(78, 38).addBox(-2.0F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(78, 38).addBox(-0.5F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(78, 38).addBox(1.0F, 13.0F, -2.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(82, 38).addBox(1.5F, 12.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.06F))
				.texOffs(62, 18).addBox(-3.0F, 2.0F, -3.0F, 6.0F, 9.0F, 1.0F),
			PartPose.offsetAndRotation(7.4F, 9.0F, -1.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(44, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(36, 38).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(18, 38).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(-3.4F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(44, 30).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(36, 38).addBox(-2.0F, 3.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(18, 38).addBox(-2.0F, 5.0F, -3.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(3.4F, 18.0F, 1.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
