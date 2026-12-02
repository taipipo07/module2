package Exercises.quanlydanhsach.entity;

public class ReferenceBook extends Book {
    private String topic;
    private String owner;

    public ReferenceBook(String topic, String owner) {
        this.topic = topic;
        this.owner = owner;
    }

    public ReferenceBook(String id, String name, int price, String topic, String owner) {
        super(id, name, price);
        this.topic = topic;
        this.owner = owner;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "ReferenceBook{" +
                "Chu de='" + topic + '\'' +
                ", Tac Gia='" + owner + '\'' +
                '}';
    }
}
