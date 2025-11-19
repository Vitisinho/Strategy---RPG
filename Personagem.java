import java.util.Random;

public abstract class Personagem {

    protected String nome;
    protected int forca;
    protected int destreza;
    protected int inteligencia;

    protected int vida;
    protected int mana;

    protected Arma armaAtual;

    public Personagem(String nome) {
        this.nome = nome;
    }

    public void equiparArma(Arma arma) {
        this.armaAtual = arma;
        System.out.println(nome + " equipou " + arma.getClass().getSimpleName());
    }

    public void receberDano(int dano) {
        this.vida -= dano;
        System.out.println(nome + " recebeu " + dano + " de dano. Vida restante: " + vida);
    }

    public void atacar(Personagem alvo) {
        if (armaAtual == null) {
            System.out.println(nome + " está desarmado!");
            return;
        }

        AtaqueResult res = armaAtual.atacar(this, alvo);
        int danoFinal = aplicarCritico(res.danoBase);
        alvo.receberDano(danoFinal);


        if (res.efeitoEspecial != null) {
            System.out.println("Efeito especial aplicado: " + res.efeitoEspecial);
        }
    }
    public int aplicarCritico(int danoBase) {
    Random r = new Random();
    int dado = r.nextInt(6) + 1; // 1 a 6

    if (dado % 2 == 0) { // crítico em números pares
        System.out.println("🎯 CRÍTICO! Dado rolado: " + dado);
        return danoBase * 2;
    }

    return danoBase;
}
}
