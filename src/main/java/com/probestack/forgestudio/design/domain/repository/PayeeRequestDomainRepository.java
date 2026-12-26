package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.PayeeRequest;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for PayeeRequest domain operations.
 */
public interface PayeeRequestDomainRepository {
    PayeeRequest save(PayeeRequest payeeRequest);

    Optional<PayeeRequest> findById(String id);

    List<PayeeRequest> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}
