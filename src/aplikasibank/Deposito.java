/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public class Deposito extends akunRekening {

    public Deposito(int saldoAwal, String nama, String no_rek) {
        super(saldoAwal, nama, no_rek);
    }

    @Override
    public void cetakBukti() {
        System.out.println("INI REKENING TABUNGAN! " + getSecretNoRek());
    }
    
}
