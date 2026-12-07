package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ElefanteLayer {
	private ElefanteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-9.0F, -12.0F, -13.0F, 18.0F, 21.0F, 25.0F)
				.texOffs(24, 46).addBox(-8.0F, -11.0F, 12.0F, 16.0F, 18.0F, 3.0F)
				.texOffs(0, 68).addBox(-7.5F, -13.5F, -11.0F, 15.0F, 2.0F, 12.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(54, 68).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 12.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -8.0F, 15.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(26, 82).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(86, 0).addBox(-6.0F, -8.0F, -9.0F, 12.0F, 13.0F, 9.0F)
				.texOffs(74, 68).addBox(-5.0F, -10.0F, -8.0F, 10.0F, 2.0F, 7.0F)
				.texOffs(0, 82).addBox(-3.0F, 1.0F, -11.0F, 6.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -6.0F, -13.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(58, 68).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, -9.5F, 0.1396F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("trunk2", CubeListBuilder.create()
				.texOffs(108, 68).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("trunk3", CubeListBuilder.create()
				.texOffs(18, 82).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_tusk", CubeListBuilder.create()
				.texOffs(120, 68).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(-3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, 0.1396F));
		PartDefinition p9 = p4.addOrReplaceChild("left_tusk", CubeListBuilder.create()
				.texOffs(120, 68).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F),
			PartPose.offsetAndRotation(3.5F, 3.5F, -9.0F, 0.9599F, 0.0F, -0.1396F));
		PartDefinition p10 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(62, 46).addBox(-12.0F, -2.0F, 0.0F, 12.0F, 15.0F, 1.0F),
			PartPose.offsetAndRotation(-5.5F, -6.0F, -4.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition p11 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(88, 46).addBox(0.0F, -2.0F, 0.0F, 12.0F, 15.0F, 1.0F),
			PartPose.offsetAndRotation(5.5F, -6.0F, -4.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F),
			PartPose.offsetAndRotation(-5.5F, 8.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F),
			PartPose.offsetAndRotation(5.5F, 8.0F, -8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F),
			PartPose.offsetAndRotation(-5.5F, 8.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 46).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 16.0F, 6.0F),
			PartPose.offsetAndRotation(5.5F, 8.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
