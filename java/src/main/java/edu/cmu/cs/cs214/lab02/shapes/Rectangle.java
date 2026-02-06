package edu.cmu.cs.cs214.lab02.shapes;

import edu.cmu.cs.cs214.lab02.Renderer;

public class Rectangle implements Shape {
  private final int width;
  private final int height;

  public Rectangle(int width, int height) {
    this.width = width;
    this.height = height;
  }

  @Override
  public void draw(Renderer renderer) {
    renderer.drawRectangle(width, height);
  }
}
