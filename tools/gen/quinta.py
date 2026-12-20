"""Quinta tanda: animales de cueva (datos, cuaderno). datos.py y cuaderno.py lo mezclan al importarse."""

# id: (nombre es, nombre en, color huevo 1, color huevo 2, botín)
ANIMALES = {
    'topo_nariz_estrellada': ('Topo de nariz estrellada', 'Star-nosed Mole', '3a2e2a', 'e89aa0', []),
    'rata_topo_desnuda': ('Rata topo desnuda', 'Naked Mole-rat', 'e0a8a0', 'f0e0a8', []),
    'geco_leopardo': ('Geco leopardo', 'Leopard Gecko', 'd8b848', '3a2a1a', []),
    'geco_tokay': ('Geco tokay', 'Tokay Gecko', '6a8aa0', 'e8782a', []),
    'geco_cueva': ('Geco de cueva', 'Cave Gecko', 'c8b898', '8a6a48', []),
    'chuckwalla': ('Chuckwalla', 'Chuckwalla', '9a7a58', 'b09068', []),
    'monstruo_gila': ('Monstruo de Gila', 'Gila Monster', '1a1612', 'e8884a', []),
    'varano_roca': ('Varano de roca', 'Rock Monitor', '6a6458', 'c8bc98', []),
    # --ANIMALES--
}

OBJETOS = {
    # --OBJETOS--
}

# vive en, come, carácter, descripción (es)
CUADERNO = {
    'topo_nariz_estrellada': ('Cuevas y suelos húmedos', 'Gusanos y grillos', 'Pacífico', 'Negro aterciopelado, pardo (algo mayor), gris plomo o albino rosado (raro, más pequeño). Cava con sus manos en pala, huele con la estrella, tantea el suelo, se limpia las manos, se estira y escucha; siempre huye de la luz.'),
    'rata_topo_desnuda': ('Cuevas y túneles', 'Remolacha y raíces', 'Pacífica, domesticable', 'Rosa, gris rosada, beige dorada o reina (más grande y arrugada, rara). Roe con los incisivos, cava, se limpia la cara, se estira, husmea y se amontona; se domestica con remolacha.'),
    'geco_leopardo': ('Cuevas y desiertos rocosos', 'Grillos y gusanos', 'Pacífico, domesticable', 'Clásico (amarillo con motas), tangerina (naranja), mack snow (blanco con motas grises, algo mayor) o albino de rayas pardas (raro). Agita la cola, cabecea, otea, se limpia el ojo, se estira y descansa; se domestica con grillos.'),
    'geco_tokay': ('Cuevas, rocas y troncos', 'Grillos, gusanos y pequeños bichos', 'Pacífico, se asusta si lo molestas', 'Azul gris con motas naranjas, verdoso, oscuro o azul claro (raro). Tokea, cabecea, otea, abre la boca, se estira y se agazapa.'),
    'geco_cueva': ('Techos y paredes de cuevas', 'Mosquitos, polillas y grillos', 'Pacífico y asustadizo', 'Pardo pálido, gris, arena o albino de ojos rojos (raro). Agita la cola, cabecea, otea, se limpia el ojo, se estira y descansa.'),
    'chuckwalla': ('Rocas y grietas de cuevas áridas', 'Hojas, flores y frutos secos', 'Pacífico y tímido', 'Pardo, arena, oscuro o rojizo (raro, más grande). Agita la cola, cabecea, otea, se hincha, se estira y se asolea.'),
    'monstruo_gila': ('Madrigueras y cuevas del desierto', 'Huevos, crías y carroña', 'Pacífico, pero su mordedura es venenosa', 'Negro con bandas naranja, marrón, negro con bandas rojizas o de bandas amarillas (raro). Agita la cola, cabecea, otea, olfatea, se estira y descansa.'),
    'varano_roca': ('Rocas, grietas y cuevas secas', 'Insectos, huevos y pequeños animales', 'Neutral y esquivo', 'Pardo grisáceo, marrón, oscuro o amarillento (raro). Agita la cola, cabecea, otea, olfatea, se estira y descansa.'),
    # --CUADERNO--
}

CUADERNO_EN = {
    'topo_nariz_estrellada': ('Caves and damp ground', 'Worms and crickets', 'Passive', 'Velvet black, brown (a bit larger), lead grey or pink albino (rare, smaller). It digs with its spade hands, smells with its star, feels the ground, cleans its hands, stretches and listens; it always shuns the light.'),
    'rata_topo_desnuda': ('Caves and tunnels', 'Beetroot and roots', 'Passive, tameable', 'Pink, greyish pink, golden beige or queen (larger and more wrinkled, rare). It gnaws with its incisors, digs, washes its face, stretches, sniffs and huddles; tame it with beetroot.'),
    'geco_leopardo': ('Caves and rocky deserts', 'Crickets and worms', 'Passive, tameable', 'Classic (yellow with spots), tangerine (orange), mack snow (white with grey spots, a bit larger) or brown-striped albino (rare). It waves its tail, bobs, scans around, cleans an eye, stretches and rests; tame it with crickets.'),
    'geco_tokay': ('Caves, rocks and trunks', 'Crickets, worms and small bugs', 'Passive, startles if disturbed', 'Blue-grey with orange spots, greenish, dark or light blue (rare). It calls, bobs, scans, gapes, stretches and crouches.'),
    'geco_cueva': ('Cave ceilings and walls', 'Mosquitoes, moths and crickets', 'Passive and skittish', 'Pale brown, grey, sand or red-eyed albino (rare). It waves its tail, bobs, scans, cleans an eye, stretches and rests.'),
    'chuckwalla': ('Rocks and cracks in arid caves', 'Leaves, flowers and dry fruit', 'Passive and shy', 'Brown, sand, dark or reddish (rare, larger). It waves its tail, bobs, scans, puffs up, stretches and basks.'),
    'monstruo_gila': ('Desert burrows and caves', 'Eggs, nestlings and carrion', 'Passive, but its bite is venomous', 'Black with orange bands, brown, black with reddish bands or yellow-banded (rare). It waves its tail, bobs, scans, sniffs, stretches and rests.'),
    'varano_roca': ('Rocks, cracks and dry caves', 'Insects, eggs and small animals', 'Neutral and elusive', 'Grey-brown, brown, dark or yellowish (rare). It waves its tail, bobs, scans, sniffs, stretches and rests.'),
    # --CUADERNO_EN--
}
