package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class ArmaduraPlumasLayer {
	private ArmaduraPlumasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("head", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("hat", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = root.addOrReplaceChild("body", CubeListBuilder.create(),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.45F, 6.38F, -2.565F, 5.0F, 6.0F, 5.0F)
				.texOffs(0, 19).addBox(-2.6F, 11.18F, -2.865F, 5.0F, 1.0F, 6.0F)
				.texOffs(0, 26).addBox(-2.6F, 9.18F, -2.715F, 5.0F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("q194", CubeListBuilder.create()
				.texOffs(0, 11).addBox(-2.7F, -1.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 6.38F, 0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("q195", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-2.2F, -0.2F, -1.2F, 4.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.38F, -2.565F, 0.08F, 0.0F, 0.0F));
		PartDefinition p8 = p5.addOrReplaceChild("q196", CubeListBuilder.create()
				.texOffs(24, 32).addBox(-0.55F, -0.8F, -0.9F, 0.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(-2.6F, 7.78F, 0.035F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p5.addOrReplaceChild("q197", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-0.1F, 0.0F, -1.0F, 0.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(-2.7F, 6.98F, 0.435F, 1.5F, -0.32F, 0.0F));
		PartDefinition p10 = p5.addOrReplaceChild("q198", CubeListBuilder.create()
				.texOffs(48, 0).addBox(-0.15F, 0.0F, -1.0F, 0.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(-2.7F, 7.98F, 0.635F, 1.815F, -0.32F, 0.0F));
		PartDefinition p11 = p5.addOrReplaceChild("q199", CubeListBuilder.create()
				.texOffs(46, 11).addBox(-0.2F, 0.0F, -1.0F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(-2.7F, 8.88F, 0.835F, 2.13F, -0.32F, 0.0F));
		PartDefinition p12 = p5.addOrReplaceChild("q200", CubeListBuilder.create()
				.texOffs(44, 19).addBox(-0.25F, 0.0F, -1.0F, 0.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(-2.7F, 9.58F, 1.035F, 2.445F, -0.32F, 0.0F));
		PartDefinition p13 = p5.addOrReplaceChild("q201", CubeListBuilder.create()
				.texOffs(42, 26).addBox(-0.1F, 0.0F, -0.8F, 0.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(-2.95F, 7.38F, 0.235F, 1.65F, -0.4F, 0.0F));
		PartDefinition p14 = p5.addOrReplaceChild("q202", CubeListBuilder.create()
				.texOffs(45, 26).addBox(-0.1F, 0.0F, -0.8F, 0.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(-2.95F, 8.08F, 0.235F, 2.05F, -0.4F, 0.0F));
		PartDefinition p15 = p5.addOrReplaceChild("q203", CubeListBuilder.create()
				.texOffs(34, 32).addBox(-0.1F, 0.0F, -0.8F, 0.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(-2.95F, 8.78F, 0.235F, 2.45F, -0.4F, 0.0F));
		PartDefinition p16 = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
			PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.45F, 6.4F, -2.6F, 5.0F, 6.0F, 5.0F)
				.texOffs(22, 19).addBox(-2.6F, 11.2F, -2.9F, 5.0F, 1.0F, 6.0F)
				.texOffs(21, 26).addBox(-2.6F, 9.2F, -2.75F, 5.0F, 0.5F, 5.5F),
			PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("q204", CubeListBuilder.create()
				.texOffs(23, 11).addBox(-2.7F, -1.0F, -3.0F, 5.5F, 2.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p17.addOrReplaceChild("q205", CubeListBuilder.create()
				.texOffs(12, 32).addBox(-2.2F, -0.2F, -1.2F, 4.5F, 2.0F, 1.5F),
			PartPose.offsetAndRotation(0.0F, 10.4F, -2.6F, 0.08F, 0.0F, 0.0F));
		PartDefinition p20 = p17.addOrReplaceChild("q206", CubeListBuilder.create()
				.texOffs(29, 32).addBox(-0.15F, -0.8F, -0.9F, 0.5F, 2.0F, 2.0F),
			PartPose.offsetAndRotation(2.6F, 7.8F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p21 = p17.addOrReplaceChild("q207", CubeListBuilder.create()
				.texOffs(44, 0).addBox(0.0F, 0.0F, -1.0F, 0.0F, 7.5F, 2.0F),
			PartPose.offsetAndRotation(2.7F, 7.0F, 0.4F, 1.5F, 0.32F, 0.0F));
		PartDefinition p22 = p17.addOrReplaceChild("q208", CubeListBuilder.create()
				.texOffs(52, 0).addBox(0.05F, 0.0F, -1.0F, 0.0F, 6.5F, 2.0F),
			PartPose.offsetAndRotation(2.7F, 8.0F, 0.6F, 1.815F, 0.32F, 0.0F));
		PartDefinition p23 = p17.addOrReplaceChild("q209", CubeListBuilder.create()
				.texOffs(50, 11).addBox(0.1F, 0.0F, -1.0F, 0.0F, 5.5F, 2.0F),
			PartPose.offsetAndRotation(2.7F, 8.9F, 0.8F, 2.13F, 0.32F, 0.0F));
		PartDefinition p24 = p17.addOrReplaceChild("q210", CubeListBuilder.create()
				.texOffs(48, 19).addBox(0.15F, 0.0F, -1.0F, 0.0F, 4.5F, 2.0F),
			PartPose.offsetAndRotation(2.7F, 9.6F, 1.0F, 2.445F, 0.32F, 0.0F));
		PartDefinition p25 = p17.addOrReplaceChild("q211", CubeListBuilder.create()
				.texOffs(48, 26).addBox(0.0F, 0.0F, -0.8F, 0.0F, 3.5F, 1.5F),
			PartPose.offsetAndRotation(2.95F, 7.4F, 0.2F, 1.65F, 0.4F, 0.0F));
		PartDefinition p26 = p17.addOrReplaceChild("q212", CubeListBuilder.create()
				.texOffs(51, 26).addBox(0.0F, 0.0F, -0.8F, 0.0F, 3.0F, 1.5F),
			PartPose.offsetAndRotation(2.95F, 8.1F, 0.2F, 2.05F, 0.4F, 0.0F));
		PartDefinition p27 = p17.addOrReplaceChild("q213", CubeListBuilder.create()
				.texOffs(37, 32).addBox(0.0F, 0.0F, -0.8F, 0.0F, 2.5F, 1.5F),
			PartPose.offsetAndRotation(2.95F, 8.8F, 0.2F, 2.45F, 0.4F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}
}
