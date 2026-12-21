"""Datos del aldeano naturalista: intercambios por niveles, conjuntos de intercambios, etiqueta de puesto de trabajo
y nombre. Se ejecuta solo: python3 naturalista.py"""
import json, os
RAIZ = os.path.join(os.path.dirname(os.path.abspath(__file__)), '../../src/main/resources')
D = os.path.join(RAIZ, 'data')

# nivel: [(nombre, quiere (id, n), da (id, n), usos, experiencia)]
E = 'minecraft:emerald'
NIVELES = {
    1: [('grillos', ('animales:grillo', 10), (E, 1), 16, 2), ('gusanos', ('animales:gusano', 10), (E, 1), 16, 2),
        ('cuaderno', (E, 3), ('animales:cuaderno', 1), 6, 5), ('comedero', (E, 2), ('animales:comedero', 1), 8, 3)],
    2: [('plumas_aguila', ('animales:pluma_aguila', 4), (E, 1), 12, 10), ('plumas_pavo_real', ('animales:pluma_pavo_real', 3), (E, 1), 12, 10),
        ('plumas_condor', ('animales:pluma_condor', 3), (E, 1), 12, 10), ('silbato', (E, 4), ('animales:silbato', 1), 6, 8),
        ('collar', (E, 3), ('animales:collar', 1), 8, 8)],
    3: [('astas_ciervo', ('animales:asta_ciervo', 1), (E, 2), 10, 15), ('astas_reno', ('animales:asta_reno', 1), (E, 2), 10, 15),
        ('escamas_pangolin', ('animales:escama_pangolin', 4), (E, 1), 12, 15), ('puas', ('animales:pua_puercoespin', 6), (E, 1), 12, 15),
        ('prismaticos', (E, 6), ('animales:prismaticos', 1), 4, 15), ('jaula', (E, 5), ('animales:jaula', 1), 4, 15)],
    4: [('guante', (E, 8), ('animales:guante_cetreria', 1), 3, 20), ('nasa', (E, 4), ('animales:nasa', 1), 6, 20),
        ('pecera', (E, 3), ('animales:pecera', 1), 6, 20), ('gelatina', ('animales:gelatina_medusa', 4), (E, 1), 12, 20)],
    5: [('huevo_colibri', (E, 24), ('animales:colibri_spawn_egg', 1), 2, 30), ('huevo_kiwi', (E, 24), ('animales:kiwi_spawn_egg', 1), 2, 30),
        ('huevo_lemur', (E, 28), ('animales:lemur_spawn_egg', 1), 2, 30), ('huevo_fenec', (E, 28), ('animales:fenec_spawn_egg', 1), 2, 30),
        ('colmillo_narval', (E, 32), ('animales:colmillo_narval', 1), 1, 30)],
}
CUANTOS = {1: 2, 2: 2, 3: 2, 4: 2, 5: 1}


def escribir(ruta, obj):
    os.makedirs(os.path.dirname(ruta), exist_ok=True)
    with open(ruta, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)


for n, lista in NIVELES.items():
    ids = []
    for nombre, (qi, qn), (di, dn), usos, xp in lista:
        ids.append('animales:naturalista/%s' % nombre)
        escribir(os.path.join(D, 'animales/villager_trade/naturalista/%s.json' % nombre), {
            'wants': {'id': qi, 'count': qn}, 'gives': {'id': di, 'count': dn}, 'max_uses': usos, 'xp': xp, 'reputation_discount': 0.05})
    escribir(os.path.join(D, 'animales/tags/villager_trade/naturalista/level_%d.json' % n), {'values': ids})
    escribir(os.path.join(D, 'animales/trade_set/naturalista/level_%d.json' % n), {
        'amount': CUANTOS[n], 'trades': '#animales:naturalista/level_%d' % n, 'random_sequence': 'animales:trade_set/naturalista/level_%d' % n})
escribir(os.path.join(D, 'minecraft/tags/point_of_interest_type/acquirable_job_site.json'), {'replace': False, 'values': ['animales:naturalista', 'animales:espeleologo']})
print('ok')

TEXTOS = {'entity.animales.villager.naturalista': ('Naturalista', 'Naturalist')}
