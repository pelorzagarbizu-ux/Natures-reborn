package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CobraLayer {
	private CobraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.8023F, -1.5319F, 0.0F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, 22.4681F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(17, 0).addBox(-1.7465F, -1.4845F, -4.4F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0475F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-1.6699F, -1.4194F, -4.4F, 3.5F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0651F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(34, 8).addBox(-1.5731F, -1.3371F, -4.4F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0823F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(97, 8).addBox(-2.375F, -2.0F, -3.6F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 23).addBox(-1.375F, -0.8F, -5.4F, 3.0F, 1.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, -3.9F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(42, 16).addBox(-1.7F, -0.05F, -4.6F, 3.5F, 1.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.75F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(10, 23).addBox(-0.25F, -0.2F, -2.5F, 0.5F, 0.5F, 2.5F)
				.texOffs(16, 23).addBox(-0.6F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F)
				.texOffs(19, 23).addBox(0.1F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.65F, -4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p4.addOrReplaceChild("right_hood3", CubeListBuilder.create()
				.texOffs(59, 16).addBox(-3.3F, -0.35F, -3.6F, 3.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(-1.3F, -1.1F, 0.0F, 0.0F, 0.0F, -1.4661F));
		PartDefinition p9 = p4.addOrReplaceChild("left_hood3", CubeListBuilder.create()
				.texOffs(75, 16).addBox(0.0F, -0.35F, -3.6F, 3.5F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(1.3F, -1.1F, 0.0F, 0.0F, 0.0F, 1.4661F));
		PartDefinition p10 = p3.addOrReplaceChild("right_hood2", CubeListBuilder.create()
				.texOffs(91, 16).addBox(-2.75F, -0.35F, -4.2F, 3.0F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(-1.3F, -1.1F, 0.0F, 0.0F, 0.0F, -1.4661F));
		PartDefinition p11 = p3.addOrReplaceChild("left_hood2", CubeListBuilder.create()
				.texOffs(106, 16).addBox(0.0F, -0.35F, -4.2F, 3.0F, 0.5F, 4.5F),
			PartPose.offsetAndRotation(1.3F, -1.1F, 0.0F, 0.0F, 0.0F, 1.4661F));
		PartDefinition p12 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(51, 0).addBox(-1.8369F, -1.5613F, 0.0F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.12F)),
			PartPose.offsetAndRotation(0.0F, -0.0294F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-1.8499F, -1.5724F, 0.0F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.09F)),
			PartPose.offsetAndRotation(0.0F, -0.0111F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(85, 0).addBox(-1.8412F, -1.565F, 0.0F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0074F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-1.8109F, -1.5393F, 0.0F, 3.5F, 3.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0257F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(0, 8).addBox(-1.7593F, -1.4954F, 0.0F, 3.5F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0439F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(17, 8).addBox(-1.6868F, -1.4338F, 0.0F, 3.5F, 3.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0616F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(50, 8).addBox(-1.594F, -1.3549F, 0.0F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0789F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("s8", CubeListBuilder.create()
				.texOffs(66, 8).addBox(-1.4814F, -1.2592F, 0.0F, 3.0F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.0957F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("s9", CubeListBuilder.create()
				.texOffs(82, 8).addBox(-1.3492F, -1.1468F, 0.0F, 2.5F, 2.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.1124F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p20.addOrReplaceChild("s10", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.1964F, -1.017F, 0.0F, 2.5F, 2.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.1298F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p22 = p21.addOrReplaceChild("s11", CubeListBuilder.create()
				.texOffs(15, 16).addBox(-1.019F, -0.8661F, 0.0F, 2.0F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.1508F, 4.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p23 = p22.addOrReplaceChild("s12", CubeListBuilder.create()
				.texOffs(29, 16).addBox(-0.7897F, -0.6712F, 0.0F, 1.5F, 1.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 0.1949F, 4.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
