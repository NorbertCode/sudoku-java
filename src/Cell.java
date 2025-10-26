public class Cell {
    private boolean hasValue;
    private int value;

    public static final int MIN_VALUE = 1;
    public static final int MAX_VALUE = 9;

    public Cell() {
        removeValue();
    }

    public Cell(int value) {
        setValue(value);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (value < MIN_VALUE)
            value = MIN_VALUE;
        else if (value > MAX_VALUE)
            value = MAX_VALUE;

        this.value = value;
        this.hasValue = true;
    }

    public boolean hasValue() {
        return hasValue;
    }

    public void removeValue() {
        this.value = 0;
        hideValue();
    }

    public void hideValue() {
        this.hasValue = false;
    }
}
