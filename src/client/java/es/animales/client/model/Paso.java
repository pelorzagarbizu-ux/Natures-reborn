package es.animales.client.model;

import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Andares de los animales con rodilla (patas con una pieza "shin"). Cada pata apoya, empuja, se levanta doblándose y se
 * adelanta; al ir deprisa el paso se funde con un galope. El tronco bota y se balancea, y la cabeza, las orejas y la cola
 * lo siguen con algo de retraso. Las mismas cuentas están en tools/gen/pasos.py para verlas sin abrir el juego.
 *
 * @param largo       largo de la pata en píxeles del juego (decide la cadencia para que el pie no patine)
 * @param amplitud    cuánto abre la pata al andar
 * @param apoyo       parte del ciclo que el pie pasa en el suelo
 * @param rodilla     cuánto se dobla
 * @param bote        cuánto sube y baja el cuerpo
 * @param balanceo    cuánto rueda el cuerpo hacia los lados
 * @param cabeceo     cuánto cabecea
 * @param cola        cuánto se mece la cola
 * @param amplitudCorrer cuánto abre la pata al galope
 * @param ambladura   mueve a la vez las dos patas del mismo lado (jirafa)
 * @param colaLarga   la cola está dibujada hacia atrás (eje z); si no, hacia abajo, y sus tramos se mecen en otro eje
 */
