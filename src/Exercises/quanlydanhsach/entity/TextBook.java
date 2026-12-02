package Exercises.quanlydanhsach.entity;

public class TextBook extends Book{
    private String subject;
    private int level;

    public TextBook() {
    }
    public TextBook(String subject, int level) {
        this.subject = subject;
        this.level = level;
    }
    public TextBook(String id, String name, int price, String subject, int level) {
        super(id, name, price);
        this.subject = subject;
        this.level = level;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        if (level >= 1 && level <= 12) {
            this.level = level;
        } else {
            System.out.println("Vui lòng nhập từ 1 đến 12.");
        }
    }

    @Override
    public String toString() {
        return "TextBook{" +
                "Mon hoc='" + subject + '\'' +
                ", Lop=" + level +
                '}';
    }
}
