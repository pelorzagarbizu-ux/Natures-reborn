"""Cuarta tanda: datos de los 40 animales nuevos (nombres, huevos, botín), sus objetos, iconos, recetas y etiquetas.
datos.py lo mezcla con lo anterior al importarse."""

# id: (nombre es, nombre en, color huevo 1, color huevo 2, botín [(objeto, min, max, saqueo)])
ANIMALES = {
    'orangutan': ('Orangután', 'Orangutan', 'b0521e', '4a3a34', [('minecraft:apple', 0, 1, 1)]),
    'chimpance': ('Chimpancé', 'Chimpanzee', '1e1a18', 'c8a08a', [('minecraft:stick', 0, 2, 1)]),
    'lemur': ('Lémur de cola anillada', 'Ring-tailed Lemur', '8a8682', '141212', []),
    'okapi': ('Okapi', 'Okapi', '4a2418', 'f0e8dc', [('minecraft:leather', 0, 2, 1)]),
    'tapir': ('Tapir', 'Tapir', '1c1a1c', 'ece8e2', [('minecraft:leather', 0, 2, 1), ('minecraft:porkchop', 1, 2, 1)]),
    'nu': ('Ñu', 'Wildebeest', '6c6c70', '1c1a1a', [('minecraft:leather', 0, 2, 1), ('minecraft:beef', 1, 2, 1)]),
    'bufalo': ('Búfalo cafre', 'Cape Buffalo', '2a2624', '7a7066', [('minecraft:leather', 1, 3, 1), ('minecraft:beef', 1, 3, 1)]),
    'gacela': ('Gacela de Thomson', 'Thomson\'s Gazelle', 'c48a4e', '1a1412', [('carne_ciervo', 1, 1, 1), ('minecraft:leather', 0, 1, 1)]),
    'ciervo': ('Ciervo rojo', 'Red Deer', '8a4a2a', 'e0cca8', [('carne_ciervo', 1, 3, 1), ('asta_ciervo', 0, 1, 0), ('minecraft:leather', 0, 2, 1)]),
    'cabra_montes': ('Cabra montés', 'Iberian Ibex', '8a7458', '2a2420', [('minecraft:mutton', 1, 2, 1), ('minecraft:leather', 0, 1, 1)]),
    'yak': ('Yak', 'Yak', '2a221e', 'e8e0cc', [('lana_yak', 1, 3, 1), ('minecraft:beef', 1, 3, 1)]),
    'lobo_iberico': ('Lobo ibérico', 'Iberian Wolf', '8a7a64', '2a2420', [('piel_lobo', 0, 1, 1), ('minecraft:bone', 0, 2, 1)]),
    'puma': ('Puma', 'Cougar', 'b88a5a', 'f0e6d8', [('piel_puma', 0, 1, 1)]),
    'caracal': ('Caracal', 'Caracal', 'b87a4a', '141010', [('minecraft:leather', 0, 1, 1)]),
    'fenec': ('Fénec', 'Fennec Fox', 'e8cc9c', 'f0c4b0', []),
    'pangolin': ('Pangolín', 'Pangolin', '7a6444', 'c8b0a0', [('escama_pangolin', 1, 3, 1)]),
    'puercoespin': ('Puercoespín', 'Crested Porcupine', '1e1a18', 'f0ece4', [('pua_puercoespin', 1, 4, 1)]),
    'demonio_tasmania': ('Demonio de Tasmania', 'Tasmanian Devil', '1a1616', 'f0ece4', [('minecraft:bone', 0, 2, 1)]),
    'wombat': ('Wombat', 'Wombat', '7a6a5a', '3a302a', [('minecraft:leather', 0, 1, 1)]),
    'equidna': ('Equidna', 'Echidna', '4a3a2a', 'e8d8a0', []),
    'tejon_miel': ('Tejón de miel', 'Honey Badger', '1a1818', 'd8d4cc', [('minecraft:leather', 0, 1, 1)]),
    'marmota': ('Marmota', 'Alpine Marmot', '8a6e50', 'd8ccb8', [('minecraft:rabbit_hide', 0, 1, 1)]),
    'liebre_artica': ('Liebre ártica', 'Arctic Hare', 'f4f2ee', '1a1616', [('minecraft:rabbit', 0, 1, 1), ('minecraft:rabbit_hide', 0, 1, 1)]),
    'kiwi': ('Kiwi', 'Kiwi', '7a5c3e', 'c8b8a0', [('minecraft:feather', 0, 1, 1)]),
    'casuario': ('Casuario', 'Cassowary', '141214', '2a6ac8', [('minecraft:feather', 1, 2, 1), ('minecraft:chicken', 1, 2, 1)]),
    'pelicano': ('Pelícano', 'Pelican', 'f4ece8', 'e8c040', [('minecraft:feather', 0, 2, 1), ('minecraft:cod', 0, 1, 0)]),
    'ciguena': ('Cigüeña blanca', 'White Stork', 'f8f6f2', 'd83a2a', [('minecraft:feather', 0, 2, 1)]),
    'condor': ('Cóndor andino', 'Andean Condor', '161416', 'e8e4e0', [('pluma_condor', 0, 2, 1)]),
    'frailecillo': ('Frailecillo', 'Atlantic Puffin', '1a1818', 'e84a20', [('minecraft:feather', 0, 1, 1), ('minecraft:cod', 0, 1, 0)]),
    'colibri': ('Colibrí', 'Hummingbird', '2a8a4a', 'e81a3a', []),
    'martin_pescador': ('Martín pescador', 'Kingfisher', '1a8ab8', 'e8782a', [('minecraft:feather', 0, 1, 0)]),
    'cisne': ('Cisne', 'Mute Swan', 'fcfcfa', 'e87a2a', [('pluma_cisne', 0, 2, 1)]),
    'iguana_marina': ('Iguana marina', 'Marine Iguana', '2a2a2a', '8a3a2a', [('minecraft:leather', 0, 1, 1)]),
    'anaconda': ('Anaconda', 'Green Anaconda', '4a5a2a', '141a0a', [('piel_serpiente', 0, 2, 1)]),
    'cobra': ('Cobra real', 'King Cobra', '5a5032', 'e8d8a0', [('piel_serpiente', 0, 1, 1)]),
    'orca': ('Orca', 'Orca', '0e0e10', 'f4f4f2', [('minecraft:cod', 1, 3, 1)]),
    'ballena': ('Ballena jorobada', 'Humpback Whale', '2a323a', 'e8e8e4', [('minecraft:cod', 2, 5, 1), ('minecraft:prismarine_crystals', 0, 2, 0)]),
    'narval': ('Narval', 'Narwhal', '6a6e72', 'f0ead8', [('colmillo_narval', 0, 1, 0), ('minecraft:cod', 0, 2, 1)]),
    'medusa': ('Medusa', 'Moon Jellyfish', 'b8c4f0', 'e89ac8', [('gelatina_medusa', 0, 2, 1)]),
    'cangrejo': ('Cangrejo', 'Rock Crab', 'c84a2a', '1a1010', [('pinza_cangrejo', 0, 1, 1), ('carne_cangrejo', 1, 1, 1)]),
}

