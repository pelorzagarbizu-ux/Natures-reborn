package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CocodriloLayer {
	private CocodriloLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-3.625F, -2.0F, -7.0F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.03F))
				.texOffs(0, 0).addBox(-4.125F, -2.5F, -2.5F, 8.0F, 5.5F, 6.0F)
				.texOffs(52, 0).addBox(-3.625F, -2.0F, 3.0F, 7.0F, 5.0F, 4.5F, new CubeDeformation(0.03F))
				.texOffs(47, 27).addBox(-2.625F, -3.3F, -5.75F, 1.0F, 1.5F, 1.5F)
				.texOffs(52, 27).addBox(-2.625F, -3.3F, -3.55F, 1.0F, 1.5F, 1.5F)
				.texOffs(57, 27).addBox(-2.625F, -3.3F, -1.35F, 1.0F, 1.5F, 1.5F)
				.texOffs(62, 27).addBox(-2.625F, -3.3F, 0.85F, 1.0F, 1.5F, 1.5F)
				.texOffs(67, 27).addBox(-2.625F, -3.3F, 3.05F, 1.0F, 1.5F, 1.5F)
				.texOffs(72, 27).addBox(-2.625F, -3.3F, 5.25F, 1.0F, 1.5F, 1.5F)
				.texOffs(77, 27).addBox(1.875F, -3.3F, -5.75F, 1.0F, 1.5F, 1.5F)
				.texOffs(82, 27).addBox(1.875F, -3.3F, -3.55F, 1.0F, 1.5F, 1.5F)
				.texOffs(87, 27).addBox(1.875F, -3.3F, -1.35F, 1.0F, 1.5F, 1.5F)
				.texOffs(92, 27).addBox(1.875F, -3.3F, 0.85F, 1.0F, 1.5F, 1.5F)
				.texOffs(97, 27).addBox(1.875F, -3.3F, 3.05F, 1.0F, 1.5F, 1.5F)
				.texOffs(102, 27).addBox(1.875F, -3.3F, 5.25F, 1.0F, 1.5F, 1.5F)
				.texOffs(107, 27).addBox(-0.375F, -3.0F, -4.7F, 1.0F, 1.0F, 1.5F)
				.texOffs(112, 27).addBox(-0.375F, -3.2F, -2.5F, 1.0F, 1.0F, 1.5F, new CubeDeformation(0.03F))
				.texOffs(117, 27).addBox(-0.375F, -3.2F, -0.3F, 1.0F, 1.0F, 1.5F)
				.texOffs(122, 27).addBox(-0.375F, -3.2F, 1.9F, 1.0F, 1.0F, 1.5F)
				.texOffs(0, 31).addBox(-0.375F, -3.0F, 4.1F, 1.0F, 1.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(75, 0).addBox(-2.5F, -1.6F, -0.5F, 5.0F, 4.0F, 6.0F)
				.texOffs(5, 31).addBox(-1.875F, -2.5F, 0.2F, 1.0F, 1.5F, 1.5F)
				.texOffs(10, 31).addBox(-1.875F, -2.5F, 2.4F, 1.0F, 1.5F, 1.5F)
				.texOffs(15, 31).addBox(-1.875F, -2.5F, 4.6F, 1.0F, 1.5F, 1.5F)
				.texOffs(20, 31).addBox(1.125F, -2.5F, 0.2F, 1.0F, 1.5F, 1.5F)
				.texOffs(25, 31).addBox(1.125F, -2.5F, 2.4F, 1.0F, 1.5F, 1.5F)
				.texOffs(30, 31).addBox(1.125F, -2.5F, 4.6F, 1.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, -0.0524F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("tail_mid", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.7F, -1.4F, -0.25F, 3.5F, 3.0F, 6.0F)
				.texOffs(35, 31).addBox(-1.125F, -2.4F, 0.3F, 1.0F, 1.5F, 1.5F)
				.texOffs(40, 31).addBox(-1.125F, -2.4F, 2.5F, 1.0F, 1.5F, 1.5F)
				.texOffs(45, 31).addBox(-1.125F, -2.4F, 4.7F, 1.0F, 1.5F, 1.5F)
				.texOffs(50, 31).addBox(0.375F, -2.4F, 0.3F, 1.0F, 1.5F, 1.5F)
				.texOffs(55, 31).addBox(0.375F, -2.4F, 2.5F, 1.0F, 1.5F, 1.5F)
				.texOffs(60, 31).addBox(0.375F, -2.4F, 4.7F, 1.0F, 1.5F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.2F, 5.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
				.texOffs(19, 12).addBox(-0.875F, -1.2F, -0.25F, 2.0F, 2.5F, 6.0F)
				.texOffs(24, 27).addBox(-0.375F, -2.5F, 0.3F, 1.0F, 2.0F, 1.5F)
				.texOffs(29, 27).addBox(-0.375F, -2.5F, 2.5F, 1.0F, 2.0F, 1.5F)
				.texOffs(34, 27).addBox(-0.375F, -2.5F, 4.7F, 1.0F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 0.1F, 5.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(35, 12).addBox(-2.875F, -1.5F, -4.0F, 6.0F, 3.0F, 4.5F)
				.texOffs(88, 12).addBox(-2.125F, -0.75F, -8.0F, 4.0F, 2.0F, 4.0F)
				.texOffs(104, 12).addBox(-1.7F, -0.5F, -11.0F, 3.5F, 2.0F, 3.5F)
				.texOffs(39, 27).addBox(-1.125F, -1.0F, -11.1F, 2.0F, 1.0F, 2.0F)
				.texOffs(113, 21).addBox(-2.7F, -2.75F, -3.6F, 2.0F, 2.0F, 2.0F)
				.texOffs(0, 27).addBox(0.8F, -2.75F, -3.6F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 19.75F, -6.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(97, 0).addBox(-2.0F, -0.1F, -6.75F, 4.0F, 1.5F, 7.0F)
				.texOffs(56, 21).addBox(-1.55F, 0.0F, -10.0F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.5F, -0.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-3.0975F, -1.155F, -1.26F, 4.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(-3.0F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p7.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(8, 27).addBox(-2.65F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(69, 21).addBox(-3.25F, -0.15F, -2.505F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(14, 21).addBox(-1.3375F, -1.155F, -1.26F, 4.5F, 3.0F, 2.5F),
			PartPose.offsetAndRotation(3.0F, 20.5F, -4.25F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(16, 27).addBox(0.55F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, 0.055F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(82, 21).addBox(0.25F, -0.15F, -2.505F, 3.0F, 1.0F, 3.5F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(56, 12).addBox(-3.3F, -1.32F, -1.44F, 5.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(-3.0F, 20.5F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(95, 21).addBox(-2.8F, -1.0F, -1.0F, 2.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, -0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(28, 21).addBox(-3.375F, -0.15F, -2.52F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(72, 12).addBox(-1.54F, -1.32F, -1.44F, 5.0F, 3.5F, 3.0F),
			PartPose.offsetAndRotation(3.0F, 20.5F, 4.75F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("shin", CubeListBuilder.create()
				.texOffs(104, 21).addBox(0.4F, -1.0F, -1.0F, 2.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, 1.55F, -0.08F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 21).addBox(0.125F, -0.15F, -2.52F, 3.0F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
