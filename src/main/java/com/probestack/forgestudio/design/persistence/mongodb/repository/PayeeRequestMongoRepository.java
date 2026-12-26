package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.PayeeRequestDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for PayeeRequest documents.
 */
public interface PayeeRequestMongoRepository extends MongoRepository<PayeeRequestDocument, String> {
}
