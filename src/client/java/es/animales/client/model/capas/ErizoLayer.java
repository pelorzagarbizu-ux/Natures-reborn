package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ErizoLayer {
	private ErizoLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-3.125F, -0.75F, -4.0F, 6.0F, 4.0F, 8.0F)
				.texOffs(30, 0).addBox(-3.875F, -3.75F, -3.5F, 8.0F, 5.0F, 8.5F)
				.texOffs(56, 15).addBox(-3.0F, -4.75F, -2.25F, 6.0F, 1.5F, 6.0F)
				.texOffs(96, 15).addBox(-2.875F, -2.75F, 4.5F, 6.0F, 4.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 18.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("quills0", CubeListBuilder.create()
				.texOffs(62, 27).addBox(-3.5F, -1.75F, -0.25F, 7.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.6F, -3.4F, 0.3142F, 0.0F, 0.0F));
		PartDefinition p3 = p1.addOrReplaceChild("quills1", CubeListBuilder.create()
				.texOffs(77, 27).addBox(-3.0F, -1.75F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -4.6F, -1.8F, -0.384F, 0.0F, 0.0F));
		PartDefinition p4 = p1.addOrReplaceChild("quills2", CubeListBuilder.create()
				.texOffs(90, 27).addBox(-3.0F, -1.75F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -4.7F, 0.4F, -0.5934F, 0.0F, 0.0F));
		PartDefinition p5 = p1.addOrReplaceChild("quills3", CubeListBuilder.create()
				.texOffs(103, 27).addBox(-3.0F, -1.75F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 2.6F, -0.8029F, 0.0F, 0.0F));
		PartDefinition p6 = p1.addOrReplaceChild("quills4", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-3.0F, -1.75F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -3.5F, 4.8F, -1.0821F, 0.0F, 0.0F));
		PartDefinition p7 = p1.addOrReplaceChild("quills5", CubeListBuilder.create()
				.texOffs(39, 34).addBox(-2.75F, -1.75F, -0.25F, 5.5F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, -1.6F, 5.9F, -1.3963F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(80, 15).addBox(-2.375F, -2.5F, -2.4F, 5.0F, 4.0F, 3.0F)
				.texOffs(111, 15).addBox(-2.625F, -3.1F, -0.9F, 5.0F, 2.5F, 2.0F)
				.texOffs(0, 27).addBox(-1.25F, -0.75F, -4.1F, 2.5F, 2.0F, 2.0F)
				.texOffs(86, 34).addBox(-0.8F, -0.6F, -5.4F, 1.5F, 1.5F, 1.5F)
				.texOffs(92, 34).addBox(-0.625F, -1.1F, -6.0F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 19.25F, -3.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(96, 34).addBox(-0.8F, -1.4F, -0.35F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(-2.0F, -2.1F, -1.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition p10 = p8.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(100, 34).addBox(-0.8F, -1.4F, -0.35F, 1.5F, 1.5F, 0.5F),
			PartPose.offsetAndRotation(2.0F, -2.1F, -1.0F, 0.0F, 0.0F, 0.5236F));
		PartDefinition p11 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(9, 27).addBox(-0.75F, 0.0F, -2.75F, 1.5F, 0.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 0.9F, -2.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("ball", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.75F, -3.75F, -3.75F, 7.5F, 7.5F, 7.5F)
				.texOffs(91, 0).addBox(-2.75F, -4.25F, -2.75F, 5.5F, 8.5F, 5.5F)
				.texOffs(63, 0).addBox(-2.75F, -2.75F, -4.25F, 5.5F, 5.5F, 8.5F, new CubeDeformation(0.03F))
				.texOffs(28, 15).addBox(-4.25F, -2.75F, -2.75F, 8.5F, 5.5F, 5.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 19.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("quillsb0", CubeListBuilder.create()
				.texOffs(13, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.618F, 0.0F, 0.0F));
		PartDefinition p14 = p12.addOrReplaceChild("quillsb1", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0944F, 0.0F, 0.0F));
		PartDefinition p15 = p12.addOrReplaceChild("quillsb2", CubeListBuilder.create()
				.texOffs(39, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
		PartDefinition p16 = p12.addOrReplaceChild("quillsb3", CubeListBuilder.create()
				.texOffs(52, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.0472F, 0.0F, 0.0F));
		PartDefinition p17 = p12.addOrReplaceChild("quillsb4", CubeListBuilder.create()
				.texOffs(65, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F));
		PartDefinition p18 = p12.addOrReplaceChild("quillsb5", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p12.addOrReplaceChild("quillsb6", CubeListBuilder.create()
				.texOffs(91, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5236F, 0.0F, 0.0F));
		PartDefinition p20 = p12.addOrReplaceChild("quillsb7", CubeListBuilder.create()
				.texOffs(104, 31).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.0472F, 0.0F, 0.0F));
		PartDefinition p21 = p12.addOrReplaceChild("quillsb8", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition p22 = p12.addOrReplaceChild("quillsb9", CubeListBuilder.create()
				.texOffs(13, 34).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.0944F, 0.0F, 0.0F));
		PartDefinition p23 = p12.addOrReplaceChild("quillsb10", CubeListBuilder.create()
				.texOffs(26, 34).addBox(-3.0F, -5.9F, -0.25F, 6.0F, 2.0F, 0.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.618F, 0.0F, 0.0F));
		PartDefinition p24 = p12.addOrReplaceChild("snout", CubeListBuilder.create()
				.texOffs(51, 34).addBox(-0.875F, -0.75F, -0.9F, 2.0F, 1.5F, 1.5F)
				.texOffs(104, 34).addBox(-0.625F, -1.0F, -1.5F, 1.0F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.25F, -4.0F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p25 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(34, 27).addBox(-0.8F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-1.9F, 20.75F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p26 = p25.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(46, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p27 = p26.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(58, 34).addBox(-0.75F, 0.0F, -1.25F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p28 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(40, 27).addBox(-0.8F, -0.75F, -0.75F, 1.5F, 2.0F, 1.5F, new CubeDeformation(0.06F)),
			PartPose.offsetAndRotation(1.9F, 20.75F, -2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p29 = p28.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(50, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p30 = p29.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(65, 34).addBox(-0.75F, 0.0F, -1.25F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p31 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(18, 27).addBox(-0.875F, -0.75F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.1F, 20.75F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p32 = p31.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(54, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p33 = p32.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(72, 34).addBox(-0.75F, 0.0F, -1.25F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p34 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(26, 27).addBox(-0.875F, -0.75F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.1F, 20.75F, 2.6F, 0.0F, 0.0F, 0.0F));
		PartDefinition p35 = p34.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(58, 27).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p36 = p35.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(79, 34).addBox(-0.75F, 0.0F, -1.25F, 1.5F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
