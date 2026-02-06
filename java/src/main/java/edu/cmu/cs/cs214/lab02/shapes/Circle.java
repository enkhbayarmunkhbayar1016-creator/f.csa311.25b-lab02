package edu.cmu.cs.cs214.lab02.shapes;

import edu.cmu.cs.cs214.lab02.Renderer;

public class Circle implements Shape {
  private final int radius;

  public Circle(int radius) {
    this.radius = radius;
  }

  @Override
  public void draw(Renderer renderer) {
    renderer.drawCircle(radius);
  }
}
