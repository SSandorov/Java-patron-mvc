/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */

package com.mycompany.app.exceptions;

/**
 *
 * @author ssandorov
 */
public class TaskValidationException extends Exception {

    /**
     * Creates a new instance of <code>TaskValidationException</code> without detail message.
     */
    public TaskValidationException() {
    }


    /**
     * Constructs an instance of <code>TaskValidationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public TaskValidationException(String msg) {
        super(msg);
    }
}
