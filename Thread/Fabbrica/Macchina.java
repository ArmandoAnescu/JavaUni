package Fabbrica;

public class Macchina extends Thread{
    Produzione p;

    public Macchina(Produzione p){
        this.p=p;
    }

    public void run(){
        int i=0;
        while (i<35) {
            try{
                Thread.sleep(550);
                p.incremento();
            }catch(InterruptedException e){

            }
            i++;
        }        
    }
}
