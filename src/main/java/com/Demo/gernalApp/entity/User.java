package com.Demo.gernalApp.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
@NoArgsConstructor
public class User {

    @Id
    private ObjectId id;

    @Indexed(unique = true)  /*annotations of lombok*/
    /* an additional property needed for automatic indexing in applications properties*/
    @NonNull  /*annotations of lombok*/
    private String userName;

    private String EMail;
    private boolean sentimentAnalysis;

    @NonNull
    private String password;

    @DBRef /*creates a link between the two entities*/
    private List<journalEntry> journalEntries = new ArrayList<>();

    private List<String> roles;
}
