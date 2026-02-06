package edu.cmu.cs.cs214.lab02.shapes;

import edu.cmu.cs.cs214.lab02.Renderer;

public class Square implements Shape {

    // ✅ information hiding
    private final double sideLen;

    public Square(double sideLen) {
        this.sideLen = sideLen;
    }

    // (хэрвээ хэрэгтэй бол үлдээнэ, үгүй бол авч хаяж болно)
    public double getArea() {
        return sideLen * sideLen;
    }

    // ✅ Shape интерфэйсийн шаардлагыг биелүүлж байна
    @Override
    public void draw(Renderer renderer) {
        // Square бол Rectangle-ийн special case
        renderer.drawRectangle((int) sideLen, (int) sideLen);
    }
}
