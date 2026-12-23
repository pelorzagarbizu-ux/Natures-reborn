package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class TapirLayer {
	private TapirLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(39, 0).addBox(-4.75F, -5.0F, -9.0F, 9.5F, 10.0F, 9.0F)
				.texOffs(0, 0).addBox(-5.125F, -5.75F, -0.5F, 10.0F, 11.0F, 9.5F)
				.texOffs(0, 33).addBox(-3.5F, -6.5F, 1.0F, 7.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(115, 33).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, 9.0F, 0.4538F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(76, 0).addBox(-3.125F, -3.75F, -5.5F, 6.0F, 7.0F, 7.0F)
				.texOffs(52, 21).addBox(-2.25F, -1.25F, -9.0F, 4.5F, 4.5F, 4.0F)
				.texOffs(26, 33).addBox(-1.0F, -4.75F, -4.5F, 2.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 9.5F, -8.0F, 0.2269F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(121, 33).addBox(-1.125F, -2.25F, -0.5F, 2.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(-2.6F, -3.3F, -0.4F, 0.0F, 0.0F, -0.3142F));
		PartDefinition p5 = p3.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.125F, -2.25F, -0.5F, 2.0F, 2.5F, 1.0F),
			PartPose.offsetAndRotation(2.6F, -3.3F, -0.4F, 0.0F, 0.0F, 0.3142F));
		PartDefinition p6 = p3.addOrReplaceChild("trunk", CubeListBuilder.create()
				.texOffs(42, 33).addBox(-1.5F, -1.25F, -3.0F, 3.0F, 3.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 0.25F, -8.6F, 0.4189F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(-3.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(69, 21).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(55, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(35, 21).addBox(-2.0F, -3.0F, -2.25F, 4.0F, 6.5F, 4.5F),
			PartPose.offsetAndRotation(3.2F, 16.0F, -6.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(81, 21).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(70, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-2.0F, -3.5F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.3F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(93, 21).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(85, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-2.0F, -3.5F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.3F, 16.0F, 6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(105, 21).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(100, 33).addBox(-1.75F, 0.0F, -2.0F, 3.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
