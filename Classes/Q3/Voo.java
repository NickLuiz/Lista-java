package Classes.Q3;

import Classes.Q2.Data;

public class Voo {
    private int numero;
    private Data dataVoo;
    private boolean[] passageiros = new boolean[100];

    public Voo(int numero, Data dataVoo){
        this.numero = numero;
        this.dataVoo = dataVoo;
    }

    public int proximoLivre(){
        for(int i = 0; i < passageiros.length; i++){
            if (passageiros[i] == false) {
                return i+1;
            }
        }
        return 0;
    }

    public boolean verifica(int cadeira){
        if(this.passageiros[cadeira] == true){
            return true;
        }
        else return false;

    }

    public boolean ocupa(int cadeira){
        if(this.passageiros[cadeira] == false){
            this.passageiros[cadeira] = true;
            return true;
        }
        else return false;
    }

    public int vagas(){
        int cont = 0;
        for (int i = 0; i < passageiros.length; i++){
            if (passageiros[i] == false){
                cont++;
            }
        }
        return cont;
    }

    public int getVoo(){
        return this.numero;
    }

    public Data getData(){
        return this.dataVoo;
    }

    public Voo clone(){
        Voo cloneVoo = new Voo(this.numero, this.dataVoo);
        return cloneVoo;
    }
}