OBJETOS = {
    'lana_yak': ('Lana de yak', 'Yak Wool', 'piel', ('3a2e28', '5a4a40', '2a221e'), None),
    'carne_ciervo': ('Carne de ciervo', 'Raw Venison', 'carne', ('a23a3a', 'efd2c2'), (3, 0.3)),
    'carne_ciervo_cocinada': ('Filete de ciervo', 'Venison Steak', 'carne', ('7c3e26', 'd0a070'), (8, 0.8)),
    'asta_ciervo': ('Asta de ciervo', 'Deer Antler', 'asta', ('8a7458', 'e8dcc4'), None),
    'piel_puma': ('Piel de puma', 'Cougar Pelt', 'piel', ('b88a5a', 'f0e6d8', 'a8784a'), None),
    'escama_pangolin': ('Escama de pangolín', 'Pangolin Scale', 'escama', ('7a6444', '4a3a26'), None),
    'pua_puercoespin': ('Púa de puercoespín', 'Porcupine Quill', 'puas', ('f0ece4', '1e1a18'), None),
    'pluma_condor': ('Pluma de cóndor', 'Condor Feather', 'pluma', ('161416', 'e8e4e0'), None),
    'pluma_cisne': ('Pluma de cisne', 'Swan Feather', 'pluma', ('fcfcfa', 'd8d8d0'), None),
    'colmillo_narval': ('Colmillo de narval', 'Narwhal Tusk', 'colmillo', ('f0ead8', 'c8bca0'), None),
    'gelatina_medusa': ('Gelatina de medusa', 'Jellyfish Jelly', 'tinta', ('b8c4f0', 'e89ac8'), None),
    'pinza_cangrejo': ('Pinza de cangrejo', 'Crab Claw', 'colmillo', ('c84a2a', '1a1010'), None),
    'carne_cangrejo': ('Carne de cangrejo', 'Raw Crab Meat', 'carne', ('e8a090', 'f8e8e0'), (2, 0.2)),
    'carne_cangrejo_cocinada': ('Cangrejo cocido', 'Cooked Crab', 'carne', ('e86a3a', 'f8d8c0'), (6, 0.7)),
    'caca_wombat': ('Caca cúbica de wombat', 'Wombat Cube', 'piel', ('5a4630', '3a2e20', '6a563e'), None),
}


