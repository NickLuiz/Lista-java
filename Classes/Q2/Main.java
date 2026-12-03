package Classes.Q2;

public class Main {
    public static void main(String[] args) {
        Data mainData = new Data(1, 2, 2026);
        
        Data outraData = new Data(2, 1, 2026);
        int dia = mainData.getDia();
        int mes = mainData.getMes();
        int ano = mainData.getAno();
        System.out.println(dia + "/" + mes + "/" + ano);

        System.out.println(mainData.getMesExtenso());
        System.out.println(mainData.isBissexto());
        System.out.println(mainData.compara(outraData));

        

    }
}
