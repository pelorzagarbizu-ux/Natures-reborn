"""Datos de cada animal y de cada objeto que sueltan. De aquí salen los nombres (es/en),
los huevos, los iconos de los objetos y las tablas de botín.

Botín: (objeto, mínimo, máximo, extra_por_saqueo). Objetos sin espacio de nombres son de este mod.
"""

ANIMALES = {
    # id: (nombre_es, nombre_en, color_huevo, color_motas, botin)
    'erizo': ('Erizo', 'Hedgehog', '6b4c34', 'eadbbd', [('puas_erizo', 0, 2, 1)]),
    'jabali': ('Jabalí', 'Wild Boar', '4a3b2e', 'eee3c8', [('carne_jabali', 1, 3, 1), ('colmillo_jabali', 0, 1, 1)]),
    'tigre': ('Tigre', 'Tiger', 'e07a1f', '1c1410', [('piel_tigre', 0, 1, 1)]),
    'nutria': ('Nutria', 'Otter', '6a4a30', 'c9a27c', [('minecraft:cod', 0, 1, 0)]),
    'flamenco': ('Flamenco', 'Flamingo', 'f08aa0', '2a2a2a', [('pluma_flamenco', 0, 2, 1)]),
    'koala': ('Koala', 'Koala', '8f9396', 'f2f0ea', []),
    'canguro': ('Canguro', 'Kangaroo', 'b07a4a', 'ead2b0', [('minecraft:leather', 0, 2, 1)]),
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
}
