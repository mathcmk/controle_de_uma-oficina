import java.util.ArrayList;
import java.util.List;

public class OrdemDeServico {
    private String descricao;
    private double valormaoDeObra;
    private double valorDePecas;
    private double valoresAdicionais;
    private List<Pecas> listaDePecas = new ArrayList();


    public OrdemDeServico(String descricao, double valormaoDeObra, double valorDePecas, Double valoresAdicionais) {
        this.descricao = descricao;
        this.valormaoDeObra = valormaoDeObra;
        this.valorDePecas = valorDePecas;
        this.valoresAdicionais = valoresAdicionais;
    }

    public void adicionarPeca(Pecas peca){
        listaDePecas.add(peca);
    }

    public double calcularTotalEmPecas(){
        double total = 0;
        for(Pecas p : listaDePecas){
            total += p.getValor();
        }
        return total;
    }

    public void gerarOrdemServico(String nome){
        System.out.println("----------------------------------------");
        System.out.println("ORDEM DE SERVIÇO - Cliente : "+nome);
        System.out.println("----------------------------------------");
        System.out.println("Descrição de trabalhos feitos:"+this.descricao);
        System.out.printf("Valor da Mão de obra: %.2f",this.valormaoDeObra);
        System.out.printf("Valor em Peças: %.2f",calcularTotalEmPecas());
        System.out.printf("Valorees adicionais: %.2f", this.valormaoDeObra);
        System.out.println("----------------------------------------");
    }

    public void vincularOrdemCliente(String nome){

    }
}
