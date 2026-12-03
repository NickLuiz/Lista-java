package Classes.Q1;

public class Main {
    public static void main(String[] args) {
        Aluno Gabriel = new Aluno(2026111828, "Gabriel", 7, 7, 7);
        float media = Gabriel.media();
        System.out.println(media);
    
        float resultado = Gabriel.finalNecessaria(media);
        System.out.println(resultado);

    }

}
