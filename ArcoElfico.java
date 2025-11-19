public class ArcoElfico implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        int dano = 12;

        if (atacante.destreza < 8 || atacante.mana < 15) {
            return new AtaqueResult(0, "Não possui destreza/mana suficiente!");
        }

        atacante.mana -= 15;

        return new AtaqueResult(dano, "Chuva de Flechas (Atinge todos os inimigos)");
    }
}
