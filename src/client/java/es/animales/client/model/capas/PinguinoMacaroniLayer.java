package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class PinguinoMacaroniLayer {
	private PinguinoMacaroniLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-2.5F, -4.25F, -2.4F, 5.0F, 2.5F, 5.0F)
				.texOffs(0, 0).addBox(-3.0F, -2.25F, -2.75F, 6.0F, 5.0F, 5.5F)
				.texOffs(20, 11).addBox(-2.75F, 2.4F, -2.5F, 5.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(26, 23).addBox(-1.125F, -0.4F, 0.0F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 2.25F, -0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(43, 0).addBox(-0.65F, 0.0F, 0.0F, 0.5F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(-2.8F, -3.6F, -1.25F, 0.0698F, 0.0F, 0.1396F));
		PartDefinition p4 = p1.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(50, 0).addBox(0.0F, 0.0F, 0.0F, 0.5F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(2.8F, -3.6F, -1.25F, 0.0698F, 0.0F, -0.1396F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(23, 0).addBox(-2.375F, -4.5F, -2.5F, 5.0F, 5.0F, 5.0F)
				.texOffs(38, 19).addBox(-0.875F, -2.0F, -4.5F, 2.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("right_crest", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-1.175F, -0.5F, -0.4F, 2.0F, 1.0F, 3.0F)
				.texOffs(46, 19).addBox(-1.3F, -0.35F, 2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(0, 23).addBox(-1.5F, 0.3F, 1.25F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(-1.5F, -4.1F, -2.4F, -0.1745F, -0.2443F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("left_crest", CubeListBuilder.create()
				.texOffs(10, 19).addBox(-0.575F, -0.5F, -0.4F, 2.0F, 1.0F, 3.0F)
				.texOffs(54, 19).addBox(0.3F, -0.35F, 2.0F, 1.0F, 1.0F, 3.0F)
				.texOffs(7, 23).addBox(0.9F, 0.3F, 1.25F, 0.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(1.5F, -4.1F, -2.4F, -0.1745F, 0.2443F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(34, 23).addBox(-0.7F, -0.1F, -2.0F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.6F, -2.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(20, 19).addBox(-1.05F, -0.5F, -1.2F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(-1.5F, 21.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(14, 23).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(41, 11).addBox(-1.3F, 0.0F, -1.85F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(29, 19).addBox(-1.05F, -0.5F, -1.2F, 2.0F, 1.0F, 2.5F),
			PartPose.offsetAndRotation(1.5F, 21.75F, -0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 23).addBox(-0.8F, -1.0F, -0.75F, 1.5F, 2.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.5F, 0.05F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 11).addBox(-1.3F, 0.0F, -1.85F, 2.5F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
