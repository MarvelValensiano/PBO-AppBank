/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public class Tabungan extends akunRekening implements TransaksiATM{    

    public Tabungan(int saldoAwal, String nama, String no_rek) {
        super(saldoAwal, nama, no_rek);
    }

    @Override
    public void cetakBukti() {
        System.out.println("INI REKENING TABUNGAN! " + getSecretNoRek());
    }

    @Override
    public void tarikTunai(int nominal) throws SaldoTidakCukup {
        if(nominal > saldo){
            throw new SaldoTidakCukup("Gagal Menarik saldo, saldo tidak mencukupi. sisa saldo: " + saldo);
        }
        saldo = saldo - nominal;
        System.out.println("Berhasil Menarik, sisa saldo: RP." + saldo);
    }
    
}
