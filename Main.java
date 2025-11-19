public class Main {
    public static void main(String[] args) {

        Personagem paladino = new Paladino("Sir Gabriel");
        Personagem mago = new Mago("Azir");

        paladino.equiparArma(new EscudoDivino());
        mago.equiparArma(new CajadoArcano());

        Batalha b = new Batalha();
        b.iniciar(paladino, mago);
    }
}
