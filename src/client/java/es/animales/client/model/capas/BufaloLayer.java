package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class BufaloLayer {
	private BufaloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.5F, -6.0F, -9.0F, 13.0F, 13.0F, 8.0F)
				.texOffs(42, 0).addBox(-6.0F, -5.0F, -1.0F, 12.0F, 12.0F, 8.0F)
				.texOffs(82, 0).addBox(-5.5F, -5.5F, 7.0F, 11.0F, 11.0F, 5.0F, new CubeDeformation(0.05F))
				.texOffs(0, 37).addBox(-5.0F, -7.0F, -9.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.03F))
				.texOffs(0, 59).addBox(-3.5F, -8.0F, -7.0F, 7.0F, 1.0F, 6.0F)
				.texOffs(40, 37).addBox(-4.5F, 6.5F, -3.0F, 9.0F, 2.0F, 9.0F)
				.texOffs(32, 21).addBox(-4.5F, -4.0F, -12.5F, 9.0F, 10.0F, 4.0F)
				.texOffs(0, 49).addBox(-1.0F, 5.5F, -11.0F, 2.0F, 3.0F, 7.0F)
				.texOffs(18, 49).addBox(-4.5F, -7.0F, -8.0F, 9.0F, 2.0F, 7.0F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(76, 37).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.2F))
				.texOffs(90, 59).addBox(-1.0F, 9.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -4.0F, 12.0F, 0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("bird", CubeListBuilder.create()
				.texOffs(62, 59).addBox(-1.5F, -5.0F, -2.0F, 3.0F, 3.0F, 4.0F)
				.texOffs(46, 66).addBox(-1.0F, -4.5F, 2.0F, 2.0F, 1.0F, 2.0F)
				.texOffs(42, 66).addBox(-0.5F, -7.0F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F))
				.texOffs(34, 66).addBox(-1.0F, -8.5F, -3.5F, 2.0F, 2.0F, 2.0F)
				.texOffs(62, 66).addBox(-0.5F, -7.8F, -5.5F, 1.0F, 1.0F, 2.0F)
				.texOffs(68, 66).addBox(-1.2F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F)
				.texOffs(68, 66).addBox(0.2F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(1.5F, -8.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-4.5F, -5.0F, -6.0F, 9.0F, 9.0F, 7.0F)
				.texOffs(106, 37).addBox(-3.5F, -2.5F, -10.0F, 7.0F, 6.0F, 4.0F)
				.texOffs(66, 49).addBox(-4.0F, -0.8F, -12.5F, 8.0F, 5.0F, 3.0F, new CubeDeformation(0.1F))
				.texOffs(88, 49).addBox(-5.5F, -7.0F, -5.5F, 11.0F, 3.0F, 4.0F)
				.texOffs(98, 59).addBox(-3.5F, -6.0F, -5.0F, 7.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -12.0F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(80, 37).addBox(-2.5F, -0.5F, -7.5F, 5.0F, 2.0F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("right_horn", CubeListBuilder.create()
				.texOffs(76, 59).addBox(-4.0F, -1.5F, -1.5F, 4.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-5.0F, -6.0F, -0.5F, 0.0F, 0.0F, -0.1396F));
		PartDefinition p7 = p6.addOrReplaceChild("right_horn_mid", CubeListBuilder.create()
				.texOffs(0, 66).addBox(-3.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-4.0F, 0.3F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p8 = p7.addOrReplaceChild("right_horn_tip", CubeListBuilder.create()
				.texOffs(72, 66).addBox(-2.5F, -0.7F, -0.7F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		PartDefinition p9 = p4.addOrReplaceChild("right_horn_b", CubeListBuilder.create()
				.texOffs(12, 66).addBox(-4.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-4.5F, -5.0F, -2.0F, 0.0F, 0.5236F, 0.6981F));
		PartDefinition p10 = p9.addOrReplaceChild("right_horn_b_tip", CubeListBuilder.create()
				.texOffs(80, 66).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.3491F));
		PartDefinition p11 = p4.addOrReplaceChild("left_horn", CubeListBuilder.create()
				.texOffs(76, 59).addBox(0.0F, -1.5F, -1.5F, 4.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(5.0F, -6.0F, -0.5F, 0.0F, 0.0F, 0.1396F));
		PartDefinition p12 = p11.addOrReplaceChild("left_horn_mid", CubeListBuilder.create()
				.texOffs(0, 66).addBox(-0.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(4.0F, 0.3F, 0.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p13 = p12.addOrReplaceChild("left_horn_tip", CubeListBuilder.create()
				.texOffs(72, 66).addBox(-0.5F, -0.7F, -0.7F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
		PartDefinition p14 = p4.addOrReplaceChild("left_horn_b", CubeListBuilder.create()
				.texOffs(12, 66).addBox(0.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(4.5F, -5.0F, -2.0F, 0.0F, -0.5236F, -0.6981F));
		PartDefinition p15 = p14.addOrReplaceChild("left_horn_b_tip", CubeListBuilder.create()
				.texOffs(80, 66).addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)),
			PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.6981F, -0.3491F));
		PartDefinition p16 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(24, 66).addBox(-4.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F)
				.texOffs(54, 66).addBox(-3.5F, 1.5F, -0.4F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(-4.5F, 0.5F, 0.5F, 0.0F, -0.2094F, -0.4189F));
		PartDefinition p17 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(24, 66).addBox(0.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F)
				.texOffs(54, 66).addBox(0.5F, 1.5F, -0.4F, 3.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(4.5F, 0.5F, 0.5F, 0.0F, 0.2094F, 0.4189F));
		PartDefinition p18 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(84, 21).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.1F))
				.texOffs(46, 59).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(26, 59).addBox(-2.5F, 8.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-4.7F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(84, 21).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.1F))
				.texOffs(46, 59).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F))
				.texOffs(26, 59).addBox(-2.5F, 8.0F, -3.0F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(4.7F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(58, 21).addBox(-3.0F, -3.0F, -3.5F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0.1F))
				.texOffs(50, 49).addBox(-2.0F, 3.5F, -0.8F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F))
				.texOffs(26, 59).addBox(-2.5F, 8.0F, -1.5F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(-4.3F, 14.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(58, 21).addBox(-3.0F, -3.0F, -3.5F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0.1F))
				.texOffs(50, 49).addBox(-2.0F, 3.5F, -0.8F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F))
				.texOffs(26, 59).addBox(-2.5F, 8.0F, -1.5F, 5.0F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(4.3F, 14.0F, 8.5F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
