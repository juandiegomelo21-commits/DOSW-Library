package edu.eci.dosw.library.persistence.inmemory;

import edu.eci.dosw.library.core.model.Loan;
import edu.eci.dosw.library.persistence.LoanRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryLoanRepository implements LoanRepository {

    private final Map<String, Loan> store = new HashMap<>();

    @Override
    public Loan save(Loan loan) {
        store.put(loan.getId(), loan);
        return loan;
    }

    @Override
    public Optional<Loan> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }

    @Override
    public List<Loan> findActiveByUserId(String userId) {
        return store.values().stream()
                .filter(l -> l.getUser() != null
                        && l.getUser().getId().equals(userId)
                        && l.isStatus())
                .collect(Collectors.toList());
    }
}
