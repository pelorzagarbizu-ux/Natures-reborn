package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class AnacondaLayer {
	private AnacondaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(79, 13).addBox(-3.2645F, -2.8727F, 0.0F, 6.5F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 21.1273F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(25, 26).addBox(-2.9906F, -2.6317F, -5.65F, 6.0F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.241F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(73, 26).addBox(-2.6529F, -2.3345F, -5.65F, 5.5F, 4.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.2972F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-2.244F, -1.9747F, -5.65F, 4.5F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.3599F, -5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(66, 38).addBox(-3.0F, -2.4F, -4.5F, 6.0F, 3.5F, 5.0F)
				.texOffs(0, 48).addBox(-2.125F, -1.5F, -7.5F, 4.0F, 2.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, -0.3F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(42, 38).addBox(-2.5F, -0.1F, -6.5F, 5.0F, 1.5F, 7.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(14, 48).addBox(-0.25F, -0.2F, -2.5F, 0.5F, 0.5F, 2.5F)
				.texOffs(20, 48).addBox(-0.6F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F)
				.texOffs(23, 48).addBox(0.1F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.85F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(27, 13).addBox(-3.477F, -3.0597F, 0.0F, 7.0F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.187F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.6288F, -3.1933F, 0.0F, 7.5F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.1336F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(27, 0).addBox(-3.7198F, -3.2735F, 0.0F, 7.5F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.0801F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(54, 0).addBox(-3.75F, -3.3F, 0.0F, 7.5F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.0265F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(81, 0).addBox(-3.7192F, -3.2729F, 0.0F, 7.5F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0271F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-3.6275F, -3.1922F, 0.0F, 7.5F, 6.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.0807F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(53, 13).addBox(-3.475F, -3.058F, 0.0F, 7.0F, 6.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.1342F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("s8", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-3.2619F, -2.8704F, 0.0F, 6.5F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.1876F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("s9", CubeListBuilder.create()
				.texOffs(49, 26).addBox(-2.9873F, -2.6288F, 0.0F, 6.0F, 5.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.2416F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("s10", CubeListBuilder.create()
				.texOffs(96, 26).addBox(-2.6489F, -2.331F, 0.0F, 5.5F, 4.5F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.2978F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("s11", CubeListBuilder.create()
				.texOffs(21, 38).addBox(-2.2391F, -1.9704F, 0.0F, 4.5F, 4.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.3606F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("s12", CubeListBuilder.create()
				.texOffs(88, 38).addBox(-1.7351F, -1.5269F, 0.0F, 3.5F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.4435F, 5.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("s13", CubeListBuilder.create()
				.texOffs(107, 38).addBox(-1.011F, -0.8897F, 0.0F, 2.0F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 0.6372F, 5.25F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
