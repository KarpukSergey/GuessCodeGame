/** Уровни сложности */
public enum Difficulty {
    EASY(2), MEDIUM(4), HARD(6);

    private final int length;

    Difficulty(int length) {
        this.length = length;
    }

    public int getLength() {
        return length;
    }
}
