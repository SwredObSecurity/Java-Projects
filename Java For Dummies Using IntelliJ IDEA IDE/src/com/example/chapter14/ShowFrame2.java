//Java For Dummies Listing 14-8: Another Change to the ShowFrame Code
package com.example.chapter14;
import com.burdbrain.drawings.DrawingWideBB;
import com.burdbrain.frames.ArtFrame;

public class ShowFrame2 {
    public static void main(String [] args) {
        var artFrame = new ArtFrame(new DrawingWideBB());
        artFrame.setSize(200,100);
        artFrame.setVisible(true);
    }
}