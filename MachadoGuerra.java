import java.util.Random;

public class MachadoGuerra implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        if (atacante.forca < 15) {
            return new AtaqueResult(0, "Força insuficiente para empunhar o Machado");
        }

        attacker.mana -= 5;
        int dano = 18;

        boolean atordoar = new Random().nextInt(100) < 25;

        if (atordoar) {
            return new AtaqueResult(dano, "Golpe Esmagador (Atordoamento)");
        }

        return new AtaqueResult(dano, null);
    }
}
