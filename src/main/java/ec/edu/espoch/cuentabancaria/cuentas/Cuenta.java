
package ec.edu.espoch.cuentabancaria.cuentas;


public class Cuenta {
    protected float saldo;
    protected int consignaciones =0;
    protected int retiros =0;
    protected float tasaAnual;
    protected float comisionMensual =0;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }
    
    public boolean consignar(float cantidad ){
        
       //consignar una cantidad de dinero en la cuenta actualizando su valor 
       saldo=saldo+cantidad;
       
        return false;
    }
    
    public boolean retirar (float cantidad){
        boolean resp=false;
        if (cantidad<=saldo){
            saldo=saldo-cantidad;
        }
        return resp;
    }
    
    public float calcularInteres(){ 
        float calcularInteres=0;
        calcularInteres =(tasaAnual/12)*saldo;
        return calcularInteres;
    }
    
    public void extractoMensual(){
        float calcularInteres=(tasaAnual/12)*saldo;
        saldo=saldo-calcularInteres;
    }
    
    public void imprimir(){   
        System.out.println(saldo);
        System.out.println(consignaciones );
        System.out.println(retiros);
        System.out.println(tasaAnual);
        System.out.println(comisionMensual);
    }

    @Override
    public String toString() {
        return "Cuenta{" + "saldo=" + saldo + ", consignaciones=" + consignaciones + ", retiros=" + retiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + '}';
    }
    
}
