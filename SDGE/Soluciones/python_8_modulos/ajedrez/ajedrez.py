from tablero import Tablero

inicio = ['tb_a1', 'cb_b1', 'ab_c1', 'rb_d1', 'db_e1', 'ab_f1', 'cb_g1', 'tb_h1',
          'pb_a2', 'pb_b2', 'pb_c2', 'pb_d2', 'pb_e2', 'pb_f2', 'pb_g2', 'pb_h2',
          'pn_a7', 'pn_b7', 'pn_c7', 'pn_d7', 'pn_e7', 'pn_f7', 'pn_g7', 'pn_h7',
          'tn_a8', 'cn_b8', 'an_c8', 'rn_d8', 'dn_e8' ,'an_f8', 'cn_g8', 'tn_h8'
         ]

posicion_damas = []

#tablero = Tablero(inicio)
#tablero.pintar_tablero()

#tablero.cambiar_posicion("d2", "d4")
#tablero.cambiar_posicion("b8", "c6")
#tablero.cambiar_posicion("c1", "e3")
#tablero.pintar_tablero()

#tablero.comer_ficha("c6", "d4")
#tablero.pintar_tablero()

tablero = Tablero(posicion_damas)
tablero.colocar_damas(8)
tablero.pintar_tablero()