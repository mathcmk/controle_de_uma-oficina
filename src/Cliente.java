import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente {
    private String nome;
    private String telefone;
    public OrdemDeServico ordemServic;
    private List<Automovel> listaDeAutomoveis;


    public Cliente(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
        this.listaDeAutomoveis = new ArrayList<>();
    }

    public OrdemDeServico getOrdemServic() {
        return ordemServic;
    }

    public void setOrdemServic(OrdemDeServico ordemServic) {
        this.ordemServic = ordemServic;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public List<Automovel> getListaDeAutomoveis() {
        return listaDeAutomoveis;
    }

    public void adicionarCarro(Automovel outro){
        this.listaDeAutomoveis.add(outro);

    }



    public void listarAutomoveis(){
            if(listaDeAutomoveis.isEmpty()){
                System.out.println("Não há automoveis para o nome: "+this.nome);
            }else {
                System.out.println("Carros cadastrados de: "+this.nome);
                for (Automovel a : listaDeAutomoveis){
                    System.out.println(a);
                }
            }
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, telefone, ordemServic, listaDeAutomoveis);
    }

    @Override
    public String toString() {
        return "Nome: "+ getNome();
    }
}
