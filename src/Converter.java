class Converter {
    private Object value;

    public Converter(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public void compound(String str) {
        if (value instanceof String) {
            value = value + str;
        } else {
            System.out.println("Error: value is not a string");
        }
    }

    public void add(int num) {
        if (value instanceof Integer) {
            value = (Integer) value + num;
        } else {
            System.out.println("Error: value is not an integer");
        }
    }

    public void subtract(int num) {
        if (value instanceof Integer) {
            value = (Integer) value - num;
        } else {
            System.out.println("Error: value is not an integer");
        }
    }

    public void multiply(int num) {
        if (value instanceof Integer) {
            value = (Integer) value * num;
        } else {
            System.out.println("Error: value is not an integer");
        }
    }

    public void divide(int num) {
        if (value instanceof Integer && num != 0) {
            value = (Integer) value / num;
        } else {
            System.out.println("Error: value is not an integer or division by zero");
        }
    }

    public void and(boolean boolValue) {
        if (value instanceof Boolean) {
            value = (Boolean) value && boolValue;
        } else {
            System.out.println("Error: value is not a boolean");
        }
    }

    public void or(boolean boolValue) {
        if (value instanceof Boolean) {
            value = (Boolean) value || boolValue;
        } else {
            System.out.println("Error: value is not a boolean");
        }
    }

    public void not() {
        if (value instanceof Boolean) {
            value = !(Boolean) value;
        } else {
            System.out.println("Error: value is not a boolean");
        }
    }

    public void changeChar(char newChar) {
        if (value instanceof Character) {
            value = newChar;
        } else {
            System.out.println("Error: value is not a character");
        }
    }

    public Object clone() {
        return new Converter(value);
    }

    public void delete() {
        value = null;
    }
}
