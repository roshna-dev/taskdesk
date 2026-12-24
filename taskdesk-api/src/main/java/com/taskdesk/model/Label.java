package com.taskdesk.model;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name ="labels")
public class Label {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String name;
    @ManyToMany(mappedBy = "labels")
    private Set<Ticket> tickets = new HashSet<>();

    public Label(String name) {
        this.name=name;
    }

//    public Label() {
//    }
//    public Label(String name) {
//        this.name = name;
//    }
//    public Long getId(){
//        return id;
//    }
//    public String getName(){
//        return name;
//    }
//    public void setId(Long id){
//        this.id=id;
//    }
//    public void setName(String name){
//        this.name=name;
//    }
//    public Set<Ticket> getTickets() {
//        return tickets;
//    }
}