def iconos_extra(P, OBJ, _n):
    P['cubito'] = _n([
        "................",
        "................",
        "................",
        "................",
        ".....hhhhhh.....",
        "....h111111k....",
        "....1111111k....",
        "....1121111k....",
        "....1111121k....",
        "....1111111k....",
        "....1211111k....",
        "....kkkkkkkk....",
        "................",
        "................",
        "................",
        "................"])
    OBJ['lana_yak'] = ('piel', ('3a2e28', '5a4a40', '2a221e'), [('pelo', None, 0)])
    OBJ['carne_ciervo'] = ('carne', ('a23a3a', 'efd2c2', 'ece6d6'), [('marmol', 'efd2c2', 0)])
    OBJ['carne_ciervo_cocinada'] = ('carne', ('7c3e26', 'd0a070', 'ece6d6'), [('parrilla', '3e1c0c', 0)])
    OBJ['asta_ciervo'] = ('asta', ('8a7458', 'e8dcc4', '5a4a38'), ())
    OBJ['piel_puma'] = ('piel', ('b88a5a', 'a8784a', 'f0e6d8'), [('pelo', None, 0)])
    OBJ['escama_pangolin'] = ('escama', ('7a6444', '9a8458', '4a3a26'), [('placas', '4a3a26', 0)])
    OBJ['pua_puercoespin'] = ('puas', ('f0ece4', '1e1a18', 'c8c4bc'), ())
    OBJ['pluma_condor'] = ('pluma', ('161416', '2a282a', 'e8e4e0'), [('plumas', '3a383a', 0)])
    OBJ['pluma_cisne'] = ('pluma', ('fcfcfa', 'e0e0d8', 'f0f0ea'), [('plumas', 'd0d0c8', 0)])
    OBJ['colmillo_narval'] = ('colmillo', ('f0ead8', 'c8bca0', 'fffaf0'), [('rayas', 'c8bca0', 0)])
    OBJ['gelatina_medusa'] = ('tinta', ('b8c4f0', 'e89ac8', 'd8e0ff'), ())
    OBJ['pinza_cangrejo'] = ('colmillo', ('c84a2a', 'e86a3a', '1a1010'), ())
    OBJ['carne_cangrejo'] = ('carne', ('e8a090', 'f8e8e0', 'f0d0c8'), [('marmol', 'f8e8e0', 0)])
    OBJ['carne_cangrejo_cocinada'] = ('carne', ('e86a3a', 'f8d8c0', 'f0c0a0'), ())
    OBJ['caca_wombat'] = ('cubito', ('6a5438', '8a7050', '3a2e20'), ())


