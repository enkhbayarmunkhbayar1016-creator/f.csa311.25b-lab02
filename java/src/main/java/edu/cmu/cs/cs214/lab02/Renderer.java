package edu.cmu.cs.cs214.lab02;

import edu.cmu.cs.cs214.lab02.shapes.Shape;

public class Renderer {

  public void draw(Shape shape) {
    shape.draw(this);
  }

  public void drawRectangle(double sideLen, double sideLen2) {
    System.out.println("Drawing rectangle: " + sideLen + " x " + sideLen2);
    // энд анхны rectangle-аа зурдаг кодоо тавина
  }

  public void drawCircle(int radius) {
    System.out.println("Drawing circle: r=" + radius);
  }
}
