package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TortugaGiganteLayer {
	private TortugaGiganteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -1.25F, -7.5F, 13.0F, 3.0F, 15.0F)
				.texOffs(56, 0).addBox(-5.875F, -4.75F, -6.5F, 12.0F, 4.0F, 13.0F)
				.texOffs(45, 18).addBox(-4.875F, -7.0F, -5.25F, 10.0F, 2.5F, 10.5F)
				.texOffs(86, 18).addBox(-3.375F, -8.25F, -3.5F, 7.0F, 1.5F, 7.0F)
				.texOffs(0, 18).addBox(-5.0F, 1.5F, -6.25F, 10.0F, 2.0F, 12.5F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 50).addBox(-0.875F, -0.75F, -0.5F, 2.0F, 2.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, 7.0F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 33).addBox(-1.875F, -1.6F, -3.25F, 4.0F, 3.5F, 5.0F)
				.texOffs(116, 42).addBox(-1.55F, -1.4F, -5.75F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 14.75F, -5.25F, -0.2443F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 33).addBox(-2.125F, -2.0F, -3.25F, 4.0F, 4.0F, 4.0F)
				.texOffs(22, 50).addBox(-1.5F, 0.1F, -4.25F, 3.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -5.4F, -0.0349F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(10, 50).addBox(-1.5F, -0.1F, -2.75F, 3.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 1.6F, -0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(34, 33).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-4.1F, 17.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 33).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(48, 42).addBox(-2.125F, 0.0F, -2.5F, 4.0F, 2.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(66, 33).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(4.1F, 17.0F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 33).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(65, 42).addBox(-2.125F, 0.0F, -2.5F, 4.0F, 2.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(98, 33).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(-4.1F, 17.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 42).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(82, 42).addBox(-2.125F, 0.0F, -2.5F, 4.0F, 2.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(16, 42).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(4.1F, 17.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(32, 42).addBox(-1.875F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(99, 42).addBox(-2.125F, 0.0F, -2.5F, 4.0F, 2.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
