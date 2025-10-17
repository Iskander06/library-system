public class Magazine extends Item {
    private int issueNumber;
    private String frequency;

    public Magazine(String title, String author, int year, int issueNumber, String frequency) {
        super(title, author, year);
        if (issueNumber <= 0) throw new IllegalArgumentException("Некорректный номер выпуска");
        this.issueNumber = issueNumber;
        this.frequency = frequency;
    }

    public int getIssueNumber() { return issueNumber; }
    public String getFrequency() { return frequency; }

    @Override
    public String toString() {
        return super.toString() + ", Выпуск №" + issueNumber + ", Периодичность: " + frequency;
    }
}