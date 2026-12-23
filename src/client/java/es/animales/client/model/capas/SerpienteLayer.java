package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class SerpienteLayer {
	private SerpienteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0482F, -1.6795F, 0.0F, 4.0F, 3.5F, 4.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 22.3205F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(17, 0).addBox(-1.9749F, -1.6194F, -3.9F, 4.0F, 3.0F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0601F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(17, 16).addBox(-1.8711F, -1.5343F, -3.9F, 3.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0851F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(33, 16).addBox(-1.7377F, -1.4249F, -3.9F, 3.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.1094F, -3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(13, 32).addBox(-2.375F, -1.6F, -3.5F, 5.0F, 2.0F, 4.0F)
				.texOffs(30, 39).addBox(-2.225F, -2.0F, -3.9F, 1.0F, 0.5F, 2.0F)
				.texOffs(36, 39).addBox(0.975F, -2.0F, -3.9F, 1.0F, 0.5F, 2.0F)
				.texOffs(13, 39).addBox(-1.45F, -1.0F, -5.4F, 3.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.4F, -3.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(31, 32).addBox(-1.75F, -0.05F, -4.6F, 3.5F, 1.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.6F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(42, 39).addBox(-0.25F, -0.2F, -2.5F, 0.5F, 0.5F, 2.5F)
				.texOffs(58, 39).addBox(-0.6F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F)
				.texOffs(61, 39).addBox(0.1F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.55F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-2.0899F, -1.7137F, 0.0F, 4.0F, 3.5F, 4.5F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, -0.0342F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-2.0993F, -1.7214F, 0.0F, 4.0F, 3.5F, 4.5F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, -0.0077F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(17, 8).addBox(-2.0761F, -1.7024F, 0.0F, 4.0F, 3.5F, 4.5F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 0.019F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(34, 8).addBox(-2.0207F, -1.657F, 0.0F, 4.0F, 3.5F, 4.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0454F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.9343F, -1.5861F, 0.0F, 4.0F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0709F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.8178F, -1.4906F, 0.0F, 3.5F, 3.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0955F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(16, 24).addBox(-1.6717F, -1.3708F, 0.0F, 3.5F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.1198F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("s8", CubeListBuilder.create()
				.texOffs(32, 24).addBox(-1.4631F, -1.1997F, 0.0F, 3.0F, 2.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.1711F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("s9", CubeListBuilder.create()
				.texOffs(47, 24).addBox(-1.1781F, -0.9661F, 0.0F, 2.5F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.2336F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("s10", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-1.0844F, -0.8892F, 0.0F, 2.0F, 2.0F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0769F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("s11", CubeListBuilder.create()
				.texOffs(48, 32).addBox(-0.9906F, -0.8123F, 0.0F, 2.0F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0769F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("s12", CubeListBuilder.create()
				.texOffs(0, 39).addBox(-0.8969F, -0.7354F, 0.0F, 2.0F, 1.5F, 4.5F),
			PartPose.offsetAndRotation(0.0F, 0.0769F, 3.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("rattle", CubeListBuilder.create()
				.texOffs(23, 39).addBox(-0.875F, -0.75F, 0.0F, 2.0F, 1.5F, 1.5F)
				.texOffs(48, 39).addBox(-0.7F, -0.6F, 1.4F, 1.5F, 1.0F, 1.5F)
				.texOffs(54, 39).addBox(-0.5F, -0.5F, 2.75F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, 3.4F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
