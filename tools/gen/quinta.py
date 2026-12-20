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
    'oso_negro': ('Oso negro', 'Black Bear', '2a2420', '14100e', []),
    'leopardo': ('Leopardo', 'Leopard', 'd8b050', '3a2a18', []),
    'cerdo_hormiguero': ('Cerdo hormiguero', 'Aardvark', 'b0a090', '5a4a40', []),
    'rata_monte': ('Rata de monte', 'Woodrat', '8a7864', '3a2a20', []),
    'musarana_cueva': ('Musaraña de cueva', 'Cave Shrew', '5a5a62', '1a1a20', []),
    'culebra_cuevas': ('Culebra de cuevas', 'Cave Snake', '3a2e24', '6a5a3a', []),
    'olm': ('Olm', 'Olm', 'ecd0c4', 'd8a8a0', []),
    'salamandra_cueva': ('Salamandra de cueva', 'Cave Salamander', 'e8782a', '1a1210', []),
    'salamandra_china': ('Salamandra gigante china', 'Chinese Giant Salamander', '6a5a44', '2e2418', []),
    'cecilia': ('Cecilia', 'Caecilian', '5a5a7a', '7a7a9a', []),
    'murcielago_herradura': ('Murciélago de herradura', 'Greater Horseshoe Bat', '6a5a4c', 'b88a86', []),
    'murcielago_vampiro': ('Murciélago vampiro', 'Common Vampire Bat', '5a5052', 'a06a68', []),
    'murcielago_pescador': ('Murciélago pescador', 'Greater Bulldog Bat', 'd8984e', 'f0dcb8', []),
    'murcielago_orejudo': ('Murciélago orejudo', 'Brown Long-eared Bat', '8a7c6c', 'c89a94', []),
    'guacharo': ('Guácharo', 'Oilbird', '8c5a38', 'f0e6d2', []),
    'salangana': ('Salangana', 'Edible-nest Swiftlet', '4a3e38', '9a8e84', []),
    'rana_cueva': ('Rana de cueva', 'Cave Frog', 'd8c4b8', 'a8808a', []),
    'sapo_partero': ('Sapo partero', 'Midwife Toad', '8a7458', 'ece0b0', []),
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
    'oso_negro': ('Bosques y cuevas, donde hiberna', 'Bayas, raíces, peces y miel', 'Pacífico, pero defiende a sus crías', 'Negro, pardo canela, marrón claro o color crema (raro). Olfatea, se rasca, se sacude, se estira, otea y descansa.'),
    'leopardo': ('Cuevas, rocas y bosques', 'Ciervos, aves y roedores', 'Neutral y sigiloso', 'Dorado con rosetas, melánico (pantera negra), pálido o rojizo. Olfatea, se rasca, se sacude, se estira, otea y descansa.'),
    'cerdo_hormiguero': ('Madrigueras y cuevas', 'Termitas y hormigas', 'Pacífico, domesticable', 'Gris pardo, oscuro, arena o claro (raro). Olfatea, cava, se sacude, se estira, otea y descansa; se domestica con gusanos.'),
    'rata_monte': ('Cuevas, grietas y rocas', 'Semillas, hojas y frutos', 'Pacífico y curioso', 'Pardo, gris, canela o albino de ojos rojos (raro). Olfatea, se rasca, se sacude, se estira, otea y descansa.'),
    'musarana_cueva': ('Rocas y suelo de cuevas', 'Insectos, gusanos y arañas', 'Pacífico, muy activo', 'Gris, pardo, negro o albino de ojos rojos (raro). Olfatea, se rasca, se sacude, se estira, otea y descansa.'),
    'culebra_cuevas': ('Grietas y cuevas húmedas', 'Ranas, roedores y murciélagos', 'Neutral y esquivo', 'Oscura con bandas, verdosa, parda o albina (rara). Agita la cola, cabecea, otea, se limpia, se estira y descansa.'),
    'olm': ('Aguas oscuras de cuevas', 'Gusanos, gambas y pequeños bichos', 'Pacífico, domesticable', 'Rosa pálida, blanca, rosada oscura o negra (rara). Agita la cola, cabecea, otea, se limpia, se estira y descansa; se domestica con gusanos.'),
    'salamandra_cueva': ('Grutas y arroyos subterráneos', 'Gusanos, babosas e insectos', 'Pacífico', 'Naranja con manchas, amarilla, roja o negra con manchas naranjas (rara). Agita la cola, cabecea, otea, se limpia, se estira y descansa.'),
    'salamandra_china': ('Ríos fríos y cuevas inundadas', 'Peces, cangrejos y ranas', 'Pacífico', 'Pardo oscuro con manchas, pardo claro, gris oscuro o anaranjado (raro, más grande). Agita la cola, cabecea, otea, se limpia, se estira y descansa.'),
    'cecilia': ('Suelo húmedo y tierra blanda', 'Lombrices, termitas y larvas', 'Pacífico', 'Azul grisácea con anillos, rosada, negra o verdosa (rara). Agita la cola, cabecea, otea, se limpia, se estira y descansa.'),
    'murcielago_herradura': ('Cuevas oscuras y minas', 'Polillas, escarabajos y mosquitos', 'Pacífico, domesticable', 'Pardo, rojizo, ceniza o crema (raro). Orienta las orejas, husmea, se envuelve en las alas, estira un ala, se rasca y chilla; se domestica con grillos.'),
    'murcielago_vampiro': ('Cuevas oscuras y huecos de árboles', 'Sangre de animales dormidos', 'Pacífico', 'Pardo gris, canela, negro o albino (raro). Orienta las orejas, husmea, se envuelve en las alas, estira un ala, se rasca y chilla.'),
    'murcielago_pescador': ('Cuevas cerca del agua', 'Peces pequeños e insectos', 'Pacífico', 'Anaranjado, gris, rojizo o crema (raro). Orienta las orejas, husmea, se envuelve en las alas, estira un ala, se rasca y chilla.'),
    'murcielago_orejudo': ('Cuevas, minas y bosques', 'Polillas y escarabajos', 'Pacífico', 'Pardo gris, ceniza, canela o crema (raro). Orienta las orejas, husmea, se envuelve en las alas, estira un ala, se rasca y chilla.'),
    'guacharo': ('Cuevas con frutales cerca', 'Frutos de palmera y laurel', 'Pacífico', 'Canela, chocolate, gris o claro (raro). Chilla, hace chasquidos para orientarse, estira las alas, se asea, se sacude y se encoge.'),
    'salangana': ('Cuevas y acantilados', 'Insectos voladores', 'Pacífico', 'Pardo, oscura, negruzca o clara (rara). Chasquea, trina, estira las alas, se asea, se sacude y se encoge.'),
    'rana_cueva': ('Charcas y grutas húmedas', 'Grillos, gusanos y mosquitos', 'Pacífico', 'Pálida, verdosa, anaranjada o negra con manchas amarillas (rara). Croa, otea, se limpia el ojo, estira las patas, se hincha y descansa.'),
    'sapo_partero': ('Grutas, bosques y pedregales húmedos', 'Grillos, gusanos y escarabajos', 'Pacífico', 'Pardo, verdoso, gris o rojizo (raro). Pita, se hincha, otea, revisa los huevos, estira las patas y descansa.'),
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
    'oso_negro': ('Forests and caves, where it hibernates', 'Berries, roots, fish and honey', 'Passive, but defends its cubs', 'Black, cinnamon, light brown or cream (rare). It sniffs, scratches, shakes, stretches, scans and rests.'),
    'leopardo': ('Caves, rocks and forests', 'Deer, birds and rodents', 'Neutral and stealthy', 'Golden with rosettes, melanistic (black panther), pale or reddish. It sniffs, scratches, shakes, stretches, scans and rests.'),
    'cerdo_hormiguero': ('Burrows and caves', 'Termites and ants', 'Passive, tameable', 'Grey-brown, dark, sand or pale (rare). It sniffs, digs, shakes, stretches, scans and rests; tame it with worms.'),
    'rata_monte': ('Caves, crevices and rocks', 'Seeds, leaves and fruit', 'Passive and curious', 'Brown, grey, cinnamon or red-eyed albino (rare). It sniffs, scratches, shakes, stretches, scans and rests.'),
    'musarana_cueva': ('Cave rocks and floors', 'Insects, worms and spiders', 'Passive, very active', 'Grey, brown, black or red-eyed albino (rare). It sniffs, scratches, shakes, stretches, scans and rests.'),
    'culebra_cuevas': ('Crevices and damp caves', 'Frogs, rodents and bats', 'Neutral and elusive', 'Dark banded, greenish, brown or albino (rare). It waves its tail, bobs, scans, cleans, stretches and rests.'),
    'olm': ('Dark cave waters', 'Worms, shrimp and tiny bugs', 'Passive, tameable', 'Pale pink, white, dark pink or black (rare). It waves its tail, bobs, scans, cleans, stretches and rests; tame it with worms.'),
    'salamandra_cueva': ('Grottoes and underground streams', 'Worms, slugs and insects', 'Passive', 'Orange spotted, yellow, red or black with orange spots (rare). It waves its tail, bobs, scans, cleans, stretches and rests.'),
    'salamandra_china': ('Cold rivers and flooded caves', 'Fish, crabs and frogs', 'Passive', 'Dark mottled brown, light brown, dark grey or orange (rare, larger). It waves its tail, bobs, scans, cleans, stretches and rests.'),
    'cecilia': ('Damp soil and soft earth', 'Earthworms, termites and larvae', 'Passive', 'Blue-grey ringed, pink, black or greenish (rare). It waves its tail, bobs, scans, cleans, stretches and rests.'),
    'murcielago_herradura': ('Dark caves and mines', 'Moths, beetles and mosquitoes', 'Passive, tameable', 'Brown, reddish, ash grey or cream (rare). It swivels its ears, sniffs, wraps itself in its wings, stretches a wing, scratches and squeaks; tame it with crickets.'),
    'murcielago_vampiro': ('Dark caves and tree hollows', 'Blood of sleeping animals', 'Passive', 'Grey-brown, cinnamon, black or albino (rare). It swivels its ears, sniffs, wraps itself in its wings, stretches a wing, scratches and squeaks.'),
    'murcielago_pescador': ('Caves near water', 'Small fish and insects', 'Passive', 'Orange, grey, russet or cream (rare). It swivels its ears, sniffs, wraps itself in its wings, stretches a wing, scratches and squeaks.'),
    'murcielago_orejudo': ('Caves, mines and woods', 'Moths and beetles', 'Passive', 'Grey-brown, ash, russet or cream (rare). It swivels its ears, sniffs, wraps itself in its wings, stretches a wing, scratches and squeaks.'),
    'guacharo': ('Caves near fruit trees', 'Palm and laurel fruits', 'Passive', 'Cinnamon, chocolate, grey or pale (rare). It screeches, clicks to find its way, stretches its wings, preens, shakes and hunkers down.'),
    'salangana': ('Caves and sea cliffs', 'Flying insects', 'Passive', 'Brown, pale-rumped, blackish or pale (rare). It clicks, twitters, stretches its wings, preens, shakes and hunkers down.'),
    'rana_cueva': ('Pools and damp grottoes', 'Crickets, worms and gnats', 'Passive', 'Pale, greenish, orange or black with yellow spots (rare). It croaks, scans, cleans its eye, stretches its legs, puffs up and rests.'),
    'sapo_partero': ('Damp grottoes, woods and scree', 'Crickets, worms and beetles', 'Passive', 'Brown, greenish, grey or reddish (rare). It peeps, puffs up, scans, checks its eggs, stretches its legs and rests.'),
    # --CUADERNO_EN--
}
