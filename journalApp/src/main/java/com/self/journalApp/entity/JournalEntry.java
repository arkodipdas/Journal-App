package com.self.journalApp.entity;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Data
@Document(collection="journal_entries")
@NoArgsConstructor
public class JournalEntry {
@Id//Primary Key
private ObjectId id;
@NonNull
private String title;

private String content;

private LocalDateTime date;


}
