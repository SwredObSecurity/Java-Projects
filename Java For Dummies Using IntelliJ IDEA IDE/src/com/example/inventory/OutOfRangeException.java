//Java For Dummies Listing 13-3: Making Your Own Kind Of Exception
package com.example.inventory;

public class OutOfRangeException extends RuntimeException {
    public OutOfRangeException(String message) {
        super("A value is out of range. \n"+message);
    }
}