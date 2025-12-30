/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */

package com.mycompany.app.exceptions;

/**
 *
 * @author ssandorov
 */
public class TaskException extends Exception {

    /**
     * Creates a new instance of <code>TaskException</code> without detail message.
     */
    public TaskException() {
    }


    /**
     * Constructs an instance of <code>TaskException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public TaskException(String msg) {
        super(msg);
    }
}
