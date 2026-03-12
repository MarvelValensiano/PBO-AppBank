/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public abstract class akunRekening {
    public String nama;
    private String no_rek;
    protected int saldo;
    
    public akunRekening(int saldoAwal, String nama, String no_rek){
        this.saldo = saldoAwal;
        this.nama = nama;
        this.no_rek = no_rek;
    }
    
    public String getSecretNoRek(){
        return no_rek.substring(0, 3) + "****!";
    }
    
    public void cekSaldo(){
        System.out.println("Saldo anda: Rp." + saldo);
    }
    
    public abstract void cetakBukti();
}
