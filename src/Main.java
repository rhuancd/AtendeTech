import java.text.Normalizer;
import java.util.Scanner;

public class Main {

    public static String normalizer(String texto) {
        return Normalizer
            .normalize(texto, Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "")
            .toLowerCase()
            .trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Produto[] catalogo = {
            new Produto("Memória Kingston DDR4 16 GB", 800.00, 8),
            new Produto("Placa de vídeo RTX 5050 12 GB", 3450.00, 3),
            new Produto("Monitor Gamer Samsung Odyssey G30 144 Hz", 1000.00, 0)
        };

        while (true) {
            System.out.println("\nAtendeTech - Pesquisa de Produtos");
            System.out.println("Digite 'lista' para ver o catalogo ou 'sair' para encerrar o progrma.");
            System.out.print("Qual produto voce deseja pesquisar? ");
            
            String pesquisa = normalizer(scanner.nextLine());

            if (pesquisa.equals("sair")) {
                System.out.println("Encerrando o programa...");
                break;
            }

            Produto produtoEncontrado = null;

            for (Produto produto : catalogo) {
                String nome = normalizer(produto.getNome());

                if (nome.contains(pesquisa)) {
                    produtoEncontrado = produto;
                    break;
                }
            }

            if (produtoEncontrado == null) {
                System.out.println("Produto não encontrado.");
            } else if (produtoEncontrado.getEstoque() == 0) {
                System.out.println(
                    "Encontramos " + produtoEncontrado.getNome()
                    + ", mas estamos sem estoque no momento."
                );
            } else {
                System.out.println("Produto: " + produtoEncontrado.getNome());
                System.out.printf(
                    "Preço: R$ %.2f%n",
                    produtoEncontrado.getPreco()
                );
                System.out.println(
                    "Estoque: " + produtoEncontrado.getEstoque() + " unidades"
                );
            }
        }

        scanner.close();
    }
}