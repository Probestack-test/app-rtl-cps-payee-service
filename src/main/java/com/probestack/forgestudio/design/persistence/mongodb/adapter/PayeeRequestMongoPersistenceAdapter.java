package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.PayeeRequestDomainRepository;
import com.probestack.forgestudio.design.model.PayeeRequest;
import com.probestack.forgestudio.design.persistence.mongodb.document.PayeeRequestDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.PayeeRequestMongoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PayeeRequestMongoPersistenceAdapter implements PayeeRequestDomainRepository {
    private final PayeeRequestMongoRepository repository;

    public PayeeRequestMongoPersistenceAdapter(PayeeRequestMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public PayeeRequest save(PayeeRequest payeeRequest) {
        PayeeRequestDocument document = toDocument(payeeRequest);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<PayeeRequest> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<PayeeRequest> findAll() {
        return repository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    private PayeeRequestDocument toDocument(PayeeRequest payeeRequest) {
        PayeeRequestDocument document = new PayeeRequestDocument();
        BeanUtils.copyProperties(payeeRequest, document);
        return document;
    }

    private PayeeRequest toDomain(PayeeRequestDocument document) {
        PayeeRequest domain = new PayeeRequest();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}
