package com.example.ormFirst.repository;

import com.example.ormFirst.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.rmi.server.ObjID;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {


}
