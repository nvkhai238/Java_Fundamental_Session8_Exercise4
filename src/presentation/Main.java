package presentation;
import module.Rectangle;

public class Main {
    static void main(String[] args) {
        Rectangle r1 = new Rectangle(3.0, 4.0);
        Rectangle r2 = new Rectangle(5.0, 2.0);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println("Rectangle 1: " + r1.toString());
        System.out.println("Rectangle 2: " + r2.toString());
        System.out.println("Rectangle 3: " + r3.toString());
        System.out.println();

        Rectangle maxRect = r1;
        String maxName = "Rectangle 1";
        boolean hasDuplicate = false;

        if (r2.getArea() > maxRect.getArea()) {
            maxRect = r2;
            maxName = "Rectangle 2";
            hasDuplicate = false;
        } else if (r2.getArea() == maxRect.getArea()) {
            hasDuplicate = true;
        }

        if (r3.getArea() > maxRect.getArea()) {
            maxRect = r3;
            maxName = "Rectangle 3";
            hasDuplicate = false;
        } else if (r3.getArea() == maxRect.getArea()) {
            hasDuplicate = true;
        }

        if (hasDuplicate) {
            System.out.println("Có nhiều hình chữ nhật có cùng diện tích lớn nhất bằng nhau.");
        }

        System.out.println("Largest area = " + maxRect.getArea() +
                " (" + maxName + ": width=" + maxRect.getWidth() +
                ", height=" + maxRect.getHeight() + ")");
    }
}
