
public class principal {
    private static void main(String[] args) {
        Filme filme1 = new Filme("Inception", "Sci-Fi", 148, "PG-13", "English", "Spanish");
        
        System.out.println("Nome do Filme: " + filme1.getnome());
        System.out.println("Gênero: " + filme1.getgenero());
        System.out.println("Duração: " + filme1.getduracao() + " minutos");
        System.out.println("Classificação: " + filme1.getclassificacao());
        System.out.println("Idioma: " + filme1.getidioma());
        System.out.println("Legenda: " + filme1.getlegenda());
    }
    
}
