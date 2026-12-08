"""Datos de cada animal y de cada objeto que sueltan. De aquí salen los nombres (es/en),
los huevos, los iconos de los objetos y las tablas de botín.

Botín: (objeto, mínimo, máximo, extra_por_saqueo). Objetos sin espacio de nombres son de este mod.
"""

ANIMALES = {
    # id: (nombre_es, nombre_en, color_huevo, color_motas, botin)
    'erizo': ('Erizo', 'Hedgehog', '6b4c34', 'eadbbd', [('puas_erizo', 0, 2, 1)]),
    'jabali': ('Jabalí', 'Wild Boar', '4a3b2e', 'eee3c8', [('carne_jabali', 1, 3, 1), ('colmillo_jabali', 0, 1, 1)]),
    'tigre': ('Tigre', 'Tiger', 'e07a1f', '1c1410', [('piel_tigre', 0, 1, 1)]),
    'nutria': ('Nutria', 'Otter', '6a4a30', 'c9a27c', [('minecraft:cod', 0, 1, 0), ('bigote_nutria', 0, 1, 1)]),
    'flamenco': ('Flamenco', 'Flamingo', 'f08aa0', '2a2a2a', [('pluma_flamenco', 0, 2, 1)]),
    'koala': ('Koala', 'Koala', '8f9396', 'f2f0ea', []),
    'canguro': ('Canguro', 'Kangaroo', 'b07a4a', 'ead2b0', [('piel_canguro', 0, 2, 1)]),
    'jirafa': ('Jirafa', 'Giraffe', 'e2b65c', '8a4a1e', [('minecraft:leather', 1, 3, 1)]),
    'ardilla': ('Ardilla roja', 'Red Squirrel', 'b5461c', 'f2e3c8', [('bellota', 0, 1, 1)]),
    'foca': ('Foca', 'Seal', '7c7f86', 'cfd2d6', [('minecraft:cod', 0, 2, 1)]),
    'tortuga_gigante': ('Tortuga gigante', 'Giant Tortoise', '6d5b3e', '3e3426', [('trozo_caparazon', 1, 2, 1)]),
    'bisonte': ('Bisonte', 'Bison', '4a3020', '2a1a10', [('carne_bisonte', 1, 3, 1), ('minecraft:leather', 1, 2, 1)]),
    'hipopotamo': ('Hipopótamo', 'Hippopotamus', '7f6c74', 'd99a9c', [('minecraft:leather', 1, 3, 1)]),
    'tejon': ('Tejón', 'Badger', '3a3a3a', 'f0f0f0', [('minecraft:leather', 0, 1, 1)]),
    'alce': ('Alce', 'Moose', '4a3426', 'c7b08a', [('carne_alce', 1, 3, 1), ('asta_alce', 0, 1, 0)]),
    'aguila': ('Águila real', 'Golden Eagle', '5a3f26', 'e3c06a', [('pluma_aguila', 0, 2, 1)]),
    'mofeta': ('Mofeta', 'Skunk', '1e1e22', 'f2f2f2', []),
    'oso_pardo': ('Oso pardo', 'Brown Bear', '5b3a22', '3a2414', [('piel_oso', 0, 1, 1), ('minecraft:salmon', 0, 2, 1)]),
    'leopardo_nieves': ('Leopardo de las nieves', 'Snow Leopard', 'd9d6cc', '4a4a4a', [('piel_leopardo', 0, 1, 1)]),
    'serpiente': ('Serpiente de cascabel', 'Rattlesnake', 'b39a6a', '5a4026', [('piel_serpiente', 0, 1, 1)]),
    'lobo_artico': ('Lobo ártico', 'Arctic Wolf', 'eeeeea', 'b9c3c9', [('piel_lobo', 0, 1, 1)]),
    'calamar_gigante': ('Calamar gigante', 'Giant Squid', '9c2f2a', 'e88a6e', [('minecraft:ink_sac', 2, 5, 2), ('tentaculo_calamar', 1, 2, 1)]),
    'komodo': ('Dragón de Komodo', 'Komodo Dragon', '5d5a45', 'a8a07a', [('escama_komodo', 0, 2, 1)]),
    # ---- segunda tanda ----
    'castor': ('Castor', 'Beaver', '6b4630', '2b2622', [('diente_castor', 0, 1, 1), ('minecraft:stick', 0, 2, 1)]),
    'leon': ('León', 'Lion', 'c99a55', '4e3016', [('piel_leon', 0, 1, 1)]),
    'cebra': ('Cebra', 'Zebra', 'f1eee6', '1d1a1a', [('piel_cebra', 0, 1, 1)]),
    'elefante': ('Elefante', 'Elephant', '8a8580', 'b98a86', [('piel_elefante', 1, 2, 1)]),
    'rinoceronte': ('Rinoceronte', 'Rhinoceros', '7d7872', 'c3b597', [('piel_rinoceronte', 1, 2, 1)]),
    'guepardo': ('Guepardo', 'Cheetah', 'd9a856', '17120e', [('piel_guepardo', 0, 1, 1)]),
    'suricata': ('Suricata', 'Meerkat', 'b49c76', '5e4a34', []),
    'escorpion': ('Escorpión', 'Scorpion', 'c99b4c', '2a1c10', [('aguijon_escorpion', 0, 1, 1)]),
    'gorila': ('Gorila', 'Gorilla', '1d1c1f', 'aaa59d', []),
    'perezoso': ('Perezoso', 'Sloth', '8b7d68', 'e5dcc6', []),
    'tucan': ('Tucán', 'Toucan', '16161a', 'ee7d1d', [('pluma_tucan', 0, 2, 1)]),
    'camaleon': ('Camaleón', 'Chameleon', '8fc35a', 'e6efd6', []),
    'cocodrilo': ('Cocodrilo', 'Crocodile', '5c6a3a', 'cdc59a', [('escama_cocodrilo', 0, 2, 1), ('carne_cocodrilo', 1, 2, 1)]),
    'capibara': ('Capibara', 'Capybara', '8c5e3a', '3b2a20', [('minecraft:leather', 0, 1, 1)]),
    'ornitorrinco': ('Ornitorrinco', 'Platypus', '6a4a32', '4d5662', []),
    'tiburon': ('Tiburón blanco', 'Great White Shark', '6c7a86', 'eef0ee', [('diente_tiburon', 0, 2, 1)]),
    'pulpo': ('Pulpo', 'Octopus', 'c4553a', 'f0c6aa', [('tinta_pulpo', 1, 3, 1)]),
    'pinguino': ('Pingüino emperador', 'Emperor Penguin', '1b1e26', 'f2d98a', [('minecraft:feather', 0, 2, 1)]),
    'morsa': ('Morsa', 'Walrus', 'b48469', 'efe5cc', [('piel_morsa', 0, 1, 1), ('colmillo_morsa', 0, 1, 0)]),
    'mapache': ('Mapache', 'Raccoon', '8a8580', '1a1818', []),
    'pinguino_macaroni': ('Pingüino macaroni', 'Macaroni Penguin', '17181d', 'f0a224', [('minecraft:feather', 0, 1, 1)]),
    'panda_rojo': ('Panda rojo', 'Red Panda', 'c4561c', 'f4ece0', []),
}

