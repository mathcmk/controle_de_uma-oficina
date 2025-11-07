import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListaClientes {
    private Cliente nomeCliente;
    private List<Cliente> clientesLista = new ArrayList<>();


    public void adicionarCliente(Cliente novoCliente){

        clientesLista.add(novoCliente);
    }

    public void listarMeusClientes(){
        for(Cliente c : clientesLista){
            System.out.println("Nome: "+ c.getNome());
        }
    }

    public void removerCliente(String nome){
        Iterator<Cliente> iterator = clientesLista.iterator();
        while(iterator.hasNext()){
            Cliente c = iterator.next();
            if(c.getNome().equalsIgnoreCase(nome)){
                iterator.remove();
            }
        }
    }


    public Cliente buscarCliente(String nome){
        for(Cliente c : clientesLista){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c;
            }
        }
        return null;
    }

    public  void listarAutosCliente(Cliente cliente){

        System.out.println(cliente.getListaDeAutomoveis());
    }




}
