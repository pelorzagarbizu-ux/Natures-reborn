"""Genera CuadernoDatos.java: los textos del cuaderno de naturalista (dónde vive, qué come, carácter, descripción)."""
import os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from datos import ANIMALES, OBJETOS
from peces_base import PECES
from tercera import COMESTIBLES

# id: (vive en, come, carácter, descripción)
D = {
 'erizo': ('Bosques y praderas', 'Gusanos, grillos y bayas', 'Pacífico, domesticable', 'Duerme de día hecho bola y de noche olfatea y escarba. Si le asustan resopla y eriza las púas.'),
 'jabali': ('Bosques y taigas', 'Zanahorias y patatas', 'Neutral', 'Embiste con los colmillos si le molestas.'),
 'tigre': ('Selvas', 'Carne', 'Agresivo', 'El felino más grande. Caza en solitario.'),
 'nutria': ('Ríos', 'Pescado crudo', 'Pacífica, domesticable', 'Flota boca arriba y se come el pez sobre la tripa.'),
 'flamenco': ('Pantanos y manglares', 'Gambas y algas', 'Pacífico', 'Duerme sobre una sola pata.'),
 'koala': ('Selva dispersa y meseta', 'Hojas', 'Pacífico', 'Se abraza a los troncos y duerme casi todo el día.'),
 'jirafa': ('Sabanas', 'Hojas de acacia', 'Pacífica', 'El animal más alto del mundo. Abre las patas para beber, duerme enroscando el cuello y tiene la lengua morada.'),
 'ardilla': ('Bosques y taigas', 'Bellotas y semillas', 'Pacífica', 'Roe bellotas y trepa a toda velocidad.'),
 'foca': ('Playas frías', 'Pescado', 'Pacífica', 'Torpe en tierra, muy ágil nadando.'),
 'tortuga_gigante': ('Playas', 'Hierba y frutas', 'Pacífica', 'Puede vivir más de cien años. Se esconde en su caparazón.'),
 'bisonte': ('Llanuras', 'Hierba', 'Neutral', 'Va en manadas; si cargan, apártate. Se revuelca en la tierra, barre la nieve con la cabeza y, muy raras veces, nace blanco.'),
 'hipopotamo': ('Pantanos', 'Hierba', 'Neutral', 'Pasta, chapotea, duerme y hace girar la cola para marcar territorio. Mucho más peligroso de lo que parece.'),
 'tejon': ('Bosques', 'Gusanos y raíces', 'Neutral', 'Excava madrigueras y se defiende con fiereza.'),
 'alce': ('Taigas', 'Hojas y trigo', 'Neutral', 'Enorme; brama y carga con sus astas. Bucea a por plantas, se rasca las astas en los árboles y alguno nace blanco.'),
 'aguila': ('Montañas', 'Conejos y gallinas', 'Neutral, domesticable', 'Caza en picado. Con un guante se posa en tu brazo.'),
 'mofeta': ('Bosques y llanuras', 'Insectos y bayas', 'Pacífica', 'Si la asustas, suelta un olor horrible.'),
 'oso_pardo': ('Taigas', 'Salmón y bayas', 'Agresivo', 'Pesca, escarba, se rasca la espalda en los árboles y se pone de pie.'),
 'leopardo_nieves': ('Cumbres nevadas', 'Carne', 'Neutral', 'Su larga cola le abriga y le ayuda a saltar.'),
 'serpiente': ('Desiertos y badlands', 'Ratones y conejos', 'Agresiva', 'Avisa con el cascabel antes de morder.'),
 'lobo_artico': ('Llanuras nevadas', 'Carne', 'Neutral', 'Caza en manada y aúlla a la luna.'),
 'calamar_gigante': ('Océano profundo', 'Peces', 'Neutral', 'Vive en las profundidades; sus ojos son enormes.'),
 'komodo': ('Selva y sabana', 'Carne', 'Agresivo', 'El lagarto más grande. Su mordisco es venenoso.'),
 'castor': ('Ríos', 'Palos y corteza', 'Neutral', 'Construye presas y las repara de noche.'),
 'leon': ('Sabanas', 'Carne', 'Agresivo', 'Vive en manada. Los machos tienen melena.'),
 'cebra': ('Sabanas', 'Hierba', 'Pacífica', 'Huye en manada y da coces. Cada especie tiene sus rayas; se revuelca en el polvo, se acicala con otra y duerme de pie.'),
 'elefante': ('Sabanas', 'Hierba y frutas', 'Neutral', 'Come hierba con la trompa, se ducha, se echa polvo encima y abanica las orejas. Lanza por los aires.'),
 'rinoceronte': ('Sabanas', 'Hierba', 'Neutral', 'Pasta, se reboza en el barro, se lima el cuerno y duerme tumbado. Si le atacas, carga en línea recta.'),
 'guepardo': ('Sabanas', 'Conejos', 'Agresivo de día', 'El más rápido, pero solo unos segundos.'),
 'suricata': ('Desiertos', 'Grillos', 'Pacífica, domesticable', 'Siempre hay una de guardia, de pie.'),
 'escorpion': ('Desiertos', 'Insectos', 'Agresivo', 'Se entierra en la arena. Su aguijón envenena.'),
 'gorila': ('Selvas', 'Frutas y hojas', 'Neutral', 'Se golpea el pecho para avisar, se asea, se hace un nido de ramas, duerme y se pone de pie a otear.'),
 'perezoso': ('Selvas', 'Hojas', 'Pacífico', 'Cuelga boca abajo de las ramas, muy despacio.'),
 'tucan': ('Selvas', 'Bayas', 'Pacífico, domesticable', 'Su pico es enorme y ligero. Se posa en tu hombro.'),
 'camaleon': ('Selvas', 'Grillos', 'Pacífico, domesticable', 'Cambia de color según el suelo.'),
 'cocodrilo': ('Pantanos', 'Carne', 'Agresivo', 'Embosca desde el agua con el giro mortal.'),
 'capibara': ('Ríos y pantanos', 'Sandía', 'Pacífica, domesticable', 'Tan tranquila que otros animales se le suben encima.'),
 'ornitorrinco': ('Ríos', 'Gusanos', 'Neutral', 'Pone huevos y tiene un espolón venenoso.'),
 'tiburon': ('Océanos', 'Peces y carne', 'Agresivo', 'Huele la sangre desde muy lejos.'),
 'pulpo': ('Océanos templados', 'Cangrejos y peces', 'Neutral', 'Se camufla y suelta tinta que ciega.'),
 'pinguino': ('Playas nevadas', 'Pescado', 'Pacífico', 'Se desliza sobre la tripa por el hielo.'),
 'morsa': ('Costas frías', 'Almejas', 'Neutral', 'Vive en colonias y duerme la siesta amontonada.'),
 'mapache': ('Bosques', 'Huevos y frutas', 'Neutral, domesticable', 'Lava la comida antes de comer. Te trae cosas.'),
 'pinguino_macaroni': ('Costas rocosas', 'Salmón', 'Pacífico, domesticable', 'Tiene cejas amarillas y avisa de peligros.'),
 'panda_rojo': ('Bambú y cerezos', 'Bambú', 'Pacífico, domesticable', 'Se te sube al cuello como una bufanda.'),
 'lince': ('Bosques y praderas', 'Conejos', 'Neutral', 'Acecha agachado y salta sobre su presa. Muy escaso.'),
 'reno': ('Nieve y taigas', 'Trigo y musgo', 'Pacífico', 'Escarba la nieve para comer. Alguno tiene la nariz roja...'),
 'hiena': ('Sabanas', 'Carne y huesos', 'Neutral', 'Vive en clanes y se ríe al cazar.'),
 'pavo_real': ('Selvas', 'Semillas', 'Pacífico, domesticable', 'El macho abre su cola en abanico.'),
 'buho': ('Bosques oscuros', 'Conejos', 'Neutral, domesticable', 'Duerme de día y gira la cabeza casi del todo.'),
 'oso_hormiguero': ('Sabana y selva', 'Grillos y gusanos', 'Neutral', 'Saca su lengua larguísima para comer hormigas.'),
 'oso_polar': ('Nieve y hielo', 'Focas y pescado', 'Neutral', 'Gran nadador. Acecha focas junto al agua y se revuelca en la nieve para limpiarse. Cuidado con las osas con crías.'),
 'jaguar': ('Selvas', 'Carne', 'Agresivo de noche', 'Nada muy bien y caza hasta cocodrilos. Algunos son negros.'),
 'avestruz': ('Sabanas y desiertos', 'Trigo', 'Neutral, domesticable', 'El ave más grande. Con silla se puede montar.'),
 'manta_raya': ('Océanos cálidos', 'Plancton', 'Pacífica', 'Planea bajo el agua y a veces salta fuera.'),
}
HAB = {}
for i in ['atun','sardina','caballa','pez_espada','pez_luna','mero','anchoa','lubina','dorada','merluza','rape','lenguado','besugo','salmonete','barracuda','arenque','rodaballo','pez_volador','lampuga']: HAB[i]='Mar'
for i in ['pez_leon','pez_payaso','pez_cirujano','pez_loro','pez_mariposa','pez_napoleon']: HAB[i]='Arrecifes cálidos'
for i in ['trucha','carpa','lucio','perca','siluro','anguila','esturion','tilapia','koi','carpin']: HAB[i]='Ríos y lagos'
HAB['pez_ciego']=HAB['gamba_ciega']='Lagos de cuevas frondosas y de goteras'
for i in ['pirana','betta','guppy','tetra_neon','pez_angel']: HAB[i]='Ríos de la selva'
for i in PECES:
    especial = {'pirana': 'Muerde a lo que esté herido en el agua.', 'pez_leon': 'Sus espinas pican y envenenan.',
                'pez_payaso': 'Vive entre las anémonas.', 'pez_espada': 'Uno de los peces más rápidos.',
                'pez_luna': 'El pez óseo más pesado del mundo.', 'rape': 'Atrae a sus presas con una lucecita.'}.get(i, 'Se puede coger con un cubo de agua.')
    D[i] = (HAB[i], 'Plancton y pececillos', 'Pacífico' if i != 'pirana' else 'Agresiva', especial)

