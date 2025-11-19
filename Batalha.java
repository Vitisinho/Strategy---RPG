public class Batalha {

    public void iniciar(Personagem p1, Personagem p2) {
        System.out.println("Batalha entre " + p1.nome + " e " + p2.nome);

        int turno = 1;

        while (p1.vida > 0 && p2.vida > 0) {

            System.out.println("\n--- TURNO " + turno + " ---");

            p1.atacar(p2);
            if (p2.vida <= 0) break;

            p2.atacar(p1);
            if (p1.vida <= 0) break;

            turno++;
        }

        System.out.println("\nFim da batalha!");

        if (p1.vida > 0) System.out.println(p1.nome + " venceu!");
        else System.out.println(p2.nome + " venceu!");
    }
}
