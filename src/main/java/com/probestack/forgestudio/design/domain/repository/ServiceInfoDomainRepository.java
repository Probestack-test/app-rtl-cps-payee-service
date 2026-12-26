package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.ServiceInfo;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for ServiceInfo domain operations.
 */
public interface ServiceInfoDomainRepository {
    ServiceInfo save(ServiceInfo serviceInfo);

    Optional<ServiceInfo> findById(String id);

    List<ServiceInfo> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}