import cuarta as _c4
D.update(_c4.CUADERNO)
import quinta as _c5
D.update(_c5.CUADERNO)


from cuaderno_en import EN, HAB_EN, ESPECIAL_EN, PEZ_GENERICO_EN, COME_PEZ_EN, NOMBRES_VANILLA
EN.update(_c5.CUADERNO_EN)
for _i in PECES:
    EN[_i] = (HAB_EN[HAB[_i]], COME_PEZ_EN, 'Passive' if _i != 'pirana' else 'Hostile', ESPECIAL_EN.get(_i, PEZ_GENERICO_EN))
assert set(EN) >= set(ANIMALES), sorted(set(ANIMALES) - set(EN))


def nombre(o, en=False):
    if o.startswith('minecraft:'):
        par = NOMBRES_VANILLA.get(o)
        return par[1 if en else 0] if par else o.split(':')[1]
    return OBJETOS[o][1 if en else 0]


CAMPOS = ('vive', 'come', 'caracter', 'suelta', 'texto')


def textos():
    """Claves de idioma del cuaderno: (es, en)."""
    es = {'animales.cuaderno.vive': 'Vive en: ', 'animales.cuaderno.come': 'Come: ',
          'animales.cuaderno.caracter': 'Carácter: ', 'animales.cuaderno.suelta': 'Suelta: '}
    en = {'animales.cuaderno.vive': 'Lives in: ', 'animales.cuaderno.come': 'Eats: ',
          'animales.cuaderno.caracter': 'Temper: ', 'animales.cuaderno.suelta': 'Drops: '}
    for i, (n_es, n_en, c1, c2, botin) in ANIMALES.items():
        v, c, car, des = D[i]
        ve, ce, care, dese = EN[i]
        su_es = ', '.join(nombre(o) for o, *_ in botin) or 'Nada'
        su_en = ', '.join(nombre(o, True) for o, *_ in botin) or 'Nothing'
        for campo, a, b in zip(CAMPOS, (v, c, car, su_es, des), (ve, ce, care, su_en, dese)):
            es['animales.cuaderno.%s.%s' % (i, campo)] = a
            en['animales.cuaderno.%s.%s' % (i, campo)] = b
    return es, en


filas = ['\t\tORDEN.add("%s");' % i for i in ANIMALES]
java = '''package es.animales.item;

import java.util.ArrayList;
import java.util.List;

/** Orden de las fichas del cuaderno de naturalista; los textos están en los idiomas (GENERADO por tools/gen/cuaderno.py). */
public final class CuadernoDatos {
	public static final List<String> ORDEN = new ArrayList<>();
	public static final int TOTAL;

	private CuadernoDatos() {}

	static {
%s
		TOTAL = ORDEN.size();
	}
}
''' % '\n'.join(filas)
if __name__ == '__main__':
    raiz = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
    open(os.path.join(raiz, 'src/main/java/es/animales/item/CuadernoDatos.java'), 'w').write(java)
    print(len(filas))
