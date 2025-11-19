import java.util.Random;

public class EspadaLonga implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        int dano = 15;

        // Requisito
        if (atacante.forca < 10) {
            return new AtaqueResult(0, "Força insuficiente para usar a Espada Longa!");
        }

        // Efeito especial
        Random r = new Random();
        boolean sangramento = r.nextInt(100) < 30;

        if (sangramento) {
            return new AtaqueResult(dano, "Corte Profundo (Sangramento por 3 turnos)");
        }

        return new AtaqueResult(dano, null);
    }
}
