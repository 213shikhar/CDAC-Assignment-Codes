public class GenericAdditionExample {
    public static <T extends Number> T add(T num1, T num2) {
        if (num1 == null || num2 == null) {
            throw new IllegalArgumentException("Numbers cannot be null.");
        }
        double sumAsDouble = num1.doubleValue() + num2.doubleValue();
        if (num1 instanceof Integer) {
            return (T) Integer.valueOf((int) sumAsDouble);
        }

        else if (num1 instanceof Double){
            return (T) Double.valueOf(sumAsDouble);
        }

        else if (num1 instanceof Long) {
                    return (T) Long.valueOf((long) sumAsDouble);
        } 
        
        else if (num1 instanceof Float) {
                    return (T) Float.valueOf((float) sumAsDouble);
        } 
        
        else if (num1 instanceof Short) {
                    return (T) Short.valueOf((short) sumAsDouble);
        } 
        
        else if (num1 instanceof Byte) {
                    return (T) Byte.valueOf((byte) sumAsDouble);
        }
        
        else {
            return (T) Double.valueOf(sumAsDouble);
        }
    }

    public static void main(String[] args) {
        Integer a = 10;
        Integer b = 20;
        Integer sumInt = add(a, b);
        System.out.println("Integer Sum: " + sumInt); // Output: 30

        Double x = 10.5;
        Double y = 20.3;
        Double sumDouble = add(x, y);
        System.out.println("Double Sum: " + sumDouble); // Output: 30.8
    }
}