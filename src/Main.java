public class Main {
    public static void main(String[] args) {
        Converter converter = new Converter("Hello, ");
        converter.compound("world!");
        System.out.println(converter.getValue());

        converter.setValue(10);

        converter.subtract(5);
        System.out.println(converter.getValue());

        converter.multiply(3);
        System.out.println(converter.getValue());

        converter.divide(2);
        System.out.println(converter.getValue());

        converter.setValue(true);

        converter.and(true);
        System.out.println(converter.getValue());

        converter.or(false);
        System.out.println(converter.getValue());

        converter.not();
        System.out.println(converter.getValue());
    }
}