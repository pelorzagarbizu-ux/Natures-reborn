package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CebraLayer {
	private CebraLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -9.0F, 9.0F, 10.0F, 9.5F)
				.texOffs(37, 0).addBox(-4.75F, -4.75F, 0.5F, 9.5F, 10.0F, 9.0F),
			PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(38, 34).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -4.5F, 9.5F, 0.4887F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(30, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-2.25F, -10.0F, -2.5F, 4.5F, 12.0F, 5.5F)
				.texOffs(101, 0).addBox(-2.5F, -5.0F, -3.0F, 5.0F, 8.0F, 6.5F),
			PartPose.offsetAndRotation(0.0F, 7.0F, -7.0F, 0.6632F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("mane", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-0.5F, -12.5F, 2.5F, 1.0F, 13.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-3.25F, -4.5F, -4.0F, 6.5F, 7.0F, 6.5F)
				.texOffs(92, 20).addBox(-2.25F, -1.5F, -9.5F, 4.5F, 4.0F, 6.0F)
				.texOffs(42, 34).addBox(-0.5F, -6.0F, -2.0F, 1.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -9.3F, -0.3F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(100, 34).addBox(-1.25F, -3.5F, -0.5F, 2.5F, 4.0F, 1.0F)
				.texOffs(114, 34).addBox(-0.75F, -4.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(-2.2F, -4.1F, 0.5F, 0.0F, 0.1396F, -0.2443F));
		PartDefinition p8 = p6.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(107, 34).addBox(-1.25F, -3.5F, -0.5F, 2.5F, 4.0F, 1.0F)
				.texOffs(119, 34).addBox(-0.75F, -4.25F, -0.5F, 1.5F, 1.0F, 1.0F),
			PartPose.offsetAndRotation(2.2F, -4.1F, 0.5F, 0.0F, -0.1396F, 0.2443F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(62, 20).addBox(-1.75F, -2.0F, -1.75F, 3.5F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(-2.9F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(113, 20).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(52, 34).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(77, 20).addBox(-1.75F, -2.0F, -1.75F, 3.5F, 7.5F, 4.0F),
			PartPose.offsetAndRotation(2.9F, 11.0F, -6.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 34).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(64, 34).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(26, 20).addBox(-1.875F, -3.0F, -2.5F, 4.0F, 8.5F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-2.9F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(10, 34).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(76, 34).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(44, 20).addBox(-1.875F, -3.0F, -2.5F, 4.0F, 8.5F, 5.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(2.9F, 11.0F, 7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 34).addBox(-1.25F, -1.0F, -1.25F, 2.5F, 7.0F, 2.5F),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(88, 34).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
