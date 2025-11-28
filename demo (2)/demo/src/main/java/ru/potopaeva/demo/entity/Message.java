package ru.potopaeva.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="tbl_message")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ManyToOne
    User recipient;
    @ManyToOne
    User sender;
    String topic;
    String description;
    String status;

    public Message() {
    }

    public Message(User recipient, User sender, String topic, String description, String status) {
        this.recipient = recipient;
        this.sender = sender;
        this.topic = topic;
        this.description = description;
        this.status = status;
    }

    public User getRecipient() {
        return recipient;
    }

    public void setRecipient(User recipient) {
        this.recipient = recipient;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", recipient=" + recipient +
                ", sender=" + sender +
                ", topic='" + topic + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
