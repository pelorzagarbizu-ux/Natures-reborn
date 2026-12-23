package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class OsoHormigueroLayer {
	private OsoHormigueroLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(50, 0).addBox(-3.25F, -3.75F, -7.0F, 6.5F, 8.0F, 7.0F)
				.texOffs(0, 0).addBox(-3.375F, -4.25F, 0.0F, 7.0F, 8.5F, 7.0F)
				.texOffs(94, 0).addBox(-1.0F, -5.0F, -5.5F, 2.0F, 1.0F, 11.0F),
			PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(77, 0).addBox(-1.25F, -1.25F, -0.25F, 2.5F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, 6.75F, -0.2793F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.375F, -1.5F, -0.25F, 3.0F, 7.5F, 8.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 5.75F, -0.1396F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(54, 16).addBox(-2.125F, -2.0F, -4.0F, 4.0F, 4.0F, 5.0F)
				.texOffs(0, 27).addBox(-1.375F, -0.6F, -7.5F, 3.0F, 2.5F, 4.0F)
				.texOffs(70, 27).addBox(-1.0F, -0.1F, -11.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 10.5F, -6.75F, 0.2443F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(93, 27).addBox(-0.625F, -1.25F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(-1.8F, -1.6F, 0.2F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p6 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(97, 27).addBox(-0.625F, -1.25F, -0.5F, 1.0F, 1.5F, 1.0F),
			PartPose.offsetAndRotation(1.8F, -1.6F, 0.2F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p7 = p4.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(82, 27).addBox(-0.25F, 0.0F, -4.5F, 0.5F, 0.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 1.1F, -10.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(28, 16).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(-2.1F, 14.0F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(72, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(14, 27).addBox(-1.45F, 0.0F, -2.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(41, 16).addBox(-1.5F, -2.5F, -1.75F, 3.0F, 6.0F, 3.5F),
			PartPose.offsetAndRotation(2.1F, 14.0F, -4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(84, 16).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.25F, 0.1F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 27).addBox(-1.45F, 0.0F, -2.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.25F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(-1.5F, -2.75F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(-2.0F, 14.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(96, 16).addBox(-1.3F, -1.0F, -1.5F, 2.5F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 27).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(14, 16).addBox(-1.5F, -2.75F, -2.0F, 3.0F, 7.0F, 4.0F),
			PartPose.offsetAndRotation(2.0F, 14.0F, 4.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(107, 16).addBox(-1.3F, -1.0F, -1.5F, 2.5F, 6.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.4F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(56, 27).addBox(-1.375F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
