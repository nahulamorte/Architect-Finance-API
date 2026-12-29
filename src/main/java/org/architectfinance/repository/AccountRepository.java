package org.architectfinance.repository;

import org.architectfinance.model.Account;
import org.architectfinance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByUser(User user);
    Optional<Account> findByUserId(Long id);
    Optional<Account> findByAlias(String alias);
    Optional<Account> findByCbu(String cbu);
    boolean existsByAlias(String alias);
    boolean existsByCbu(String cbu);
    boolean existsByIban(String iban);

}
