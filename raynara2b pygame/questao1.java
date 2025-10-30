public class questao1 {
    int codigo;
    String nome;
    double preco;
    questao1 esquerda;
    questao1 direita;

    public questao1(int codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.esquerda = null;
        this.direita = null;
    }
}
public class CatalogoProdutos {
    private questao1 raiz;

    public void inserir(int codigo, String nome, double preco) {
        questao1 novo = new questao1(codigo, nome, preco);
        raiz = inserirRec(raiz, novo);
    }

    private questao1 inserirRec(questao1 atual, questao1 novo) {
        if (atual == null) {
            return novo;
        }
        if (novo.codigo < atual.codigo) {
            atual.esquerda = inserirRec(atual.esquerda, novo);
        } else {
            atual.direita = inserirRec(atual.direita, novo);
        }
        return atual;
    }

    public questao1 buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    private questao1 buscarRec(questao1 atual, int codigo) {
        if (atual == null || atual.codigo == codigo) {
            return atual;
        }
        if (codigo < atual.codigo) {
            return buscarRec(atual.esquerda, codigo);
        } else {
            return buscarRec(atual.direita, codigo);
        }
    }

    public void listarEmOrdem() {
        listarRec(raiz);
    }

    private void listarRec(questao1 atual) {
        if (atual != null) {
            listarRec(atual.esquerda);
            System.out.println("Código: " + atual.codigo + ", Nome: " + atual.nome + ", Preço: R$" + atual.preco);
            listarRec(atual.direita);
        }
    }

    public questao1 menorProduto() {
        if (raiz == null) return null;
        questao1 atual = raiz;
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }

    public questao1 maiorProduto() {
        if (raiz == null) return null;
        questao1 atual = raiz;
        while (atual.direita != null) {
            atual = atual.direita;
        }
        return atual;
    }
}
public class Main {
    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();

        catalogo.inserir(101, "Produto A", 50.0);
        catalogo.inserir(102, "Produto B", 30.0);
        catalogo.inserir(100, "Produto C", 70.0);
        catalogo.inserir(104, "Produto D", 40.0);

        questao1 buscado = catalogo.buscar(102);
        if (buscado != null) {
            System.out.println("Produto encontrado: " + buscado.nome + " - R$" + buscado.preco);
        } else {
            System.out.println("Produto não encontrado.");
        }

        System.out.println("\nProdutos em ordem crescente de código:");
        catalogo.listarEmOrdem();

        questao1 menor = catalogo.menorProduto();
        if (menor != null) {
            System.out.println("\nProduto com menor código: " + menor.nome + " - Código: " + menor.codigo);
        }

        questao1 maior = catalogo.maiorProduto();
        if (maior != null) {
            System.out.println("Produto com maior código: " + maior.nome + " - Código: " + maior.codigo);
        }
    }
}
