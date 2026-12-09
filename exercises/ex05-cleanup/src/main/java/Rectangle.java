/** A scalable rectangle. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param width the initial width
   * @param height the initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions.
   *
   * @param factor the multiplier to apply to the width and height
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares rectangle areas.
   *
   * @param other the rectangle to compare with
   * @return whether this rectangle has a strictly larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
