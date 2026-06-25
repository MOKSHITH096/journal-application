package com.Demo.gernalApp.repository;

import com.Demo.gernalApp.entity.journalEntry;
import com.Demo.gernalApp.entity.journalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface journalEntryRepository extends MongoRepository<journalEntry, ObjectId> {

}
