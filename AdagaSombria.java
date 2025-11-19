public class AdagaSombria implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        if (atacante.destreza < 12) {
            return new AtaqueResult(0, "Destreza insuficiente!");
        }

        boolean desprevenido = Math.random() < 0.3;

        int dano = desprevenido ? 30 : 10;

        return new AtaqueResult(dano, desprevenido ? "Ataque Furtivo!" : null);
    }
}
