package com.Demo.gernalApp.entity;

import com.Demo.gernalApp.enums.Sentiment;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

import java.security.PrivateKey;

@Document(collection = "journal_entries")
@Data
@NoArgsConstructor
public class journalEntry {

    @Id
    private ObjectId id;

    private String content;

    @NonNull  /*annotations of lombok*/
    private String title;

    private LocalDateTime date;

    private Sentiment sentiment;
}
