package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AlceLayer {
	private AlceLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-5.5F, -6.5F, -12.0F, 11.0F, 13.0F, 11.0F)
				.texOffs(0, 0).addBox(-5.0F, -5.5F, -1.0F, 10.0F, 11.0F, 13.0F)
				.texOffs(0, 24).addBox(-4.5F, -9.5F, -11.0F, 9.0F, 4.0F, 9.0F)
				.texOffs(88, 47).addBox(-3.0F, -10.5F, -9.0F, 6.0F, 2.0F, 5.0F)
				.texOffs(8, 37).addBox(-4.5F, -7.1F, -10.5F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.03F))
				.texOffs(100, 24).addBox(-5.0F, -5.5F, -12.6F, 10.0F, 9.0F, 1.0F)
				.texOffs(0, 47).addBox(-4.5F, 5.1F, -10.0F, 9.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 2.48F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(92, 55).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 12.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(66, 37).addBox(-3.0F, -4.0F, -1.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(36, 24).addBox(-3.0F, -4.5F, -5.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(58, 24).addBox(-2.5F, -3.5F, -11.0F, 5.0F, 5.0F, 6.0F)
				.texOffs(84, 37).addBox(-3.0F, -3.0F, -13.0F, 6.0F, 6.0F, 3.0F)
				.texOffs(106, 55).addBox(-2.5F, 3.5F, -12.5F, 5.0F, 1.0F, 2.0F)
				.texOffs(0, 37).addBox(-0.5F, 2.5F, -7.0F, 1.0F, 7.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.02F, -12.0F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_antler", CubeListBuilder.create()
				.texOffs(84, 55).addBox(-1.5F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 47).addBox(-9.0F, -1.5F, -1.5F, 9.0F, 1.0F, 7.0F)
				.texOffs(48, 55).addBox(-8.0F, -2.0F, -1.0F, 7.0F, 1.0F, 5.0F)
				.texOffs(120, 55).addBox(-7.0F, -1.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(98, 55).addBox(-9.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(-9.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(-9.0F, -4.0F, 2.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(-9.0F, -4.0F, 4.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(-7.0F, -4.0F, 5.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(64, 47).addBox(-15.0F, -2.5F, -1.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(72, 55).addBox(-15.0F, -7.5F, -1.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(72, 55).addBox(-15.0F, -7.5F, 1.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(72, 55).addBox(-15.0F, -7.5F, 4.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(0, 62).addBox(-7.0F, -1.0F, 0.5F, 7.0F, 1.0F, 1.0F)
				.texOffs(102, 55).addBox(-3.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(76, 55).addBox(-5.0F, -6.0F, 0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(80, 55).addBox(-7.0F, -5.0F, 0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, -4.5F, -2.5F, -0.5236F, 0.0F, -0.2443F));
		PartDefinition p5 = p3.addOrReplaceChild("left_antler", CubeListBuilder.create()
				.texOffs(84, 55).addBox(-0.5F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(32, 47).addBox(0.0F, -1.5F, -1.5F, 9.0F, 1.0F, 7.0F)
				.texOffs(48, 55).addBox(1.0F, -2.0F, -1.0F, 7.0F, 1.0F, 5.0F)
				.texOffs(120, 55).addBox(3.0F, -1.0F, -3.0F, 1.0F, 1.0F, 2.0F)
				.texOffs(98, 55).addBox(8.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(8.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(8.0F, -4.0F, 2.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(8.0F, -4.0F, 4.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(98, 55).addBox(6.0F, -4.0F, 5.0F, 1.0F, 3.0F, 1.0F)
				.texOffs(64, 47).addBox(9.0F, -2.5F, -1.0F, 6.0F, 1.0F, 6.0F)
				.texOffs(72, 55).addBox(14.0F, -7.5F, -1.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(72, 55).addBox(14.0F, -7.5F, 1.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(72, 55).addBox(14.0F, -7.5F, 4.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(0, 62).addBox(0.0F, -1.0F, 0.5F, 7.0F, 1.0F, 1.0F)
				.texOffs(102, 55).addBox(2.0F, -4.0F, 0.5F, 1.0F, 3.0F, 1.0F)
				.texOffs(76, 55).addBox(4.0F, -6.0F, 0.5F, 1.0F, 5.0F, 1.0F)
				.texOffs(80, 55).addBox(6.0F, -5.0F, 0.5F, 1.0F, 4.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, -4.5F, -2.5F, -0.5236F, 0.0F, 0.2443F));
		PartDefinition p6 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(40, 55).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(-3.5F, -4.0F, -1.0F, 0.0F, 0.0F, -1.0472F));
		PartDefinition p7 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(40, 55).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(3.5F, -4.0F, -1.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(80, 24).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(90, 0).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 12.0F, 4.0F)
				.texOffs(0, 55).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(20, 55).addBox(-2.5F, 14.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-3.6F, 7.48F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(80, 24).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(90, 0).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 12.0F, 4.0F)
				.texOffs(0, 55).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(20, 55).addBox(-2.5F, 14.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(3.6F, 7.48F, -8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(80, 24).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(90, 0).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 12.0F, 4.0F)
				.texOffs(42, 37).addBox(-3.0F, -1.8F, -3.0F, 6.0F, 3.0F, 6.0F)
				.texOffs(20, 55).addBox(-2.5F, 14.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-3.4F, 7.48F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(80, 24).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(90, 0).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 12.0F, 4.0F)
				.texOffs(42, 37).addBox(-3.0F, -1.8F, -3.0F, 6.0F, 3.0F, 6.0F)
				.texOffs(20, 55).addBox(-2.5F, 14.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(3.4F, 7.48F, 8.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
