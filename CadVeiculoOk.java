import java.util.ArrayList;
import java.util.List;

List<String> veiculos = new ArrayList<>();

void main() {
    IO.println("Bem Vindo ao Sistema CadVeiculos!");
    String menu = """
            MENU DE OPÇÕES
            1 - Cadastrar Veículo;
            2 - Listar Veículos;
            3 - Remover Veículo;
            4 - Buscar por Nomes;
            5 - Editar Veículo;
            6 - Remover por Nome;
            0 - Sair
            """;
    int opcao;
    do {
        IO.println(menu);
        opcao = Input.scanInt("Digite a opção desejada: ");
        switch (opcao) {
            case 1 -> {
                cadastrar();
                IO.readln(" Pressione ENTER para continuar...");
            }
            case 2 -> {
                listar();
                IO.readln("Pressione ENTER para continuar...");
            }
            case 3 -> {
                excluir();
                IO.readln("Pressione ENTER para continuar...");
            }
            case 4 -> {
                buscar();
                IO.println("Pressione ENTER para continuar...");
            }
            case 5 -> {
                editar();
                IO.println("Pressione ENTER para continuar...");
            }
            case 6 -> {
                remover();
                IO.println("Pressione ENTER para continuar...");
            }
            case 0 -> {
                IO.println("Volte Sempre!!!");
            }
            default -> {
                IO.println("Opção Inválida");
                IO.readln("Pressione ENTER para continuar...");
            }

        }
    } while (opcao != 0);

}


void excluir(){
    listar();
    int indice = Input.scanInt("Digite o indíce do veículo a ser removido: ");
    if (indice > veiculos.size() || indice <= 0)
        IO.println("Veículo não encontrado");
    else{
        veiculos.remove(indice -1);
    IO.println("Veículo removido com sucesso!");
    }
}

void cadastrar() {
    String veiculo = IO.readln("Digite o nome do novo veículo: ");
    veiculo = veiculo.trim();
    if ((!validaNome(veiculo)))
        IO.println("Veículo já está adicionado na lista, ou esta vazio!");
    else
        veiculos.add(veiculo);
}
    

void listar() {
    ordenacao();
    for (int i = 1; i <= veiculos.size() ; i++) {
        IO.println(i + " - " + veiculos.get(i-1));
    }
}

void buscar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está Vazia");
        return;
    }
    String buscarVeiculo = IO.readln("Digite o nome do veiculo a ser buscado: ");
        int i = 1;
        for (String veiculoCad : veiculos) {
            if (veiculoCad.toLowerCase().contains(buscarVeiculo.toLowerCase())) {
                IO.println(i + " - " + veiculoCad);
            }
            i++;
        }
}

void editar() {
    listar();
    int indice = Input.scanInt("Digite o indíce a ser trocado: ");
    String novoNome = IO.readln("Digite o novo nome do veículo: ");
    if (validaNome(novoNome)){
        veiculos.set(indice - 1, novoNome);
        IO.println("Nome alterado com SUCESSO!");
    }
    else {
        IO.println("Não foi possivel, nome vazio ou já existe...");
    }
}

boolean jaExiste(String nome) {
    for (String veiculoCad : veiculos) {
        if (veiculoCad.equalsIgnoreCase(nome))
            return true;
    }
    return false;
}

boolean validaNome(String nome) {
    nome = nome.trim();
    if (nome.isEmpty())
        return false;
    else if (jaExiste(nome))
        return false;
    else 
        return true;
}

void remover(){
    listar();
    String nomeRemovido = IO.readln("Digite o veículo a qual deseja remover: ").trim();
    if (!nomeRemovido.isEmpty() && jaExiste(nomeRemovido)){
        veiculos.remove(nomeRemovido);
        IO.println("Nome removido com sucesso!");
    }
    else
        IO.println("Veiculo a ser removido não existe!");

}


void ordenacao() {
    int n = veiculos.size();
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            String atual = veiculos.get(j);
            String proximo = veiculos.get(j + 1);

            // comparação ignorando maiúsculas/minúsculas
            if (atual.compareToIgnoreCase(proximo) > 0) {
                // troca
                veiculos.set(j, proximo);
                veiculos.set(j + 1, atual);
            }
        }
    }
}