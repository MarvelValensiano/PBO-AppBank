/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public class AplikasiBank {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SaldoTidakCukup {
        Tabungan tabungan1 = new Tabungan(10000000, "Novrido", "572423241");
        Deposito deposito1 = new Deposito(20000000, "Awang", "9243791782");
        
        //Tabungan
        System.out.println("===Tabungan===");
        tabungan1.cekSaldo();
        tabungan1.cetakBukti();
        
        //Deposito
        System.out.println("===Deposito===");
        deposito1.cekSaldo();
        deposito1.cetakBukti();
        
        //Menarik Uang
        System.out.println("===Menarik===");
        tabungan1.cekSaldo();
        tabungan1.tarikTunai(100000);
        
        tabungan1.cekSaldo();
        try {
            tabungan1.tarikTunai(50000000);
        } catch (SaldoTidakCukup e){
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaksi Tabungan Selesai");
        }
        
        
        //KartuKredit
        KartuKredit kartukredit1 = new KartuKredit();
        kartukredit1.tarikTunai(500000);
        
        
    }
}
