public class Cell {
    private int value;
    private boolean modifiable = false;

    public static final int MIN_VALUE = 1;
    public static final int MAX_VALUE = 9;

    public Cell() {
        removeValue();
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
    }

    public boolean hasValue() {
        return this.value != -1;
    }

    public void removeValue() {
        this.value = -1;
    }

    public boolean isModifiable() {
        return modifiable;
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }
}