def recetas(R, coccion, receta_libre, receta_forma):
    for crudo, asado in (('carne_ciervo', 'carne_ciervo_cocinada'), ('carne_cangrejo', 'carne_cangrejo_cocinada')):
        R[asado] = coccion('smelting', 'animales:' + crudo, 'animales:' + asado)
        R[asado + '_ahumador'] = coccion('smoking', 'animales:' + crudo, 'animales:' + asado, tiempo=100)
        R[asado + '_hoguera'] = coccion('campfire_cooking', 'animales:' + crudo, 'animales:' + asado, tiempo=600)
    R['lana_yak_a_lana'] = receta_libre(['animales:lana_yak', 'animales:lana_yak'], 'minecraft:brown_wool')
    R['escamas_de_pangolin'] = receta_libre(['animales:escama_pangolin'] * 4 + ['minecraft:leather'], 'animales:escamas_curtidas')
    R['flecha_puercoespin'] = receta_forma(['F', 'S', 'P'], {'F': 'minecraft:flint', 'S': 'minecraft:stick',
                                                             'P': 'animales:pua_puercoespin'}, 'minecraft:arrow', 4)
    R['tridente_narval'] = receta_forma([' NN', ' SN', 'S  '], {'N': 'animales:colmillo_narval', 'S': 'minecraft:prismarine_shard'},
                                        'minecraft:trident')
    R['gelatina_a_slime'] = receta_libre(['animales:gelatina_medusa', 'animales:gelatina_medusa'], 'minecraft:slime_ball')
    R['abono_guano'] = receta_libre(['animales:guano'], 'minecraft:bone_meal', 2)
    R['hilo_de_cueva'] = receta_libre(['animales:seda_cueva', 'animales:seda_cueva'], 'minecraft:string', 3)
    R['abono_wombat'] = receta_libre(['animales:caca_wombat'], 'minecraft:bone_meal', 4)
    R['asta_ciervo_a_hueso'] = receta_libre(['animales:asta_ciervo'], 'minecraft:bone_meal', 6)
    R['pinza_a_harina'] = receta_libre(['animales:pinza_cangrejo'], 'minecraft:bone_meal', 3)


def etiquetas(D, MC, escribir):
    import os
    escribir(os.path.join(MC, 'tags/entity_type/can_equip_saddle.json'), {'replace': False, 'values': ['animales:avestruz', 'animales:yak']})


TEXTOS = {
    'entity.animales.ciervo_hembra': ('Cierva', 'Red Deer Hind'),
}

