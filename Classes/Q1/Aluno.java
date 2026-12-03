package Classes.Q1 ;

public class Aluno {
    private int matricula;
    private String nome;
    private float p1, p2, t1;

    public Aluno(int matricula, String nome, float p1, float p2, float t1) {
        this.matricula = matricula;
        this.nome = nome;
        this.p1 = p1;
        this.p2 = p2;
        this.t1 = t1;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public float media(){
        return ((this.p1)*2.5f+(this.p2)*2.5f+(this.t1)*2.0f)/7;
    }

    public float finalNecessaria(float media){
        float quantidade;
        if (media >= 4 && media < 7){
            quantidade = 10 - media;
            return quantidade;
        }
        else{
            return 0;
        }
            
    }

}
