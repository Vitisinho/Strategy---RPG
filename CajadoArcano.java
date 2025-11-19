public class CajadoArcano implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        if (atacante.inteligencia < 12 || atacante.mana < 25) {
            return new AtaqueResult(0, "Mana ou inteligência insuficiente");
        }

        atacante.mana -= 25;

        return new AtaqueResult(8, "Bola de Fogo (Queimadura por 2 turnos)");
    }
}
