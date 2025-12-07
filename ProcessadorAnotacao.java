// Arquivo: ProcessadorAnotacao.java
// Este arquivo simula um framework que lê o metadado.

public class ProcessadorAnotacao {

    public static void main(String[] args) {


        Class<?> classeAlvo = Cliente.class;

        System.out.println("--- Leitura de Metadados ---");


        if (classeAlvo.isAnnotationPresent(Tabela.class)) {

            Tabela anotacao = classeAlvo.getAnnotation(Tabela.class);

            String nomeDaTabela = anotacao.value();

            System.out.println("Classe inspecionada: " + classeAlvo.getSimpleName());
            System.out.println("Valor RECEBIDO da annotation (@Tabela): " + nomeDaTabela);
            
        } else {
            System.out.println("ERRO: A classe Cliente não está anotada com @Tabela.");
        }
    }
}