OBJETOS = {
    # id: (nombre_es, nombre_en, plantilla, colores, comida(nutricion, saturacion) o None)
    'puas_erizo': ('Púas de erizo', 'Hedgehog Quills', 'puas', ('eadbbd', '4b3424'), None),
    'carne_jabali': ('Carne de jabalí', 'Raw Boar Meat', 'carne', ('b8524d', 'f1d7c8'), (3, 0.3)),
    'colmillo_jabali': ('Colmillo de jabalí', 'Boar Tusk', 'colmillo', ('eee3c8', 'b9a983'), None),
    'piel_tigre': ('Piel de tigre', 'Tiger Pelt', 'piel', ('e07a1f', '1c1410', 'f4ead8'), None),
    'pluma_flamenco': ('Pluma de flamenco', 'Flamingo Feather', 'pluma', ('f08aa0', 'c9506c'), None),
    'bellota': ('Bellota', 'Acorn', 'bellota', ('9a6a34', '5a3c1c'), (2, 0.2)),
    'trozo_caparazon': ('Trozo de caparazón', 'Shell Fragment', 'caparazon', ('6d5b3e', '3e3426'), None),
    'carne_bisonte': ('Carne de bisonte', 'Raw Bison Meat', 'carne', ('a53f3b', 'efd2c2'), (4, 0.35)),
    'carne_alce': ('Carne de alce', 'Raw Moose Meat', 'carne', ('9e3a3a', 'ead0c4'), (4, 0.35)),
    'asta_alce': ('Asta de alce', 'Moose Antler', 'asta', ('d8c7a2', 'a28e66'), None),
    'pluma_aguila': ('Pluma de águila', 'Eagle Feather', 'pluma', ('6a4a2c', 'f1ead8'), None),
    'piel_oso': ('Piel de oso', 'Bear Pelt', 'piel', ('5b3a22', '3a2414', '7a5234'), None),
    'piel_leopardo': ('Piel de leopardo de las nieves', 'Snow Leopard Pelt', 'piel', ('dcd8cc', '3c3c3c', 'f4f2ec'), None),
    'piel_serpiente': ('Piel de serpiente', 'Snake Skin', 'muda', ('c9b483', '6a5030'), None),
    'piel_lobo': ('Piel de lobo ártico', 'Arctic Wolf Pelt', 'piel', ('eeeeea', 'c9d0d4', 'ffffff'), None),
    'tentaculo_calamar': ('Tentáculo de calamar', 'Squid Tentacle', 'tentaculo', ('b5463c', 'f0b3a0'), (3, 0.3)),
    'escama_komodo': ('Escama de Komodo', 'Komodo Scale', 'escama', ('6b6650', '3e3b2c'), None),
    # ---- segunda tanda: materiales ----
    'diente_castor': ('Diente de castor', 'Beaver Tooth', 'diente', ('e8821e', 'b85e12'), None),
    'bigote_nutria': ('Bigote de nutria', 'Otter Whisker', 'bigote', ('efe6d4', 'c9bfa8'), None),
    'piel_canguro': ('Piel de canguro', 'Kangaroo Hide', 'piel', ('b07a4a', '8a5a32', 'd4a77a'), None),
    'piel_leon': ('Piel de león', 'Lion Pelt', 'piel', ('c99a55', '9a6a2c', 'ecd9b0'), None),
    'piel_cebra': ('Piel de cebra', 'Zebra Hide', 'piel', ('f1eee6', '1d1a1a', 'ffffff'), None),
    'piel_guepardo': ('Piel de guepardo', 'Cheetah Pelt', 'piel', ('d9a856', '17120e', 'f1ead9'), None),
    'piel_elefante': ('Piel gruesa de elefante', 'Thick Elephant Hide', 'piel', ('8a8580', '5f5a56', 'a39e98'), None),
    'piel_rinoceronte': ('Piel gruesa de rinoceronte', 'Thick Rhino Hide', 'piel', ('7d7872', '544f4b', '9a958d'), None),
    'piel_morsa': ('Piel de morsa', 'Walrus Hide', 'piel', ('b48469', '8a604a', 'cfa085'), None),
    'colmillo_morsa': ('Colmillo de morsa', 'Walrus Tusk', 'colmillo', ('efe5cc', 'cbbb98'), None),
    'escama_cocodrilo': ('Escama de cocodrilo', 'Crocodile Scale', 'escama', ('5c6a3a', '3b4627'), None),
    'diente_tiburon': ('Diente de tiburón', 'Shark Tooth', 'diente', ('f6f4ec', 'c9c5b8'), None),
    'tinta_pulpo': ('Tinta de pulpo', 'Octopus Ink', 'tinta', ('1c1a2a', 'cfd6dc', '8a6a4a'), None),
    'pluma_tucan': ('Pluma de tucán', 'Toucan Feather', 'pluma', ('16161a', 'ee7d1d'), None),
    'aguijon_escorpion': ('Aguijón de escorpión', 'Scorpion Stinger', 'aguijon', ('d38a2c', 'c99b4c', '2a1c10'), None),
    'piel_curtida_polar': ('Piel polar curtida', 'Tanned Polar Fur', 'curtida', ('e9eef0', 'b9c3c9'), None),
    'piel_curtida_sabana': ('Piel de sabana curtida', 'Tanned Savanna Hide', 'curtida', ('d4a35c', '7a4e22'), None),
    'escamas_curtidas': ('Escamas curtidas', 'Tanned Scales', 'curtida', ('5f6e3c', '3a4527'), None),
    'piel_curtida_gruesa': ('Piel gruesa curtida', 'Tanned Thick Hide', 'curtida', ('8a8178', '55504b'), None),
    # ---- comida ----
    'grillo': ('Grillo', 'Cricket', 'grillo', ('5a4a2a', '8a7a4a'), (1, 0.1)),
    'gusano': ('Gusano', 'Worm', 'gusano', ('d98a8a', 'b06060'), (1, 0.1)),
    'carne_cocodrilo': ('Carne de cocodrilo', 'Raw Crocodile Meat', 'carne', ('d9a59a', 'f6e4dc'), (3, 0.3)),
    'carne_cocodrilo_cocinada': ('Carne de cocodrilo asada', 'Cooked Crocodile Meat', 'carne', ('b07a52', 'e6c69a'), (7, 0.7)),
    'carne_jabali_cocinada': ('Carne de jabalí asada', 'Cooked Boar Meat', 'carne', ('8a4a2a', 'd8b080'), (7, 0.75)),
    'carne_bisonte_cocinada': ('Filete de bisonte', 'Bison Steak', 'carne', ('7a3e24', 'd0a070'), (8, 0.8)),
    'carne_alce_cocinada': ('Filete de alce', 'Moose Steak', 'carne', ('7e4026', 'd2a274'), (8, 0.8)),
    'tentaculo_calamar_cocinado': ('Tentáculo a la plancha', 'Grilled Tentacle', 'tentaculo', ('c8783e', 'f2c88e'), (6, 0.6)),
    'pescado_ahumado': ('Pescado ahumado', 'Smoked Fish', 'carne', ('a8662e', 'e8b870'), (7, 0.8)),
    # ---- herramientas y armas ----
    'hacha_castor': ('Hacha de castor', 'Beaver Axe', 'hacha', ('d8d8d8', 'e8821e', '7a5232'), None),
    'cana_nutria': ('Caña de nutria', 'Otter Fishing Rod', 'cana', ('6a4a30', 'efe6d4', '9a6a3a'), None),
    'daga_tiburon': ('Daga de diente de tiburón', 'Shark Tooth Dagger', 'daga', ('f6f4ec', '5a4a3a', '3a2a1a'), None),
    'arpon_morsa': ('Arpón de morsa', 'Walrus Harpoon', 'arpon', ('efe5cc', 'cbbb98', '7a5232'), None),
    'flecha_aguila': ('Flecha de pluma de águila', 'Eagle Feather Arrow', 'flecha', ('9a9a9a', '6a4a2c', '8a6a40'), None),
    'bolsa_canguro': ('Bolsa de canguro', 'Kangaroo Pouch', 'bolsa', ('b07a4a', 'd4a77a'), None),
    'escudo_caparazon': ('Escudo de caparazón', 'Shell Shield', 'escudo', ('6d5b3e', 'a89060', '3e3426'), None),
    # ---- armaduras ----
    'casco_polar': ('Capucha polar', 'Polar Hood', 'casco', ('e9eef0', 'b9c3c9'), None),
    'peto_polar': ('Abrigo polar', 'Polar Coat', 'peto', ('e9eef0', 'b9c3c9'), None),
    'pantalon_polar': ('Pantalones polares', 'Polar Trousers', 'pantalon', ('e9eef0', 'b9c3c9'), None),
    'botas_polar': ('Botas polares', 'Polar Boots', 'botas', ('e9eef0', 'b9c3c9'), None),
    'casco_sabana': ('Melena de sabana', 'Savanna Mane', 'casco', ('d4a35c', '8a5a24'), None),
    'peto_sabana': ('Chaleco de sabana', 'Savanna Vest', 'peto', ('d4a35c', '1c1410'), None),
    'pantalon_sabana': ('Pantalones de sabana', 'Savanna Trousers', 'pantalon', ('d4a35c', '1c1410'), None),
    'botas_sabana': ('Botas de sabana', 'Savanna Boots', 'botas', ('d4a35c', '8a5a24'), None),
    'casco_escamas': ('Yelmo de escamas', 'Scale Helm', 'casco', ('5f6e3c', 'cdc59a'), None),
    'peto_escamas': ('Coraza de escamas', 'Scale Cuirass', 'peto', ('5f6e3c', 'cdc59a'), None),
    'pantalon_escamas': ('Grebas de escamas', 'Scale Greaves', 'pantalon', ('5f6e3c', 'cdc59a'), None),
    'botas_escamas': ('Botas de escamas', 'Scale Boots', 'botas', ('5f6e3c', 'cdc59a'), None),
    'casco_coloso': ('Yelmo coloso', 'Colossus Helm', 'casco', ('8a8178', 'efe6cf'), None),
    'peto_coloso': ('Coraza colosa', 'Colossus Plate', 'peto', ('8a8178', 'efe6cf'), None),
    'pantalon_coloso': ('Grebas colosas', 'Colossus Greaves', 'pantalon', ('8a8178', 'efe6cf'), None),
    'botas_coloso': ('Botas colosas', 'Colossus Boots', 'botas', ('8a8178', 'efe6cf'), None),
    'botas_plumas': ('Botas de plumas', 'Feather Boots', 'botas', ('f1ead8', '6a4a2c'), None),
}

# Objetos que se sostienen como herramienta (modelo 'handheld').
HERRAMIENTAS = {'hacha_castor', 'cana_nutria', 'daga_tiburon', 'arpon_morsa'}

# ---- tercera tanda (animales nuevos y peces) ----
import tercera as _t
ANIMALES.update(_t.ANIMALES)
OBJETOS.update(_t.OBJETOS)
import cuarta as _c4
ANIMALES.update(_c4.ANIMALES)
OBJETOS.update(_c4.OBJETOS)
import funciones as _f
OBJETOS.update(_f.OBJETOS)
