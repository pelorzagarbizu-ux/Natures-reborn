package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class KoalaLayer {
	private KoalaLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(61, 0).addBox(-4.0F, -5.0F, -5.0F, 8.0F, 8.5F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(31, 0).addBox(-4.5F, -5.0F, -0.5F, 9.0F, 9.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5F, -4.5F, -5.0F, 9.0F, 8.5F, 6.5F)
				.texOffs(98, 15).addBox(-5.1F, 0.0F, -3.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(106, 15).addBox(4.1F, 0.0F, -3.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.03F))
				.texOffs(14, 24).addBox(-1.25F, -1.5F, -6.25F, 2.5F, 4.0F, 2.0F)
				.texOffs(49, 24).addBox(-2.0F, 2.0F, -5.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 10.5F, -5.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("right_ear", CubeListBuilder.create()
				.texOffs(50, 15).addBox(-3.05F, -3.25F, -0.75F, 4.5F, 5.0F, 1.5F),
			PartPose.offsetAndRotation(-4.2F, -3.0F, -1.2F, 0.0F, 0.0F, -0.4887F));
		PartDefinition p4 = p2.addOrReplaceChild("left_ear", CubeListBuilder.create()
				.texOffs(62, 15).addBox(-1.45F, -3.25F, -0.75F, 4.5F, 5.0F, 1.5F),
			PartPose.offsetAndRotation(4.2F, -3.0F, -1.2F, 0.0F, 0.0F, 0.4887F));
		PartDefinition p5 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 15).addBox(-1.5F, -1.5F, -1.75F, 3.0F, 5.5F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(-3.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(26, 15).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p6.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(23, 24).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(13, 15).addBox(-1.5F, -1.5F, -1.75F, 3.0F, 5.5F, 3.5F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(3.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(38, 15).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.5F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(36, 24).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.5F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(87, 0).addBox(-1.75F, -2.0F, -2.25F, 3.5F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(-2.8F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(74, 15).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(114, 15).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(103, 0).addBox(-1.75F, -2.0F, -2.25F, 3.5F, 5.0F, 4.5F),
			PartPose.offsetAndRotation(2.8F, 17.0F, 3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(86, 15).addBox(-1.375F, -1.0F, -1.5F, 3.0F, 4.0F, 3.0F),
			PartPose.offsetAndRotation(0.0F, 3.0F, 0.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(0, 24).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 32);
	}
}
