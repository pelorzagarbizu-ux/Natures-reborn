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
				.texOffs(0, 0).addBox(-3.25F, -3.25F, -7.0F, 6.5F, 7.0F, 7.0F)
				.texOffs(78, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 5.5F)
				.texOffs(101, 0).addBox(-3.0F, -3.25F, 5.0F, 6.0F, 6.5F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(27, 0).addBox(-4.0F, -4.25F, -9.75F, 8.0F, 8.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(23, 25).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 3.5F, 2.0F)
				.texOffs(0, 14).addBox(-1.5F, 2.5F, -1.5F, 3.0F, 8.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 9.0F, 0.6109F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(53, 0).addBox(-3.5F, -3.5F, -4.5F, 7.0F, 6.0F, 5.5F)
				.texOffs(114, 14).addBox(-4.5F, -0.5F, -3.0F, 1.5F, 3.5F, 3.0F)
				.texOffs(0, 25).addBox(3.0F, -0.5F, -3.0F, 1.5F, 3.5F, 3.0F)
				.texOffs(66, 14).addBox(-1.5F, -0.5F, -9.0F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -9.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(9, 25).addBox(-1.25F, 0.25F, -3.5F, 2.5F, 1.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 1.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(75, 25).addBox(-1.25F, -2.25F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(89, 25).addBox(-0.75F, -3.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -3.2F, -1.5F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p6 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(82, 25).addBox(-1.25F, -2.25F, -0.5F, 2.5F, 2.5F, 1.0F)
				.texOffs(94, 25).addBox(-0.75F, -3.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -3.2F, -1.5F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(-2.0F, 15.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(82, 14).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(31, 25).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(53, 14).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 5.0F, 3.5F),
			PartPose.offsetAndRotation(2.0F, 15.5F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(90, 14).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 25).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(12, 14).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(-1.9F, 15.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(98, 14).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(53, 25).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(26, 14).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(1.9F, 15.5F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(106, 14).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(64, 25).addBox(-1.25F, 0.0F, -1.75F, 2.5F, 1.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
