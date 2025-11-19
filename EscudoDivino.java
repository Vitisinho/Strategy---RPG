import java.util.Random;

public class EscudoDivino implements Arma {

    @Override
    public AtaqueResult atacar(Personagem atacante, Personagem alvo) {

        int dano = 6; // escudo não bate forte

        // Sistema de crítico
        int dado = new Random().nextInt(6) + 1; // 1 a 6
        boolean critico = (dado % 2 == 0);

        if (critico) {
            dano *= 2;
            System.out.println("🟨 CRÍTICO do Escudo Divino! Dado: " + dado);
        }

        // Efeito único: cura o usuário
        atacante.vida += 2;
        System.out.println(atacante.nome + " recebe cura divina de +2 (vida atual: " + atacante.vida + ")");

        return new AtaqueResult(dano, "Escudo Divino - Golpe Santo + Cura");
    }
}
