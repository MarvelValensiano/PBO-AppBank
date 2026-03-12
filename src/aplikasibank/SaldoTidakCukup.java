/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package aplikasibank;

/**
 *
 * @author lenovo
 */
public class SaldoTidakCukup extends Exception {

    /**
     * Creates a new instance of <code>SaldoTidakCukup</code> without detail
     * message.
     */
    public SaldoTidakCukup() {
    }

    /**
     * Constructs an instance of <code>SaldoTidakCukup</code> with the specified
     * detail message.
     *
     * @param msg the detail message.
     */
    public SaldoTidakCukup(String msg) {
        super(msg);
    }
}
