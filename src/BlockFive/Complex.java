package BlockFive;

public class Complex {
    private int real;
    private int image;
    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }
    public Complex() {
        this(3, 5);
    }
    @Override
    public String toString() {
        return real + " + " + image + "i";
    }
    public interface CompexAbstractFactory {
        Complex createComplex();
        Complex CreateComplex(int real, int image);
    }
    public static class ConcreteFactory implements CompexAbstractFactory {
        @Override
        public Complex createComplex() {
            return new Complex();
        }
        @Override
        public Complex CreateComplex(int real, int image) {
            return new Complex(real, image);
        }
    }
    public static void main(String[] args) {
        CompexAbstractFactory factory = new ConcreteFactory();
        Complex c1 = factory.createComplex();
        Complex c2 = factory.CreateComplex(5, 10);
        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
    }
}