package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class LeonLayer {
	private LeonLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-5.0F, -4.5F, -10.0F, 10.0F, 10.0F, 9.0F)
				.texOffs(76, 0).addBox(-4.0F, -3.5F, -1.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(0, 20).addBox(-4.5F, -4.0F, 6.0F, 9.0F, 9.0F, 6.0F)
				.texOffs(96, 35).addBox(-3.5F, -5.2F, -9.0F, 7.0F, 1.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("mane_body", CubeListBuilder.create()
				.texOffs(30, 20).addBox(-5.5F, -6.0F, -11.0F, 11.0F, 7.0F, 6.0F, new CubeDeformation(0.1F))
				.texOffs(50, 35).addBox(-4.0F, 2.0F, -11.5F, 8.0F, 6.0F, 4.0F)
				.texOffs(74, 35).addBox(-2.0F, -6.8F, -8.0F, 4.0F, 2.0F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 11.5F, -0.9599F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(112, 46).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 3.0F)
				.texOffs(74, 54).addBox(-1.0F, -1.0F, 3.0F, 2.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(64, 20).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 7.0F, 6.0F)
				.texOffs(80, 46).addBox(-2.5F, -0.5F, -8.0F, 5.0F, 3.0F, 3.0F)
				.texOffs(44, 54).addBox(-1.5F, -1.5F, -7.5F, 3.0F, 1.0F, 3.0F)
				.texOffs(64, 54).addBox(-3.5F, -4.6F, -5.3F, 3.0F, 1.0F, 2.0F)
				.texOffs(64, 54).addBox(0.5F, -4.6F, -5.3F, 3.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -10.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(96, 46).addBox(-2.0F, 0.0F, -3.6F, 4.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(56, 54).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -4.0F, -2.5F, 0.0F, 0.0F, -0.2094F));
		PartDefinition p8 = p5.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(56, 54).addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -4.0F, -2.5F, 0.0F, 0.0F, 0.2094F));
		PartDefinition p9 = p5.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -7.0F, -2.0F, 13.0F, 14.0F, 6.0F)
				.texOffs(18, 54).addBox(-5.5F, -6.2F, -3.6F, 11.0F, 2.0F, 2.0F)
				.texOffs(42, 35).addBox(-6.0F, -4.5F, -3.6F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(42, 35).addBox(4.0F, -4.5F, -3.6F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.03F))
				.texOffs(0, 46).addBox(-5.0F, 3.5F, -3.8F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.03F))
				.texOffs(0, 54).addBox(-3.0F, 7.5F, -2.5F, 6.0F, 2.0F, 3.0F)
				.texOffs(60, 46).addBox(-3.0F, -8.4F, -1.5F, 6.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(92, 20).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(28, 46).addBox(-2.5F, 7.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.5F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(92, 20).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(28, 46).addBox(-2.5F, 7.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.5F, 15.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(22, 35).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(48, 46).addBox(-1.5F, 4.5F, -0.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(28, 46).addBox(-2.5F, 8.0F, -2.3F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-3.5F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(22, 35).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 6.0F, 5.0F)
				.texOffs(48, 46).addBox(-1.5F, 4.5F, -0.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(28, 46).addBox(-2.5F, 8.0F, -2.3F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(3.5F, 14.0F, 9.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