# vive en, come, carácter, descripción (para el cuaderno de naturalista)
CUADERNO = {
 'orangutan': ('Selvas', 'Fruta', 'Neutral', 'Trepa por los árboles y se tapa de la lluvia con una hoja enorme.'),
 'chimpance': ('Selvas', 'Fruta', 'Neutral, en grupo', 'Pesca termitas con un palito y te tira palos si le molestas.'),
 'lemur': ('Selvas', 'Bayas y fruta', 'Pacífico, domesticable', 'Toma el sol con los brazos abiertos y salta de lado.'),
 'okapi': ('Selva', 'Fruta y bayas', 'Pacífico, muy tímido', 'Pariente de la jirafa. Se limpia las orejas con la lengua.'),
 'tapir': ('Selva y manglares', 'Sandía y fruta', 'Pacífico', 'Le encanta bañarse. Su trompa no para quieta.'),
 'nu': ('Sabanas', 'Trigo', 'Pacífico', 'Viaja en manadas enormes todas en la misma dirección.'),
 'bufalo': ('Sabanas', 'Trigo', 'Neutral', 'Si atacas a uno, carga toda la manada.'),
 'gacela': ('Sabanas', 'Trigo', 'Pacífica', 'Huye dando brincos con las patas tiesas.'),
 'ciervo': ('Bosques', 'Trigo y manzanas', 'Neutral', 'Los machos braman y luchan con sus astas. Las ciervas no tienen.'),
 'cabra_montes': ('Colinas y picos', 'Trigo', 'Neutral', 'Trepa por paredes de roca casi verticales.'),
 'yak': ('Laderas nevadas', 'Trigo y heno', 'Pacífico, domesticable', 'Da leche y lana. Con silla se puede montar.'),
 'lobo_iberico': ('Bosques y praderas', 'Carne', 'Neutral, en manada', 'Caza en manada y aúlla de noche.'),
 'puma': ('Montañas y badlands', 'Conejos y cordero', 'Neutral', 'Acecha y da saltos enormes.'),
 'caracal': ('Desierto y sabana', 'Pollos y conejos', 'Neutral', 'Salta en vertical y caza pájaros al vuelo.'),
 'fenec': ('Desiertos', 'Grillos y gusanos', 'Pacífico, domesticable', 'Orejas gigantes. Excava y a veces encuentra grillos.'),
 'pangolin': ('Sabana y selva', 'Grillos y gusanos', 'Pacífico', 'Se enrolla en una bola acorazada si alguien corre hacia él.'),
 'puercoespin': ('Sabanas y bosques', 'Manzanas y zanahorias', 'Neutral', 'Eriza las púas: quien lo toque se pincha.'),
 'demonio_tasmania': ('Bosques oscuros', 'Huesos y carne', 'Neutral', 'Chilla muy fuerte y se come hasta los huesos.'),
 'wombat': ('Mesetas', 'Trigo y zanahorias', 'Pacífico', 'Cava madrigueras y hace cacas en forma de cubo.'),
 'equidna': ('Mesetas y selva', 'Grillos y gusanos', 'Pacífica', 'Pone huevos. Si se asusta se entierra.'),
 'tejon_miel': ('Sabanas', 'Miel', 'Neutral, sin miedo', 'Asalta colmenas y el veneno no le afecta.'),
 'marmota': ('Prados y montañas', 'Zanahorias y hierba', 'Pacífica', 'Silba para avisar a las demás si te ve.'),
 'liebre_artica': ('Nieve', 'Zanahorias', 'Pacífica', 'Blanca en la nieve y parda fuera de ella.'),
 'kiwi': ('Bosques', 'Gusanos', 'Pacífico, domesticable', 'No vuela. Duerme de día y busca gusanos de noche.'),
 'casuario': ('Selvas', 'Fruta', 'Neutral', 'El ave más peligrosa: patadas con uña de daga.'),
 'pelicano': ('Playas y manglares', 'Pescado', 'Pacífico', 'Pesca con la bolsa de su pico.'),
 'ciguena': ('Llanuras', 'Grillos', 'Pacífica', 'Crotora castañeteando el pico.'),
 'condor': ('Montañas', 'Carne podrida', 'Neutral', 'Planea en círculos muy alto, casi sin aletear.'),
 'frailecillo': ('Costas rocosas', 'Pescado', 'Pacífico', 'Lleva varios peces a la vez en el pico.'),
 'colibri': ('Bosques de flores y prados', 'Néctar de flores', 'Pacífico', 'Se queda quieto en el aire y hace brotar flores.'),
 'martin_pescador': ('Ríos', 'Peces', 'Pacífico', 'Se lanza en picado al agua a por peces.'),
 'cisne': ('Ríos y pantanos', 'Semillas y pan', 'Neutral', 'Defiende a sus crías arqueando las alas.'),
 'iguana_marina': ('Playas', 'Algas', 'Pacífica', 'Nada en el mar y estornuda sal.'),
 'anaconda': ('Pantanos y selvas', 'Conejos y pollos', 'Neutral', 'Se enrosca y aprieta a su presa.'),
 'cobra': ('Selva y sabana', 'Conejos y pollos', 'Neutral', 'Se alza y abre la capucha. Su mordisco envenena.'),
 'orca': ('Océanos fríos', 'Peces, focas y pingüinos', 'Neutral, en grupo', 'Caza en grupo y hace olas para tirar a sus presas.'),
 'ballena': ('Océano profundo', 'Plancton', 'Pacífica', 'Canta, resopla y salta fuera del agua.'),
 'narval': ('Océanos helados', 'Peces', 'Neutral', 'Su colmillo en espiral mide como dos personas.'),
 'medusa': ('Océanos', 'Plancton', 'Pacífica', 'Brilla en la oscuridad. Si la tocas, pica.'),
 'cangrejo': ('Playas y rocas', 'Algas y pescado', 'Neutral', 'Anda de lado y amenaza con las pinzas.'),
}
