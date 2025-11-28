public class Serie extends Multimidia {
     //atributos
    private String nome;
    private String genero;
    private int duracao;
    private String classificacao;
    private String idioma;
    private String legenda;
    private int numeroTemporadas;
    private int numeroEpisodios;

//construtor
public Serie(String nome, String genero, int duracao, String classificacao, String idioma, String legenda){
    this.nome = nome;
    this.genero = genero;
    this.duracao = duracao;
    this.classificacao = classificacao;
    this.idioma = idioma;
    this.legenda = legenda;
}
    //métodos getters
    public String getnome(){
        return nome;
    }
    public String getgenero(){
        return genero;
    }
    public int getduracao(){
        return duracao;
    }
    public String getclassificacao(){
        return classificacao;
    }
    public String getidioma(){
        return idioma;
    }
    public String getlegenda(){
        return legenda;
    }
    //métodos setters
    public void setnome(String nome){
        this.nome = nome;
    }
    public void setgenero(String genero){
        this.genero = genero;
    }
    public void setduracao(int duracao){
        this.duracao = duracao;
    }
    public void setclassificacao(String classificacao){
        this.classificacao = classificacao;
    }
    public void setidioma(String idioma){
        this.idioma = idioma;
    }
    public void setlegenda(String legenda){
        this.legenda = legenda;
    }

}