record Paso(float largo, float amplitud, float apoyo, float rodilla, float bote, float balanceo, float cabeceo, float cola,
		float amplitudCorrer, boolean ambladura, boolean colaLarga) {
	private static final Map<String, Paso> TODOS = Map.ofEntries(
		Map.entry("Erizo", new Paso(3.5F, 0.5F, 0.58F, 0.6F, 0.25F, 0.07F, 0.05F, 0.05F, 0.8F, false, true)),
		Map.entry("MurcielagoHerradura", new Paso(1.5F, 0.4F, 0.62F, 0.4F, 0.25F, 0.18F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("MurcielagoVampiro", new Paso(1.5F, 0.4F, 0.62F, 0.4F, 0.25F, 0.18F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("MurcielagoPescador", new Paso(1.5F, 0.4F, 0.62F, 0.4F, 0.25F, 0.18F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("MurcielagoOrejudo", new Paso(1.5F, 0.4F, 0.62F, 0.4F, 0.25F, 0.18F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("Guacharo", new Paso(2.75F, 0.42F, 0.62F, 0.55F, 0.25F, 0.12F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("Salangana", new Paso(1.75F, 0.4F, 0.62F, 0.5F, 0.2F, 0.12F, 0.04F, 0.08F, 0.6F, false, true)),
		Map.entry("MartinPescador", new Paso(1.75F, 0.42F, 0.6F, 0.5F, 0.25F, 0.12F, 0.04F, 0.1F, 0.6F, false, true)),
		Map.entry("Colibri", new Paso(1.5F, 0.4F, 0.6F, 0.5F, 0.2F, 0.08F, 0.04F, 0.06F, 0.6F, false, true)),
		Map.entry("Frailecillo", new Paso(2.75F, 0.42F, 0.6F, 0.55F, 0.3F, 0.16F, 0.04F, 0.12F, 0.6F, false, true)),
		Map.entry("Buho", new Paso(2.5F, 0.4F, 0.62F, 0.5F, 0.25F, 0.14F, 0.03F, 0.08F, 0.6F, false, true)),
		Map.entry("Tucan", new Paso(3F, 0.46F, 0.6F, 0.6F, 0.4F, 0.08F, 0.06F, 0.08F, 0.7F, false, true)),
		Map.entry("Condor", new Paso(5.25F, 0.42F, 0.62F, 0.6F, 0.3F, 0.12F, 0.07F, 0.08F, 0.7F, false, true)),
		Map.entry("Aguila", new Paso(4.5F, 0.42F, 0.62F, 0.6F, 0.3F, 0.12F, 0.06F, 0.08F, 0.7F, false, true)),
		Map.entry("Pelicano", new Paso(4.25F, 0.4F, 0.63F, 0.6F, 0.3F, 0.12F, 0.06F, 0.1F, 0.6F, false, true)),
		Map.entry("Ciguena", new Paso(11.25F, 0.42F, 0.64F, 0.95F, 0.35F, 0.045F, 0.07F, 0.06F, 0.72F, false, true)),
		Map.entry("Cisne", new Paso(3.5F, 0.38F, 0.64F, 0.6F, 0.25F, 0.12F, 0.06F, 0.12F, 0.6F, false, true)),
		Map.entry("PinguinoMacaroni", new Paso(2.25F, 0.4F, 0.6F, 0.5F, 0.3F, 0.18F, 0.04F, 0.12F, 0.6F, false, true)),
		Map.entry("Pinguino", new Paso(2.75F, 0.36F, 0.62F, 0.5F, 0.25F, 0.17F, 0.03F, 0.12F, 0.5F, false, true)),
		Map.entry("PavoReal", new Paso(7F, 0.44F, 0.6F, 0.85F, 0.25F, 0.05F, 0.13F, 0.07F, 0.8F, false, true)),
		Map.entry("Casuario", new Paso(11F, 0.44F, 0.62F, 0.85F, 0.4F, 0.05F, 0.09F, 0.06F, 0.9F, false, true)),
		Map.entry("Kiwi", new Paso(3.75F, 0.5F, 0.6F, 0.7F, 0.25F, 0.12F, 0.08F, 0.05F, 0.85F, false, true)),
		Map.entry("Avestruz", new Paso(13F, 0.46F, 0.6F, 0.9F, 0.5F, 0.045F, 0.07F, 0.06F, 0.95F, false, true)),
		Map.entry("Flamenco", new Paso(12F, 0.42F, 0.64F, 0.95F, 0.35F, 0.05F, 0.07F, 0.06F, 0.72F, false, true)),
		Map.entry("Morsa", new Paso(7F, 0.26F, 0.7F, 0.35F, 0.5F, 0.07F, 0.04F, 0.03F, 0.4F, false, true)),
		Map.entry("LeonMarino", new Paso(6.5F, 0.32F, 0.66F, 0.4F, 0.45F, 0.09F, 0.06F, 0.05F, 0.5F, false, true)),
		Map.entry("Foca", new Paso(2.5F, 0.4F, 0.6F, 0.4F, 0.2F, 0.05F, 0.04F, 0.02F, 0.5F, false, true)),
		Map.entry("MusaranaCueva", new Paso(2.5F, 0.55F, 0.55F, 0.7F, 0.16F, 0.05F, 0.05F, 0.16F, 0.9F, false, true)),
		Map.entry("RanaCueva", new Paso(3.5F, 0.46F, 0.56F, 0.6F, 0.5F, 0.04F, 0.04F, 0F, 0.9F, false, false)),
		Map.entry("SapoPartero", new Paso(3.25F, 0.42F, 0.6F, 0.6F, 0.35F, 0.05F, 0.04F, 0F, 0.8F, false, false)),
		Map.entry("Olm", new Paso(2.25F, 0.42F, 0.68F, 0.45F, 0.1F, 0.04F, 0.02F, 0.05F, 0.55F, false, true)),
		Map.entry("SalamandraCueva", new Paso(2.75F, 0.46F, 0.64F, 0.5F, 0.14F, 0.05F, 0.02F, 0.06F, 0.65F, false, true)),
		Map.entry("SalamandraChina", new Paso(2.75F, 0.4F, 0.7F, 0.4F, 0.12F, 0.05F, 0.02F, 0.05F, 0.5F, false, true)),
		Map.entry("GecoCueva", new Paso(4F, 0.46F, 0.6F, 0.55F, 0.18F, 0.04F, 0.02F, 0.06F, 0.75F, false, true)),
		Map.entry("GecoTokay", new Paso(3.5F, 0.5F, 0.6F, 0.5F, 0.15F, 0.04F, 0.02F, 0.06F, 0.8F, false, true)),
		Map.entry("GecoLeopardo", new Paso(3.75F, 0.44F, 0.62F, 0.55F, 0.18F, 0.05F, 0.02F, 0.05F, 0.7F, false, true)),
		Map.entry("BueyAlmizclero", new Paso(8F, 0.34F, 0.67F, 0.55F, 0.4F, 0.05F, 0.05F, 0.1F, 0.62F, false, false)),
		Map.entry("Facoquero", new Paso(7.5F, 0.46F, 0.6F, 0.7F, 0.4F, 0.035F, 0.06F, 0.12F, 0.82F, false, false)),
		Map.entry("Gloton", new Paso(5.5F, 0.46F, 0.61F, 0.62F, 0.35F, 0.08F, 0.05F, 0.12F, 0.74F, false, true)),
		Map.entry("Manul", new Paso(5F, 0.44F, 0.61F, 0.65F, 0.28F, 0.07F, 0.045F, 0.1F, 0.78F, false, true)),
		Map.entry("Gineta", new Paso(5.5F, 0.46F, 0.6F, 0.75F, 0.25F, 0.045F, 0.045F, 0.14F, 0.88F, false, true)),
		Map.entry("Orix", new Paso(12.5F, 0.38F, 0.62F, 0.8F, 0.35F, 0.025F, 0.06F, 0.1F, 0.8F, false, false)),
		Map.entry("Tarsio", new Paso(4.5F, 0.46F, 0.58F, 0.7F, 0.5F, 0.05F, 0.05F, 0.12F, 0.8F, false, true)),
		Map.entry("LagartoGorguera", new Paso(4.5F, 0.46F, 0.64F, 0.5F, 0.2F, 0.05F, 0.02F, 0.06F, 0.8F, false, true)),
		Map.entry("DragonBarbudo", new Paso(3.25F, 0.42F, 0.66F, 0.45F, 0.18F, 0.06F, 0.02F, 0.05F, 0.62F, false, true)),
		Map.entry("TortugaCaiman", new Paso(5F, 0.32F, 0.72F, 0.4F, 0.25F, 0.05F, 0.03F, 0.1F, 0.42F, false, true)),
		Map.entry("Picozapato", new Paso(10F, 0.36F, 0.66F, 0.9F, 0.3F, 0.05F, 0.08F, 0.06F, 0.6F, false, true)),
		Map.entry("Secretario", new Paso(12.5F, 0.42F, 0.62F, 0.9F, 0.35F, 0.04F, 0.08F, 0.06F, 0.85F, false, true)),
		Map.entry("Correcaminos", new Paso(6.5F, 0.5F, 0.58F, 0.85F, 0.3F, 0.04F, 0.1F, 0.08F, 1F, false, true)),
		Map.entry("PajaroCarpintero", new Paso(3.25F, 0.44F, 0.6F, 0.55F, 0.4F, 0.08F, 0.08F, 0.08F, 0.7F, false, true)),
		Map.entry("Gaviota", new Paso(4.75F, 0.42F, 0.62F, 0.6F, 0.25F, 0.12F, 0.06F, 0.08F, 0.7F, false, true)),
		Map.entry("Cuervo", new Paso(5F, 0.42F, 0.62F, 0.6F, 0.3F, 0.11F, 0.09F, 0.08F, 0.7F, false, true)),
		Map.entry("ElefanteMarino", new Paso(6.5F, 0.24F, 0.7F, 0.3F, 0.7F, 0.07F, 0.05F, 0.03F, 0.38F, false, true)),
		Map.entry("Quokka", new Paso(6.75F, 0.44F, 0.55F, 0.75F, 0.6F, 0.03F, 0.05F, 0.08F, 0.92F, false, true)),
		Map.entry("Chinchilla", new Paso(3.75F, 0.48F, 0.54F, 0.75F, 0.5F, 0.03F, 0.05F, 0.1F, 0.98F, false, true)),
		Map.entry("Jerbo", new Paso(6.25F, 0.46F, 0.56F, 0.7F, 0.4F, 0.03F, 0.05F, 0.1F, 0.9F, false, true)),
		Map.entry("AyeAye", new Paso(6.25F, 0.46F, 0.59F, 0.7F, 0.35F, 0.06F, 0.05F, 0.14F, 0.82F, false, true)),
		Map.entry("Fosa", new Paso(8F, 0.46F, 0.61F, 0.75F, 0.28F, 0.05F, 0.045F, 0.16F, 0.9F, false, true)),
		Map.entry("Saiga", new Paso(10F, 0.4F, 0.6F, 0.75F, 0.35F, 0.025F, 0.07F, 0.1F, 0.9F, false, false)),
		Map.entry("Binturong", new Paso(6F, 0.42F, 0.63F, 0.62F, 0.28F, 0.08F, 0.05F, 0.14F, 0.7F, false, true)),
		Map.entry("Babirusa", new Paso(7.5F, 0.42F, 0.61F, 0.65F, 0.35F, 0.04F, 0.055F, 0.14F, 0.76F, false, false)),
		Map.entry("Lechuza", new Paso(4F, 0.4F, 0.62F, 0.55F, 0.25F, 0.13F, 0.03F, 0.08F, 0.6F, false, true)),
		Map.entry("Abubilla", new Paso(3.5F, 0.46F, 0.6F, 0.6F, 0.25F, 0.06F, 0.12F, 0.08F, 0.75F, false, true)),
		Map.entry("GrullaCoronada", new Paso(12.25F, 0.42F, 0.64F, 0.95F, 0.35F, 0.045F, 0.08F, 0.06F, 0.74F, false, true)),
		Map.entry("Quetzal", new Paso(4F, 0.42F, 0.6F, 0.55F, 0.3F, 0.08F, 0.05F, 0.05F, 0.65F, false, true)),
		Map.entry("Kudu", new Paso(13F, 0.4F, 0.62F, 0.75F, 0.38F, 0.03F, 0.07F, 0.12F, 0.8F, false, false)),
		Map.entry("DikDik", new Paso(5.5F, 0.42F, 0.6F, 0.8F, 0.38F, 0.04F, 0.09F, 0.1F, 0.9F, false, false)),
		Map.entry("CiervoAlmizclero", new Paso(7.5F, 0.4F, 0.6F, 0.8F, 0.36F, 0.04F, 0.09F, 0.1F, 0.9F, false, false)),
		Map.entry("MonoNarigudo", new Paso(7F, 0.46F, 0.6F, 0.7F, 0.3F, 0.05F, 0.05F, 0.16F, 0.8F, false, true)),
		Map.entry("TitiEmperador", new Paso(3.5F, 0.5F, 0.57F, 0.7F, 0.35F, 0.04F, 0.06F, 0.14F, 0.9F, false, true)),
		Map.entry("Tamandua", new Paso(5F, 0.4F, 0.66F, 0.55F, 0.32F, 0.06F, 0.05F, 0.13F, 0.6F, false, true)),
		Map.entry("Marta", new Paso(4.5F, 0.5F, 0.58F, 0.68F, 0.32F, 0.04F, 0.07F, 0.18F, 0.9F, false, true)),
		Map.entry("Liron", new Paso(2.75F, 0.54F, 0.57F, 0.65F, 0.35F, 0.04F, 0.05F, 0.12F, 0.85F, false, true)),
		Map.entry("MusaranaElefante", new Paso(5F, 0.5F, 0.56F, 0.8F, 0.35F, 0.025F, 0.06F, 0.14F, 0.95F, false, true)),
		Map.entry("ZorroVolador", new Paso(2.2F, 0.4F, 0.62F, 0.4F, 0.25F, 0.16F, 0.05F, 0.08F, 0.6F, false, true)),
		Map.entry("Emu", new Paso(12F, 0.46F, 0.6F, 0.95F, 0.4F, 0.04F, 0.09F, 0.06F, 0.95F, false, true)),
		Map.entry("Calao", new Paso(3.5F, 0.42F, 0.62F, 0.6F, 0.3F, 0.1F, 0.06F, 0.06F, 0.65F, false, true)),
		Map.entry("Urraca", new Paso(3.5F, 0.46F, 0.6F, 0.6F, 0.35F, 0.07F, 0.1F, 0.08F, 0.75F, false, true)),
		Map.entry("AveParaiso", new Paso(3.5F, 0.44F, 0.6F, 0.6F, 0.35F, 0.08F, 0.08F, 0.06F, 0.7F, false, true)),
		Map.entry("AguilaArpia", new Paso(4.5F, 0.42F, 0.62F, 0.6F, 0.3F, 0.12F, 0.06F, 0.08F, 0.7F, false, true)),
		Map.entry("Kakapo", new Paso(3.5F, 0.48F, 0.6F, 0.6F, 0.3F, 0.16F, 0.07F, 0.1F, 0.8F, false, true)),
		Map.entry("GarzaReal", new Paso(10.5F, 0.4F, 0.65F, 0.95F, 0.3F, 0.04F, 0.09F, 0.05F, 0.65F, false, true)),
		Map.entry("Basilisco", new Paso(4.25F, 0.48F, 0.62F, 0.55F, 0.22F, 0.05F, 0.02F, 0.06F, 0.95F, false, true)),
		Map.entry("Gavial", new Paso(3F, 0.42F, 0.67F, 0.4F, 0.16F, 0.05F, 0.02F, 0.05F, 0.55F, false, true)),
		Map.entry("DragonVolador", new Paso(2.5F, 0.48F, 0.62F, 0.5F, 0.18F, 0.05F, 0.02F, 0.06F, 0.85F, false, true)),
		Map.entry("NutriaMarina", new Paso(3F, 0.55F, 0.58F, 0.6F, 0.3F, 0.06F, 0.06F, 0.2F, 0.8F, false, false)),
		Map.entry("Chuckwalla", new Paso(3.5F, 0.42F, 0.66F, 0.45F, 0.18F, 0.06F, 0.02F, 0.05F, 0.6F, false, true)),
		Map.entry("MonstruoGila", new Paso(3.25F, 0.4F, 0.68F, 0.45F, 0.18F, 0.07F, 0.02F, 0.05F, 0.55F, false, true)),
		Map.entry("VaranoRoca", new Paso(4.25F, 0.5F, 0.6F, 0.55F, 0.18F, 0.04F, 0.02F, 0.06F, 0.75F, false, true)),
		Map.entry("IguanaMarina", new Paso(4F, 0.44F, 0.64F, 0.5F, 0.18F, 0.05F, 0.02F, 0.06F, 0.62F, false, true)),
		Map.entry("Camaleon", new Paso(5.75F, 0.36F, 0.7F, 0.55F, 0.15F, 0.06F, 0.02F, 0F, 0.5F, false, true)),
		Map.entry("Cocodrilo", new Paso(3.5F, 0.44F, 0.66F, 0.45F, 0.18F, 0.05F, 0.02F, 0.05F, 0.6F, false, true)),
		Map.entry("Komodo", new Paso(4.25F, 0.46F, 0.62F, 0.5F, 0.2F, 0.05F, 0.02F, 0.06F, 0.62F, false, true)),
		Map.entry("TortugaGigante", new Paso(7F, 0.26F, 0.74F, 0.4F, 0.25F, 0.05F, 0.04F, 0.1F, 0.36F, false, false)),
		Map.entry("TopoNarizEstrellada", new Paso(3F, 0.46F, 0.62F, 0.5F, 0.18F, 0.09F, 0.04F, 0.12F, 0.7F, false, true)),
		Map.entry("RataTopoDesnuda", new Paso(2.6F, 0.46F, 0.62F, 0.5F, 0.15F, 0.08F, 0.04F, 0.12F, 0.7F, false, true)),
		Map.entry("RataMonte", new Paso(3F, 0.55F, 0.55F, 0.7F, 0.2F, 0.04F, 0.04F, 0.18F, 0.9F, false, true)),
		Map.entry("CerdoHormiguero", new Paso(8.5F, 0.38F, 0.63F, 0.6F, 0.35F, 0.04F, 0.06F, 0.12F, 0.72F, false, true)),
		Map.entry("Ornitorrinco", new Paso(3.2F, 0.44F, 0.66F, 0.5F, 0.2F, 0.1F, 0.04F, 0.16F, 0.65F, false, true)),
		Map.entry("Equidna", new Paso(3.6F, 0.44F, 0.66F, 0.5F, 0.22F, 0.1F, 0.05F, 0F, 0.6F, false, false)),
		Map.entry("Puercoespin", new Paso(5F, 0.42F, 0.66F, 0.5F, 0.25F, 0.08F, 0.05F, 0.1F, 0.65F, false, true)),
		Map.entry("Pangolin", new Paso(5F, 0.44F, 0.64F, 0.6F, 0.25F, 0.08F, 0.05F, 0.14F, 0.68F, false, true)),
		Map.entry("OsoHormiguero", new Paso(9F, 0.36F, 0.66F, 0.55F, 0.35F, 0.05F, 0.05F, 0.12F, 0.62F, false, true)),
		Map.entry("Perezoso", new Paso(8F, 0.34F, 0.74F, 0.45F, 0.2F, 0.09F, 0.05F, 0F, 0.4F, false, false)),
		Map.entry("Leon", new Paso(10F, 0.40F, 0.64F, 0.75F, 0.35F, 0.045F, 0.05F, 0.16F, 0.72F, false, true)),
		Map.entry("Tigre", new Paso(11F, 0.42F, 0.64F, 0.80F, 0.30F, 0.055F, 0.045F, 0.16F, 0.78F, false, false)),
		Map.entry("LeopardoNieves", new Paso(8F, 0.46F, 0.62F, 0.85F, 0.28F, 0.055F, 0.045F, 0.18F, 0.85F, false, false)),
		Map.entry("LoboIberico", new Paso(8.5F, 0.44F, 0.56F, 0.85F, 0.35F, 0.03F, 0.05F, 0.14F, 0.85F, false, false)),
		Map.entry("OsoPardo", new Paso(12.5F, 0.36F, 0.66F, 0.60F, 0.45F, 0.075F, 0.07F, 0F, 0.62F, false, false)),
		Map.entry("Ciervo", new Paso(12F, 0.38F, 0.60F, 0.75F, 0.35F, 0.02F, 0.07F, 0.05F, 0.85F, false, false)),
		Map.entry("Elefante", new Paso(21F, 0.30F, 0.70F, 0.50F, 0.45F, 0.04F, 0.05F, 0.15F, 0.42F, false, false)),
		Map.entry("Jirafa", new Paso(24F, 0.30F, 0.64F, 0.70F, 0.55F, 0.025F, 0.07F, 0.2F, 0.50F, true, false)),
		Map.entry("Cebra", new Paso(13F, 0.38F, 0.60F, 0.75F, 0.40F, 0.025F, 0.08F, 0.15F, 0.80F, false, false)),
		Map.entry("PandaRojo", new Paso(6F, 0.50F, 0.60F, 0.70F, 0.25F, 0.07F, 0.05F, 0.2F, 0.75F, false, true)),
		Map.entry("Guepardo", new Paso(9.5F, 0.46F, 0.60F, 0.85F, 0.28F, 0.04F, 0.045F, 0.16F, 0.98F, false, true)),
		Map.entry("Jaguar", new Paso(10.5F, 0.40F, 0.65F, 0.75F, 0.32F, 0.06F, 0.05F, 0.16F, 0.76F, false, true)),
		Map.entry("Lince", new Paso(11F, 0.42F, 0.62F, 0.85F, 0.30F, 0.045F, 0.045F, 0.10F, 0.84F, false, true)),
		Map.entry("OsoPolar", new Paso(10F, 0.36F, 0.66F, 0.60F, 0.45F, 0.075F, 0.07F, 0F, 0.62F, false, false)),
		Map.entry("LoboArtico", new Paso(8F, 0.44F, 0.56F, 0.85F, 0.35F, 0.03F, 0.05F, 0.14F, 0.85F, false, false)),
		Map.entry("Reno", new Paso(10F, 0.40F, 0.60F, 0.75F, 0.35F, 0.025F, 0.07F, 0.05F, 0.80F, false, false)),
		Map.entry("Alce", new Paso(17F, 0.36F, 0.62F, 0.85F, 0.50F, 0.025F, 0.07F, 0.05F, 0.62F, false, false)),
		Map.entry("Rinoceronte", new Paso(8F, 0.36F, 0.68F, 0.55F, 0.45F, 0.05F, 0.06F, 0.15F, 0.62F, false, false)),
		Map.entry("Hipopotamo", new Paso(7F, 0.36F, 0.68F, 0.55F, 0.40F, 0.055F, 0.05F, 0.12F, 0.58F, false, true)),
		Map.entry("Mapache", new Paso(6F, 0.48F, 0.60F, 0.70F, 0.28F, 0.075F, 0.05F, 0.18F, 0.72F, false, true)),
		Map.entry("Jabali", new Paso(6.5F, 0.44F, 0.60F, 0.65F, 0.40F, 0.04F, 0.06F, 0.15F, 0.75F, false, false)),
		Map.entry("Bisonte", new Paso(10F, 0.36F, 0.66F, 0.60F, 0.50F, 0.045F, 0.07F, 0.12F, 0.66F, false, false)),
		Map.entry("Hiena", new Paso(10F, 0.42F, 0.60F, 0.80F, 0.38F, 0.05F, 0.06F, 0.12F, 0.80F, false, false)),
		Map.entry("Leopardo", new Paso(9.5F, 0.42F, 0.64F, 0.80F, 0.30F, 0.055F, 0.045F, 0.17F, 0.82F, false, true)),
		Map.entry("Puma", new Paso(8.5F, 0.44F, 0.63F, 0.80F, 0.30F, 0.05F, 0.045F, 0.16F, 0.84F, false, false)),
		Map.entry("OsoNegro", new Paso(8.5F, 0.38F, 0.65F, 0.60F, 0.45F, 0.075F, 0.07F, 0F, 0.64F, false, false)),
		Map.entry("Capibara", new Paso(6F, 0.40F, 0.64F, 0.60F, 0.35F, 0.045F, 0.05F, 0F, 0.62F, false, false)),
		Map.entry("Castor", new Paso(4F, 0.46F, 0.62F, 0.60F, 0.30F, 0.08F, 0.05F, 0.14F, 0.62F, false, true)),
		Map.entry("Nutria", new Paso(3F, 0.55F, 0.58F, 0.60F, 0.30F, 0.06F, 0.06F, 0.20F, 0.80F, false, true)),
		Map.entry("Koala", new Paso(8F, 0.38F, 0.66F, 0.60F, 0.40F, 0.08F, 0.05F, 0F, 0.60F, false, false)),
		Map.entry("Tejon", new Paso(3.5F, 0.48F, 0.62F, 0.6F, 0.3F, 0.09F, 0.05F, 0.14F, 0.66F, false, true)),
		Map.entry("LoboCrin", new Paso(12F, 0.4F, 0.58F, 0.85F, 0.35F, 0.03F, 0.05F, 0.14F, 0.8F, false, false)),
		Map.entry("Nu", new Paso(11F, 0.38F, 0.62F, 0.72F, 0.42F, 0.03F, 0.09F, 0.14F, 0.8F, false, false)),
		Map.entry("Bufalo", new Paso(10F, 0.34F, 0.67F, 0.58F, 0.48F, 0.045F, 0.06F, 0.12F, 0.62F, false, false)),
		Map.entry("Gacela", new Paso(11F, 0.4F, 0.58F, 0.8F, 0.35F, 0.02F, 0.06F, 0.1F, 0.9F, false, false)),
		Map.entry("Tapir", new Paso(8F, 0.38F, 0.65F, 0.6F, 0.4F, 0.05F, 0.05F, 0.08F, 0.64F, false, false)),
		Map.entry("Okapi", new Paso(12F, 0.36F, 0.63F, 0.72F, 0.42F, 0.03F, 0.07F, 0.14F, 0.66F, true, false)),
		Map.entry("Mofeta", new Paso(2.5F, 0.5F, 0.62F, 0.6F, 0.28F, 0.09F, 0.05F, 0.12F, 0.64F, false, true)),
		Map.entry("Suricata", new Paso(3F, 0.52F, 0.58F, 0.65F, 0.32F, 0.05F, 0.06F, 0.14F, 0.86F, false, true)),
		Map.entry("Gorila", new Paso(10F, 0.34F, 0.64F, 0.45F, 0.42F, 0.06F, 0.05F, 0F, 0.56F, false, false)),
		Map.entry("Orangutan", new Paso(10F, 0.34F, 0.65F, 0.45F, 0.42F, 0.07F, 0.05F, 0F, 0.55F, false, false)),
		Map.entry("Chimpance", new Paso(9F, 0.38F, 0.62F, 0.45F, 0.42F, 0.06F, 0.05F, 0F, 0.66F, false, false)),
		Map.entry("Gibon", new Paso(8F, 0.42F, 0.6F, 0.45F, 0.4F, 0.07F, 0.05F, 0F, 0.72F, false, false)),
		Map.entry("Mandril", new Paso(10F, 0.42F, 0.62F, 0.7F, 0.32F, 0.045F, 0.05F, 0.12F, 0.76F, false, true)),
		Map.entry("Lemur", new Paso(6F, 0.48F, 0.58F, 0.72F, 0.3F, 0.05F, 0.05F, 0.16F, 0.84F, false, true)),
		Map.entry("CabraMontes", new Paso(10F, 0.4F, 0.6F, 0.72F, 0.36F, 0.025F, 0.06F, 0.1F, 0.8F, false, false)),
		Map.entry("Yak", new Paso(8F, 0.34F, 0.67F, 0.55F, 0.45F, 0.05F, 0.06F, 0.12F, 0.6F, false, false)),
		Map.entry("Caracal", new Paso(9.5F, 0.43F, 0.62F, 0.8F, 0.28F, 0.05F, 0.045F, 0.14F, 0.86F, false, true)),
		Map.entry("Serval", new Paso(12F, 0.42F, 0.61F, 0.85F, 0.28F, 0.04F, 0.045F, 0.14F, 0.9F, false, true)),
		Map.entry("Fenec", new Paso(6F, 0.5F, 0.56F, 0.8F, 0.3F, 0.03F, 0.05F, 0.16F, 0.88F, false, true)),
		Map.entry("PerroSalvaje", new Paso(11.5F, 0.42F, 0.57F, 0.82F, 0.34F, 0.03F, 0.05F, 0.14F, 0.9F, false, false)),
		Map.entry("Coati", new Paso(6.5F, 0.48F, 0.6F, 0.7F, 0.28F, 0.06F, 0.05F, 0.14F, 0.74F, false, true)),
		Map.entry("Huron", new Paso(3F, 0.56F, 0.58F, 0.6F, 0.3F, 0.06F, 0.06F, 0.18F, 0.8F, false, true)),
		Map.entry("TejonMiel", new Paso(4.5F, 0.48F, 0.61F, 0.62F, 0.3F, 0.08F, 0.05F, 0.12F, 0.68F, false, true)),
		Map.entry("DemonioTasmania", new Paso(5F, 0.48F, 0.6F, 0.65F, 0.34F, 0.08F, 0.06F, 0.12F, 0.72F, false, true)),
		Map.entry("Wombat", new Paso(5.5F, 0.42F, 0.64F, 0.58F, 0.34F, 0.07F, 0.05F, 0F, 0.62F, false, true)),
		Map.entry("Marmota", new Paso(4.25F, 0.48F, 0.61F, 0.6F, 0.3F, 0.08F, 0.05F, 0.12F, 0.68F, false, true)),
		Map.entry("LiebreArtica", new Paso(6.5F, 0.46F, 0.54F, 0.8F, 0.55F, 0.02F, 0.05F, 0F, 0.98F, false, true)),
		Map.entry("Ardilla", new Paso(3.5F, 0.54F, 0.55F, 0.72F, 0.4F, 0.03F, 0.05F, 0.12F, 0.92F, false, true)),
		Map.entry("Numbat", new Paso(5F, 0.5F, 0.59F, 0.7F, 0.28F, 0.05F, 0.05F, 0.14F, 0.78F, false, true)));

	// en qué momento del ciclo pisa cada pata: trasera izq., delantera izq., trasera der., delantera der.
	private static final float[] ANDAR = {0F, 0.25F, 0.5F, 0.75F};
	private static final float[] AMBLAR = {0F, 0.10F, 0.5F, 0.60F};
	private static final float[] GALOPE = {0F, 0.45F, 0.12F, 0.57F};
	private static final float VUELTA = 6.2831855F;

	/** El paso de ese modelo, o null si todavía usa el andar antiguo. */
	static Paso de(final Class<?> modelo) {
		return TODOS.get(modelo.getSimpleName().replace("Model", ""));
	}

	static float suave(final float x) {
		float c = Mth.clamp(x, 0F, 1F);
		return c * c * (3F - 2F * c);
	}

	/** Mueve el animal. suelta es la cabeza o el cuello si cuelgan de la raíz (deben seguir al cuerpo), o null. */
	/** Andar a dos patas (aves): pasos alternos, contoneo, cabeza que se queda atrás y se adelanta, y alas que rebotan. */
	void moverAve(final float pos, final float vel, final float escala, final ModelPart body, final ModelPart suelta, final ModelPart cuello,
			final ModelPart head, final ModelPart tail, final ModelPart rl, final ModelPart ll, final ModelPart rw, final ModelPart lw) {
		float k = suave(vel / 0.28F) * escala;
		if (k <= 0.001F) {
			return;
		}
		float g = suave((vel - 0.62F) / 0.28F), w = 1F - g;
		float f = this.fase(pos), fase = f / VUELTA;
		float amp = (this.amplitud * w + this.amplitudCorrer * g) * k;
		float apoya = this.apoyo * w + 0.42F * g;
		float y = Mth.cos(2F * f + 0.6F) * this.bote * (1F + 0.8F * g) * k, roll = Mth.sin(f + 0.9F) * this.balanceo * (1F - 0.6F * g) * k;
		body.y += y;
		body.zRot += roll;
		body.yRot += Mth.cos(f + 0.9F) * this.balanceo * 0.6F * k;
		if (suelta != null) {
			float dy = suelta.getInitialPose().y() - body.getInitialPose().y();
			suelta.y += y;
			suelta.x -= dy * Mth.sin(roll);
		}
		float cab = Mth.sin(2F * f - 0.9F) * this.cabeceo * k;
		if (cuello != null) {   // el cuello empuja y la cabeza compensa: mira siempre al frente
			cuello.xRot += cab + 0.10F * g * k;
			head.xRot -= cab * 0.9F + 0.10F * g * k;
		} else if (head != null) {
			head.xRot += cab;
			head.zRot -= roll * 0.6F;
		}
		ModelPart[] patas = {rl, ll};
		for (int i = 0; i < 2; i++) {
			ModelPart pata = patas[i];
			float c = Mth.positiveModulo(fase - 0.5F * i, 1F), a, sube = 0F, dobla = 0F;
			if (c < apoya) {
				float u = c / apoya;
				a = (2F * u - 1F) * 0.75F - Mth.cos(Mth.PI * u) * 0.25F;
			} else {
				float u = (c - apoya) / (1F - apoya);
				a = Mth.cos(Mth.PI * u);
				sube = Mth.sin(Mth.PI * u);
				dobla = Mth.sin(Mth.PI * (float) Math.pow(u, 0.75));
			}
			float muslo = a * amp - dobla * 0.25F * this.rodilla * k, rod = dobla * this.rodilla * (0.9F + 0.5F * g) * k;
			pata.xRot += muslo;
			pata.y += -sube * (0.35F + 0.7F * g) * k + y * 0.35F;
			ModelPart cana = pata.getChild("shin");
			cana.xRot += rod;
			cana.getChild("foot").xRot += -(muslo + rod) * (0.9F - 0.6F * sube) + 0.45F * sube * k;
		}
		if (tail != null) {
			tail.yRot += Mth.sin(f - 0.8F) * this.cola * k;
			tail.xRot += Mth.sin(2F * f - 1F) * 0.05F * k;
		}
		if (rw != null && lw != null) {
			float ala = (0.04F + 0.05F * Mth.sin(2F * f - 0.4F)) * (1F + 2F * g) * k;
			rw.zRot += ala;
			lw.zRot -= ala;
		}
	}

	/** En qué punto de la zancada va (en radianes). */
	float fase(final float pos) {
		return pos * 0.8F * this.apoyo * 25F / (2F * this.amplitud * this.largo);
	}

	void mover(final float pos, final float vel, final float escala, final ModelPart body, final ModelPart suelta, final ModelPart cuello,
			final ModelPart head, final ModelPart tail, final ModelPart re, final ModelPart le,
			final ModelPart rf, final ModelPart lf, final ModelPart rh, final ModelPart lh) {
		float k = suave(vel / 0.28F) * escala;
		if (k <= 0.001F) {
			return;
		}
		float g = suave((vel - 0.62F) / 0.28F), w = 1F - g;
		float ritmo = 0.8F * this.apoyo * 25F / (2F * this.amplitud * this.largo);
		float f = pos * ritmo, fase = f / VUELTA;
		float amp = (this.amplitud * w + this.amplitudCorrer * g) * k;
		float apoya = this.apoyo * w + 0.42F * g;

		float y = (Mth.cos(2F * f + 0.6F) * this.bote * w - Mth.cos(f + 0.3F) * this.bote * 3F * g) * k;
		float pitch = (-Mth.sin(f + 0.3F) * 0.165F * this.amplitudCorrer * g + Mth.sin(2F * f) * 0.012F * w) * k;
		float roll = Mth.sin(f + 0.9F) * this.balanceo * w * k;
		body.y += y;
		body.xRot += pitch;
		body.zRot += roll;
		body.yRot += Mth.cos(f + 0.9F) * this.balanceo * 0.6F * w * k;
		if (suelta != null) {
			float dy = suelta.getInitialPose().y() - body.getInitialPose().y();
			float dz = suelta.getInitialPose().z() - body.getInitialPose().z();
			suelta.y += y + dy * (Mth.cos(pitch) - 1F) - dz * Mth.sin(pitch);
			suelta.z += dy * Mth.sin(pitch) + dz * (Mth.cos(pitch) - 1F);
			suelta.x -= dy * Mth.sin(roll) * 0.5F;
		}
		ModelPart asiente = cuello != null ? cuello : head;
		if (asiente != null) {
			asiente.xRot += (Mth.sin(2F * f - 0.9F) * this.cabeceo * w + Mth.sin(f - 0.5F) * this.cabeceo * 1.6F * g) * k;
		}
		if (cuello != null && head != null) {   // la cabeza compensa al cuello para no perder de vista el frente
			head.xRot -= (Mth.sin(2F * f - 1.2F) * this.cabeceo * 0.8F * w + Mth.sin(f - 0.8F) * this.cabeceo * 1.2F * g) * k;
		}
		if (head != null) {
			head.zRot -= roll * 0.5F;
		}

		ModelPart[] patas = {lh, lf, rh, rf};
		float[] orden = this.ambladura ? AMBLAR : ANDAR;
		for (int i = 0; i < 4; i++) {
			ModelPart pata = patas[i];
			float c = Mth.positiveModulo(fase - (orden[i] * w + GALOPE[i] * g), 1F);
			float a, sube = 0F, dobla = 0F;
			if (c < apoya) {   // apoyada: va hacia atrás empujando
				float u = c / apoya;
				a = (2F * u - 1F) * 0.75F - Mth.cos(Mth.PI * u) * 0.25F;
			} else {           // en el aire: se dobla y se adelanta
				float u = (c - apoya) / (1F - apoya);
				a = Mth.cos(Mth.PI * u);
				sube = Mth.sin(Mth.PI * u);
				dobla = Mth.sin(Mth.PI * (float) Math.pow(u, 0.75));
			}
			boolean tras = i % 2 == 0;
			float muslo = a * amp + (tras ? 0.10F : -0.06F) * g * k;
			pata.xRot += muslo;
			float dz = pata.getInitialPose().z() - body.getInitialPose().z();
			pata.y += -sube * (0.35F + 0.9F * g) * k + y * 0.35F - dz * Mth.sin(pitch) * 0.7F;
			float rod = dobla * this.rodilla * (0.85F + 0.55F * g) * k;
			ModelPart cana = pata.getChild("shin");
			cana.xRot += rod;
			// el pie apoya plano y cuelga un poco mientras avanza
			cana.getChild("foot").xRot += -(muslo + rod) * (0.9F - 0.75F * sube) + 0.25F * sube * k;
		}

		if (tail != null) {
			tail.yRot += Mth.sin(f - 0.8F) * this.cola * (1F - 0.5F * g) * k;
			tail.xRot += (Mth.sin(2F * f - 1F) * 0.05F * w + (0.38F + Mth.sin(f - 1F) * 0.10F) * g) * k;
			ModelPart tramo = tail;
			for (int j = 0; j < 2; j++) {   // los tramos siguientes llegan más tarde: la cola ondula
				String n = tramo.hasChild("tail_mid") ? "tail_mid" : "tail_tip";
				if (!tramo.hasChild(n)) {
					break;
				}
				tramo = tramo.getChild(n);
				float lado = Mth.sin(f - 1.6F - 0.8F * j) * this.cola * 1.3F * (1F - 0.4F * g) * k;
				if (this.colaLarga) {
					tramo.yRot += lado;
				} else {
					tramo.zRot -= lado;
				}
				tramo.xRot += Mth.sin(2F * f - 2F - j) * 0.06F * k;
			}
		}
		float bota = Mth.sin(2F * f + 0.4F) * 0.07F * k;
		if (re != null) {
			re.zRot += bota;
		}
		if (le != null) {
			le.zRot -= bota;
		}
	}
}
