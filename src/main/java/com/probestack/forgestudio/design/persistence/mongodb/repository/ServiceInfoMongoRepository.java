package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.ServiceInfoDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for ServiceInfo documents.
 */
public interface ServiceInfoMongoRepository extends MongoRepository<ServiceInfoDocument, String> {
}
