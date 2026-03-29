//Java For Dummies Listing 13-5: Yet Another Exception
package com.example.inventory;

public class NumberTooLargeException extends OutOfRangeException {
    public NumberTooLargeException(String message) {
        super("A value is too large. \n"+message);
    }
}
