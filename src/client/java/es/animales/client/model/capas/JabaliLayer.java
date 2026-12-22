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
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -8.0F, 9.0F, 9.0F, 15.0F)
				.texOffs(0, 24).addBox(-5.0F, -6.5F, -8.5F, 10.0F, 5.0F, 8.0F)
				.texOffs(74, 0).addBox(-3.5F, -5.1F, -6.5F, 7.0F, 1.0F, 12.0F)
				.texOffs(0, 37).addBox(-4.0F, -3.5F, -8.6F, 8.0F, 6.0F, 1.0F)
				.texOffs(62, 24).addBox(-3.5F, 4.1F, -6.0F, 7.0F, 1.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 13.48F, 1.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(48, 0).addBox(0.0F, -3.0F, -5.0F, 0.0F, 3.0F, 13.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(82, 37).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(0, 44).addBox(-1.0F, 4.0F, -0.5F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -2.5F, 7.0F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(36, 24).addBox(-3.5F, -3.5F, -6.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(110, 24).addBox(-2.0F, -0.5F, -10.0F, 4.0F, 4.0F, 4.0F)
				.texOffs(112, 37).addBox(-2.0F, -0.5F, -10.5F, 4.0F, 3.0F, 1.0F)
				.texOffs(44, 37).addBox(-3.0F, -4.0F, -5.5F, 6.0F, 1.0F, 5.0F)
				.texOffs(34, 37).addBox(-3.9F, -0.5F, -5.0F, 1.0F, 3.0F, 4.0F)
				.texOffs(34, 37).addBox(2.9F, -0.5F, -5.0F, 1.0F, 3.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 11.98F, -7.2F, 0.2094F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(8, 44).addBox(-1.0F, -3.0F, 0.0F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.5F, -3.5F, -2.0F, 0.0F, 0.0F, -0.4363F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(14, 44).addBox(-1.0F, -3.0F, 0.0F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.5F, -3.5F, -2.0F, 0.0F, 0.0F, 0.4363F));
		PartDefinition p7 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(86, 37).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, 2.0F, -8.5F, -0.3491F, 0.0F, -0.1745F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(20, 44).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, 2.0F, -8.5F, -0.3491F, 0.0F, 0.1745F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(98, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(100, 37).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F))
				.texOffs(66, 37).addBox(-2.0F, 4.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.6F, 17.98F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(98, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(100, 37).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.35F))
				.texOffs(66, 37).addBox(-2.0F, 4.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.6F, 17.98F, -4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(98, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(18, 37).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(66, 37).addBox(-2.0F, 4.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(-2.6F, 17.98F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(98, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F)
				.texOffs(18, 37).addBox(-2.0F, -0.8F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(66, 37).addBox(-2.0F, 4.0F, -2.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.02F)),
			PartPose.offsetAndRotation(2.6F, 17.98F, 5.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
