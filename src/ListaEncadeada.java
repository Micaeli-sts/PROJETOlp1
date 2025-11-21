public class ListaEncadeada {
    private No inicio;
    private int tamanho;
    private No fim;

    public ListaEncadeada() {
        inicio = null;
        tamanho = 0;
    }

    public void inserirInicio(Aluno aluno) {
        No novo = new No(aluno);
        novo.prox = inicio;
        inicio = novo;
        tamanho++;
    }

    public void inserirFim(Aluno aluno) {
        No novo = new No(aluno);

        if (inicio == null) {
            inicio = novo;
        } else {
            No aux = inicio;
            while (aux.prox != null) {
                aux = aux.prox;
            }
            aux.prox = novo;
        }
        tamanho++;
    }


    public void inserirPosicao(Aluno aluno, int pos) {
        if (pos < 1 || pos > tamanho + 1) {
            System.out.println("Posição inválida! (válida: 1 até " + (tamanho + 1) + ")");
            return;
        }

        if (pos == 1) {
            inserirInicio(aluno);
            return;
        }

        No novo = new No(aluno);
        No aux = inicio;

        for (int i = 1; i < pos - 1; i++) {
            aux = aux.prox;
        }

        novo.prox = aux.prox;
        aux.prox = novo;
        tamanho++;
    }


    public void removerInicio() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        inicio = inicio.prox;
        tamanho--;
    }


    public void removerFim() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        if (inicio.prox == null) {
            inicio = null;
        } else {
            No aux = inicio;
            while (aux.prox.prox != null) {
                aux = aux.prox;
            }
            aux.prox = null;
        }
        tamanho--;
    }


    public void removerPosicao(int pos) {
        if (pos < 1 || pos > tamanho) {
            System.out.println("Posição inválida! (válida: 1 até " + tamanho + ")");
            return;
        }

        if (pos == 1) {
            removerInicio();
            return;
        }

        No aux = inicio;


        for (int i = 1; i < pos - 1; i++) {
            aux = aux.prox;
        }

        
        aux.prox = aux.prox.prox;
        tamanho--;
    }

    public boolean pesquisar(String nome) {
        No aux = inicio;

        while (aux != null) {
            if (aux.aluno.getNome().equalsIgnoreCase(nome)) {
                return true;
            }
            aux = aux.prox;
        }

        return false;
    }

    public int verificarPosicao(String nome) {
        No aux = inicio;
        int pos = 1; 

        while (aux != null) {
            if (aux.aluno.getNome().equalsIgnoreCase(nome)) {
                return pos;
            }
            aux = aux.prox;
            pos++;
        }

        return -1;
    }

    public void listar() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        No aux = inicio;
        int i = 1;

        while (aux != null) {
            System.out.println(i + " - " + aux.aluno);
            aux = aux.prox;
            i++;
        }
    }

}