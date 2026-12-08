

public class RoboDefensivo  extends Robo{
    private static final int reducaoDano = 3;
    private static final int danoMinFinal = 2;


    public RoboDefensivo(int id, String nome, int ataque, int defesa) {
        super(id, nome, ataque, defesa);
    }

    public RoboDefensivo(int id, String nome, int ataque, int defesa,
                    int energiaAtual, int vitorias, int derrotas, int empates, int pontos) {
    super(id, nome, ataque, defesa, energiaAtual, vitorias, derrotas, empates, pontos);
}

    @Override
    public String getTipo(){
        return "Defensivo";
    }

    @Override
    public int calcularAtaqueDoGolpe(){
        return getAtaque();
    }

    @Override
    protected int ajustarDanoRecebido(int dano) {
        return Math.max(dano - reducaoDano, danoMinFinal);
    }
    
    
}