package Classes.Q2;

public class Data {
    private int dia;
    private int mes;
    private int ano;
    private String[] meses = {"Janeiro", "Fevereiro", "Março", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    public Data(int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;

        boolean valido = false;
        int diaNoMes;
        switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12:
                //meses com 31
                diaNoMes = 31;
                break;
            case 4, 6, 9, 11:
                //meses com 30
                diaNoMes = 30;
                break;
            case 2:
                //fevereiro
                if(isBissexto()){
                    diaNoMes = 29;
                }
                else{
                    diaNoMes = 28;
                }
                break;

            default:
                diaNoMes = 1;
                break;
        }
        if (dia < 1 || dia > diaNoMes){
            valido = true;
        }

        if (ano < 1){
            valido = true;
        }
        
        if (valido){
            dia = 1;
            mes = 1;
            ano = 1;
        }
    }

    public Data clone(){
        Data novaData = new Data(this.dia, this.mes, this.ano);
        return novaData;
    }

    public int compara(Data outraData){
        //data iguais
        if (this.equals(outraData)) return 0;

        //anos
        else if (this.ano > outraData.ano){
            return 1;
        }
        else if (this.ano < outraData.ano){
            return -1;
        }

        //meses
        else if (this.mes > outraData.mes){
            return 1;
        }
        else if (this.mes < outraData.mes){
            return -1;
        }

        //dias
        else if (this.dia > outraData.dia){
            return 1;
        }
        else if (this.dia < outraData.dia){
            return -1;
        }

        else{
            return -1;
        }

    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public String getMesExtenso(){
        return meses[mes-1];
    }

    public int getAno() {
        return ano;
    }

    public boolean isBissexto() {
        if ((ano % 4 == 0) && (ano % 100 != 0) || (ano % 400 == 0)){
            return true;
        }
        else{
            return false;
        }
        
    }

    
}
