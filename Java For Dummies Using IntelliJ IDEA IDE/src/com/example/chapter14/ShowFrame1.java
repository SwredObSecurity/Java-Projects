//Java For Dummies Listing 14-4: How to Change the ShowFrame Code
package com.example.chapter14;
import com.burdbrain.frames.ArtFrame;

public class ShowFrame1 {
    public static void main(String [] args) {
        var artFrame = new ArtFrame(new DrawingWide());

        artFrame.setSize(200,100);
        artFrame.setVisible(true);
    }
}