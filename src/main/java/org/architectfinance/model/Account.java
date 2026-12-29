package org.architectfinance.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(precision = 12, scale = 2, nullable = false)
    @Builder.Default private BigDecimal balance = BigDecimal.ZERO;

    @Column(nullable = false, unique = true, length = 22)
    private String cbu;

    @Column(nullable = false, unique = true, length = 30)
    private String iban;

    @Column(nullable = false, unique = true, length = 50)
    private String alias;

    @Column(name = "statement_amount", nullable = false, precision = 12, scale = 2)
    @Builder.Default private BigDecimal statementAmount = BigDecimal.ZERO;

    @Column(nullable = false, length = 5)
    @Enumerated(EnumType.STRING)
    private Currency currency;
}
