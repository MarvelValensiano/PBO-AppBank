/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public interface TransaksiATM {
    void tarikTunai(int nominal) throws SaldoTidakCukup;
}
