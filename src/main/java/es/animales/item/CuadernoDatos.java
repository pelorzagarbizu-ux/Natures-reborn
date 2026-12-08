package es.animales.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Textos del cuaderno de naturalista (GENERADO por tools/gen/cuaderno.py). */
public final class CuadernoDatos {
	public static final Map<String, String[]> DATOS = new HashMap<>();
	public static final List<String> ORDEN = new ArrayList<>();
	public static final int TOTAL;

	private CuadernoDatos() {}

	private static void put(final String id, final String... d) {
		DATOS.put(id, d);
		ORDEN.add(id);
	}

	static {
		put("erizo", "Bosques y praderas", "Gusanos, grillos y bayas", "Pacífico, domesticable", "Púas de erizo", "Se hace una bola de púas cuando se asusta.");
		put("jabali", "Bosques y taigas", "Zanahorias y patatas", "Neutral", "Carne de jabalí, Colmillo de jabalí", "Embiste con los colmillos si le molestas.");
		put("tigre", "Selvas", "Carne", "Agresivo", "Piel de tigre", "El felino más grande. Caza en solitario.");
		put("nutria", "Ríos", "Pescado crudo", "Pacífica, domesticable", "Bacalao, Bigote de nutria", "Flota boca arriba y se come el pez sobre la tripa.");
		put("flamenco", "Pantanos y manglares", "Gambas y algas", "Pacífico", "Pluma de flamenco", "Duerme sobre una sola pata.");
		put("koala", "Selva dispersa y meseta", "Hojas", "Pacífico", "Nada", "Se abraza a los troncos y duerme casi todo el día.");
		put("canguro", "Sabanas", "Hierba", "Neutral", "Piel de canguro", "Da saltos enormes y boxea si le atacas.");
		put("jirafa", "Sabanas", "Hojas de acacia", "Pacífica", "Cuero", "El animal más alto del mundo.");
		put("ardilla", "Bosques y taigas", "Bellotas y semillas", "Pacífica", "Bellota", "Roe bellotas y trepa a toda velocidad.");
		put("foca", "Playas frías", "Pescado", "Pacífica", "Bacalao", "Torpe en tierra, muy ágil nadando.");
		put("tortuga_gigante", "Playas", "Hierba y frutas", "Pacífica", "Trozo de caparazón", "Puede vivir más de cien años. Se esconde en su caparazón.");
		put("bisonte", "Llanuras", "Hierba", "Neutral", "Carne de bisonte, Cuero", "Va en manadas; si cargan, apártate.");
		put("hipopotamo", "Pantanos", "Hierba", "Neutral", "Cuero", "Pasa el día en el agua. Mucho más peligroso de lo que parece.");
		put("tejon", "Bosques", "Gusanos y raíces", "Neutral", "Cuero", "Excava madrigueras y se defiende con fiereza.");
		put("alce", "Taigas", "Hojas y trigo", "Neutral", "Carne de alce, Asta de alce", "Enorme; brama y carga con sus astas.");
		put("aguila", "Montañas", "Conejos y gallinas", "Neutral, domesticable", "Pluma de águila", "Caza en picado. Con un guante se posa en tu brazo.");
		put("mofeta", "Bosques y llanuras", "Insectos y bayas", "Pacífica", "Nada", "Si la asustas, suelta un olor horrible.");
		put("oso_pardo", "Taigas", "Salmón y bayas", "Neutral", "Piel de oso, Salmón", "Pesca salmones y se levanta sobre dos patas.");
		put("leopardo_nieves", "Cumbres nevadas", "Carne", "Neutral", "Piel de leopardo de las nieves", "Su larga cola le abriga y le ayuda a saltar.");
		put("serpiente", "Desiertos y badlands", "Ratones y conejos", "Agresiva", "Piel de serpiente", "Avisa con el cascabel antes de morder.");
		put("lobo_artico", "Llanuras nevadas", "Carne", "Neutral", "Piel de lobo ártico", "Caza en manada y aúlla a la luna.");
		put("calamar_gigante", "Océano profundo", "Peces", "Neutral", "Tinta, Tentáculo de calamar", "Vive en las profundidades; sus ojos son enormes.");
		put("komodo", "Selva y sabana", "Carne", "Agresivo", "Escama de Komodo", "El lagarto más grande. Su mordisco es venenoso.");
		put("castor", "Ríos", "Palos y corteza", "Neutral", "Diente de castor, Palos", "Construye presas y las repara de noche.");
		put("leon", "Sabanas", "Carne", "Agresivo", "Piel de león", "Vive en manada. Los machos tienen melena.");
		put("cebra", "Sabanas", "Hierba", "Pacífica", "Piel de cebra", "Huye en manada y da coces.");
		put("elefante", "Sabanas", "Hierba y frutas", "Neutral", "Piel gruesa de elefante", "Se ducha con la trompa y lanza por los aires.");
		put("rinoceronte", "Sabanas", "Hierba", "Neutral", "Piel gruesa de rinoceronte", "Escarba y carga en línea recta.");
		put("guepardo", "Sabanas", "Conejos", "Agresivo de día", "Piel de guepardo", "El más rápido, pero solo unos segundos.");
		put("suricata", "Desiertos", "Grillos", "Pacífica, domesticable", "Nada", "Siempre hay una de guardia, de pie.");
		put("escorpion", "Desiertos", "Insectos", "Agresivo", "Aguijón de escorpión", "Se entierra en la arena. Su aguijón envenena.");
		put("gorila", "Selvas", "Frutas y hojas", "Neutral", "Nada", "Se golpea el pecho para avisar.");
		put("perezoso", "Selvas", "Hojas", "Pacífico", "Nada", "Cuelga boca abajo de las ramas, muy despacio.");
		put("tucan", "Selvas", "Bayas", "Pacífico, domesticable", "Pluma de tucán", "Su pico es enorme y ligero. Se posa en tu hombro.");
		put("camaleon", "Selvas", "Grillos", "Pacífico, domesticable", "Nada", "Cambia de color según el suelo.");
		put("cocodrilo", "Pantanos", "Carne", "Agresivo", "Escama de cocodrilo, Carne de cocodrilo", "Embosca desde el agua con el giro mortal.");
		put("capibara", "Ríos y pantanos", "Sandía", "Pacífica, domesticable", "Cuero", "Tan tranquila que otros animales se le suben encima.");
		put("ornitorrinco", "Ríos", "Gusanos", "Neutral", "Nada", "Pone huevos y tiene un espolón venenoso.");
		put("tiburon", "Océanos", "Peces y carne", "Agresivo", "Diente de tiburón", "Huele la sangre desde muy lejos.");
		put("pulpo", "Océanos templados", "Cangrejos y peces", "Neutral", "Tinta de pulpo", "Se camufla y suelta tinta que ciega.");
		put("pinguino", "Playas nevadas", "Pescado", "Pacífico", "feather", "Se desliza sobre la tripa por el hielo.");
		put("morsa", "Costas frías", "Almejas", "Neutral", "Piel de morsa, Colmillo de morsa", "Vive en colonias y duerme la siesta amontonada.");
		put("mapache", "Bosques", "Huevos y frutas", "Neutral, domesticable", "Nada", "Lava la comida antes de comer. Te trae cosas.");
		put("pinguino_macaroni", "Costas rocosas", "Salmón", "Pacífico, domesticable", "feather", "Tiene cejas amarillas y avisa de peligros.");
		put("panda_rojo", "Bambú y cerezos", "Bambú", "Pacífico, domesticable", "Nada", "Se te sube al cuello como una bufanda.");
		put("lince", "Bosques y praderas", "Conejos", "Neutral", "Piel de lince", "Acecha agachado y salta sobre su presa. Muy escaso.");
		put("reno", "Nieve y taigas", "Trigo y musgo", "Pacífico", "Carne de reno, Asta de reno", "Escarba la nieve para comer. Alguno tiene la nariz roja...");
		put("hiena", "Sabanas", "Carne y huesos", "Neutral", "Piel de hiena, Huesos", "Vive en clanes y se ríe al cazar.");
		put("pavo_real", "Selvas", "Semillas", "Pacífico, domesticable", "Pluma de pavo real", "El macho abre su cola en abanico.");
		put("buho", "Bosques oscuros", "Conejos", "Neutral, domesticable", "Pluma de búho", "Duerme de día y gira la cabeza casi del todo.");
		put("oso_hormiguero", "Sabana y selva", "Grillos y gusanos", "Neutral", "Garra de oso hormiguero", "Saca su lengua larguísima para comer hormigas.");
		put("oso_polar", "Nieve y hielo", "Focas y pescado", "Neutral", "Piel de oso polar, Salmón", "Gran nadador. Cuidado con las osas con crías.");
		put("jaguar", "Selvas", "Carne", "Agresivo de noche", "Piel de jaguar", "Nada muy bien y caza hasta cocodrilos. Algunos son negros.");
		put("avestruz", "Sabanas y desiertos", "Trigo", "Neutral, domesticable", "Pluma de avestruz, Carne de avestruz", "El ave más grande. Con silla se puede montar.");
		put("manta_raya", "Océanos cálidos", "Plancton", "Pacífica", "Cristales de prismarina", "Planea bajo el agua y a veces salta fuera.");
		put("atun", "Mar", "Plancton y pececillos", "Pacífico", "Atún crudo", "Se puede coger con un cubo de agua.");
		put("sardina", "Mar", "Plancton y pececillos", "Pacífico", "Sardina cruda", "Se puede coger con un cubo de agua.");
		put("caballa", "Mar", "Plancton y pececillos", "Pacífico", "Caballa cruda", "Se puede coger con un cubo de agua.");
		put("pez_espada", "Mar", "Plancton y pececillos", "Pacífico", "Pez espada crudo", "Uno de los peces más rápidos.");
		put("pez_luna", "Mar", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "El pez óseo más pesado del mundo.");
		put("pez_leon", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Sus espinas pican y envenenan.");
		put("pez_payaso", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Vive entre las anémonas.");
		put("mero", "Mar", "Plancton y pececillos", "Pacífico", "Mero crudo", "Se puede coger con un cubo de agua.");
		put("trucha", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Trucha cruda", "Se puede coger con un cubo de agua.");
		put("carpa", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Carpa cruda", "Se puede coger con un cubo de agua.");
		put("lucio", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Lucio crudo", "Se puede coger con un cubo de agua.");
		put("perca", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Perca cruda", "Se puede coger con un cubo de agua.");
		put("siluro", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Siluro crudo", "Se puede coger con un cubo de agua.");
		put("pirana", "Ríos de la selva", "Plancton y pececillos", "Agresiva", "Piraña cruda", "Muerde a lo que esté herido en el agua.");
		put("anchoa", "Mar", "Plancton y pececillos", "Pacífico", "Anchoa cruda", "Se puede coger con un cubo de agua.");
		put("lubina", "Mar", "Plancton y pececillos", "Pacífico", "Lubina cruda", "Se puede coger con un cubo de agua.");
		put("dorada", "Mar", "Plancton y pececillos", "Pacífico", "Dorada cruda", "Se puede coger con un cubo de agua.");
		put("merluza", "Mar", "Plancton y pececillos", "Pacífico", "Merluza cruda", "Se puede coger con un cubo de agua.");
		put("rape", "Mar", "Plancton y pececillos", "Pacífico", "Rape crudo", "Atrae a sus presas con una lucecita.");
		put("lenguado", "Mar", "Plancton y pececillos", "Pacífico", "Lenguado crudo", "Se puede coger con un cubo de agua.");
		put("besugo", "Mar", "Plancton y pececillos", "Pacífico", "Besugo crudo", "Se puede coger con un cubo de agua.");
		put("salmonete", "Mar", "Plancton y pececillos", "Pacífico", "Salmonete crudo", "Se puede coger con un cubo de agua.");
		put("pez_cirujano", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("pez_angel", "Ríos de la selva", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("pez_loro", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("barracuda", "Mar", "Plancton y pececillos", "Pacífico", "Barracuda cruda", "Se puede coger con un cubo de agua.");
		put("anguila", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Anguila cruda", "Se puede coger con un cubo de agua.");
		put("esturion", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Esturión crudo", "Se puede coger con un cubo de agua.");
		put("tilapia", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Tilapia cruda", "Se puede coger con un cubo de agua.");
		put("carpin", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("koi", "Ríos y lagos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("betta", "Ríos de la selva", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("guppy", "Ríos de la selva", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("tetra_neon", "Ríos de la selva", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("pez_mariposa", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("pez_volador", "Mar", "Plancton y pececillos", "Pacífico", "Pez volador crudo", "Se puede coger con un cubo de agua.");
		put("arenque", "Mar", "Plancton y pececillos", "Pacífico", "Arenque crudo", "Se puede coger con un cubo de agua.");
		put("rodaballo", "Mar", "Plancton y pececillos", "Pacífico", "Rodaballo crudo", "Se puede coger con un cubo de agua.");
		put("pez_napoleon", "Arrecifes cálidos", "Plancton y pececillos", "Pacífico", "Polvo de hueso", "Se puede coger con un cubo de agua.");
		put("lampuga", "Mar", "Plancton y pececillos", "Pacífico", "Lampuga cruda", "Se puede coger con un cubo de agua.");
		TOTAL = ORDEN.size();
	}
}
