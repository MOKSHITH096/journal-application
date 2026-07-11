package com.Demo.gernalApp.repository;

import com.Demo.gernalApp.entity.configJournalAppEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface configJournalAppRepository extends MongoRepository<configJournalAppEntity, ObjectId> {


}
