package com.aditya.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
@Data // lombok se getter setter automatically generate
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity // define thats this is the table stururte
public class JobPost {
    @Id
    private int postId ;
    private  String postProfile ;
    private String postDesc  ;
    private Integer reqExperience ;
    private List<String> postTechStack ;
}
