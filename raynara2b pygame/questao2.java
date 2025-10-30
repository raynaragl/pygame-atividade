public class questao2 {
    
}
class Estudante {
    int matricula;
    String nome;

    public Estudante(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }
}

class BuscaBinariaEstudantes {
    int comparacoesIterativa = 0;
    int comparacoesRecursiva = 0;

    
    public void quickSort(Estudante[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int pivoIndex = particionar(arr, inicio, fim);
            quickSort(arr, inicio, pivoIndex - 1);
            quickSort(arr, pivoIndex + 1, fim);
        }
    }

    private int particionar(Estudante[] arr, int inicio, int fim) {
        Estudante pivo = arr[fim];
        int i = inicio - 1;
        for (int j = inicio; j < fim; j++) {
            if (arr[j].matricula <= pivo.matricula) {
                i++;
                Estudante temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Estudante temp = arr[i + 1];
        arr[i + 1] = arr[fim];
        arr[fim] = temp;
        return i + 1;
    }

    public int buscaBinariaIterativa(Estudante[] arr, int matricula) {
        int inicio = 0;
        int fim = arr.length - 1;
        comparacoesIterativa = 0;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            comparacoesIterativa++;
            if (arr[meio].matricula == matricula) {
                return meio;
            } else if (arr[meio].matricula < matricula) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return -1;
    }

   
    public int buscaBinariaRecursiva(Estudante[] arr, int matricula) {
        comparacoesRecursiva = 0;
        return buscaRec(arr, matricula, 0, arr.length - 1);
    }

    private int buscaRec(Estudante[] arr, int matricula, int inicio, int fim) {
        if (inicio > fim) {
            return -1;
        }
        int meio = (inicio + fim) / 2;
        comparacoesRecursiva++;
        if (arr[meio].matricula == matricula) {
            return meio;
        } else if (arr[meio].matricula < matricula) {
            return buscaRec(arr, matricula, meio + 1, fim);
        } else {
            return buscaRec(arr, matricula, inicio, meio - 1);
        }
    }

    
    public int posicaoInsercao(Estudante[] arr, int matricula) {
        int inicio = 0;
        int fim = arr.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (arr[meio].matricula == matricula) {
                return meio; 
            } else if (arr[meio].matricula < matricula) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return inicio;
    }
}
public class Main {
    public static void main(String[] args) {
        Estudante[] estudantes = new Estudante[] {
            new Estudante(105, "Ana"),
            new Estudante(101, "Bruno"),
            new Estudante(108, "Carlos"),
            new Estudante(103, "Diana"),
            new Estudante(110, "Eduardo")
        };

        BuscaBinariaEstudantes sistema = new BuscaBinariaEstudantes();

      
        sistema.quickSort(estudantes, 0, estudantes.length - 1);

        System.out.println("Estudantes ordenados por matrícula:");
        for (Estudante e : estudantes) {
            System.out.println("Matrícula: " + e.matricula + ", Nome: " + e.nome);
        }


        int matriculaBusca = 103;
        int idxIter = sistema.buscaBinariaIterativa(estudantes, matriculaBusca);
        System.out.println("\nBusca iterativa para matrícula " + matriculaBusca + ": índice = " + idxIter + ", comparações = " + sistema.comparacoesIterativa);

        
        int idxRec = sistema.buscaBinariaRecursiva(estudantes, matriculaBusca);
        System.out.println("Busca recursiva para matrícula " + matriculaBusca + ": índice = " + idxRec + ", comparações = " + sistema.comparacoesRecursiva);

        int novaMatricula = 107;
        int posInsercao = sistema.posicaoInsercao(estudantes, novaMatricula);
        System.out.println("\nPosição de inserção para matrícula " + novaMatricula + ": " + posInsercao);
    }
}
