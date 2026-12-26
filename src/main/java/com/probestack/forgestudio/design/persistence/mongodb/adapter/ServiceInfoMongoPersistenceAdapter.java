package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.ServiceInfoDomainRepository;
import com.probestack.forgestudio.design.model.ServiceInfo;
import com.probestack.forgestudio.design.persistence.mongodb.document.ServiceInfoDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.ServiceInfoMongoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class ServiceInfoMongoPersistenceAdapter implements ServiceInfoDomainRepository {
    private final ServiceInfoMongoRepository repository;

    public ServiceInfoMongoPersistenceAdapter(ServiceInfoMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ServiceInfo save(ServiceInfo serviceInfo) {
        ServiceInfoDocument document = toDocument(serviceInfo);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<ServiceInfo> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<ServiceInfo> findAll() {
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

    private ServiceInfoDocument toDocument(ServiceInfo serviceInfo) {
        ServiceInfoDocument document = new ServiceInfoDocument();
        BeanUtils.copyProperties(serviceInfo, document);
        return document;
    }

    private ServiceInfo toDomain(ServiceInfoDocument document) {
        ServiceInfo domain = new ServiceInfo();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}
