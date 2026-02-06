package edu.cmu.cs.cs214.lab02;

import edu.cmu.cs.cs214.lab02.shapes.Shape;
import edu.cmu.cs.cs214.lab02.shapes.Rectangle;

public class Main {
  public static void main(String[] args) {
    Renderer renderer = new Renderer();

    Shape s = new Rectangle(4, 3);
    renderer.draw(s);
  }
}
