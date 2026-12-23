package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class CulebraCuevasLayer {
	private CulebraCuevasLayer() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p1 = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.4009F, -1.2608F, 0.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 22.7392F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p2 = p1.addOrReplaceChild("n1", CubeListBuilder.create()
				.texOffs(28, 7).addBox(-1.3542F, -1.2188F, -3.6F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.042F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p3 = p2.addOrReplaceChild("n2", CubeListBuilder.create()
				.texOffs(41, 7).addBox(-1.2926F, -1.1633F, -3.6F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0555F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p4 = p3.addOrReplaceChild("n3", CubeListBuilder.create()
				.texOffs(40, 14).addBox(-1.2164F, -1.0948F, -3.6F, 2.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0686F, -3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p5 = p4.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(26, 14).addBox(-1.75F, -1.5F, -3.0F, 3.5F, 2.0F, 3.5F)
				.texOffs(24, 27).addBox(-1.125F, -0.7F, -4.4F, 2.0F, 1.0F, 2.0F),
			PartPose.offsetAndRotation(0.0F, -0.2F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p6 = p5.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 27).addBox(-1.2F, -0.05F, -3.6F, 2.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.5F, -0.5F, 0.0F, 0.0F, 0.0F));
		PartDefinition p7 = p5.addOrReplaceChild("tongue", CubeListBuilder.create()
				.texOffs(32, 27).addBox(-0.25F, -0.2F, -2.5F, 0.5F, 0.5F, 2.5F)
				.texOffs(38, 27).addBox(-0.6F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F)
				.texOffs(41, 27).addBox(0.1F, -0.2F, -3.5F, 0.5F, 0.5F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.45F, -3.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition p8 = p1.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(14, 0).addBox(-1.4323F, -1.289F, 0.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.0282F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p9 = p8.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(28, 0).addBox(-1.448F, -1.3032F, 0.0F, 3.0F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, -0.0142F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p10 = p9.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-1.448F, -1.3032F, 0.0F, 3.0F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p11 = p10.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(0, 7).addBox(-1.4323F, -1.289F, 0.0F, 3.0F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0142F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p12 = p11.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(14, 7).addBox(-1.4009F, -1.2608F, 0.0F, 3.0F, 2.5F, 4.0F, new CubeDeformation(0.03F)),
			PartPose.offsetAndRotation(0.0F, 0.0282F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p13 = p12.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-1.3542F, -1.2188F, 0.0F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.042F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p14 = p13.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(13, 14).addBox(-1.2926F, -1.1633F, 0.0F, 2.5F, 2.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0555F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p15 = p14.addOrReplaceChild("s8", CubeListBuilder.create()
				.texOffs(0, 21).addBox(-1.2164F, -1.0948F, 0.0F, 2.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0686F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p16 = p15.addOrReplaceChild("s9", CubeListBuilder.create()
				.texOffs(13, 21).addBox(-1.1259F, -1.0134F, 0.0F, 2.5F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0814F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p17 = p16.addOrReplaceChild("s10", CubeListBuilder.create()
				.texOffs(26, 21).addBox(-1.021F, -0.9189F, 0.0F, 2.0F, 2.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.0945F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p18 = p17.addOrReplaceChild("s11", CubeListBuilder.create()
				.texOffs(38, 21).addBox(-0.8998F, -0.8098F, 0.0F, 2.0F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.109F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p19 = p18.addOrReplaceChild("s12", CubeListBuilder.create()
				.texOffs(50, 21).addBox(-0.7544F, -0.679F, 0.0F, 1.5F, 1.5F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.1309F, 3.2F, 0.0F, 0.0F, 0.0F));
		PartDefinition p20 = p19.addOrReplaceChild("s13", CubeListBuilder.create()
				.texOffs(13, 27).addBox(-0.65F, -0.585F, 0.0F, 1.5F, 1.0F, 4.0F),
			PartPose.offsetAndRotation(0.0F, 0.094F, 3.2F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}
}
