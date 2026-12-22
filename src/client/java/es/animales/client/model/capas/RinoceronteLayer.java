package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class RinoceronteLayer {
	private RinoceronteLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(49, 0).addBox(-6.5F, -7.0F, -11.0F, 13.0F, 13.5F, 11.0F)
				.texOffs(0, 0).addBox(-6.25F, -6.5F, 0.0F, 12.5F, 13.0F, 12.0F)
				.texOffs(24, 39).addBox(-5.0F, -9.0F, -10.0F, 10.0F, 2.5F, 8.0F)
				.texOffs(60, 39).addBox(-5.25F, -5.5F, 11.5F, 10.5F, 9.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(23, 61).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 6.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -5.0F, 13.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(55, 61).addBox(-0.75F, 0.0F, -0.75F, 1.5F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(50, 25).addBox(-4.5F, -4.0F, -1.5F, 9.0F, 9.0F, 3.5F)
				.texOffs(97, 0).addBox(-4.0F, -3.5F, -8.0F, 8.0F, 7.5F, 7.5F)
				.texOffs(0, 39).addBox(-3.25F, -2.0F, -13.0F, 6.5F, 6.0F, 5.5F),
			PartPose.offsetAndRotation(0.0F, 8.0F, -11.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("horn", CubeListBuilder.create()
				.texOffs(27, 61).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.5F, 3.0F)
				.texOffs(39, 61).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(73, 61).addBox(-0.5F, -8.5F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -1.5F, -11.5F, -0.2094F, 0.0F, 0.0F));
		PartDefinition p6 = p4.addOrReplaceChild("horn2", CubeListBuilder.create()
				.texOffs(47, 61).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.5F, 2.0F)
				.texOffs(77, 61).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 2.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, -3.0F, -7.5F, -0.1745F, 0.0F, 0.0F));
		PartDefinition p7 = p4.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(61, 61).addBox(-1.125F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(-3.0F, -3.2F, -1.4F, 0.0F, 0.0F, -0.4189F));
		PartDefinition p8 = p4.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(67, 61).addBox(-1.125F, -2.75F, -0.5F, 2.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(3.0F, -3.2F, -1.4F, 0.0F, 0.0F, 0.4189F));
		PartDefinition p9 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(75, 25).addBox(-2.875F, -3.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(-4.0F, 16.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(84, 39).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(40, 51).addBox(-2.75F, 0.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(99, 25).addBox(-2.875F, -3.0F, -3.0F, 6.0F, 7.0F, 6.0F),
			PartPose.offsetAndRotation(4.0F, 16.0F, -7.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(104, 39).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(63, 51).addBox(-2.75F, 0.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-2.875F, -3.0F, -3.0F, 6.0F, 7.0F, 6.5F),
			PartPose.offsetAndRotation(-3.8F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(0, 51).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(86, 51).addBox(-2.75F, 0.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(25, 25).addBox(-2.875F, -3.0F, -3.0F, 6.0F, 7.0F, 6.5F),
			PartPose.offsetAndRotation(3.8F, 16.0F, 8.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(20, 51).addBox(-2.5F, -1.0F, -2.5F, 5.0F, 4.5F, 5.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 61).addBox(-2.75F, 0.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
