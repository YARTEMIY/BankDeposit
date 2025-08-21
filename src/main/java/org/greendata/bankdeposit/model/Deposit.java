package org.greendata.bankdeposit.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "deposits")
public class Deposit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bank_id", nullable = false)
    private Bank bank;

    @Column(name = "open_data", nullable = false)
    private LocalDate openDate;

    @Column(nullable = false)
    private BigDecimal percent;

    @Column(name = "term_in_months", nullable = false)
    private Integer termInMonths;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }

    public BigDecimal getPercent() {
        return percent;
    }

    public void setPercent(BigDecimal percent) {
        this.percent = percent;
    }

    public Integer getTermInMonths() {
        return termInMonths;
    }

    public void setTermInMonths(Integer termInMonths) {
        this.termInMonths = termInMonths;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Deposit deposit = (Deposit) o;
        return Objects.equals(id, deposit.id) && Objects.equals(client, deposit.client) && Objects.equals(bank, deposit.bank) && Objects.equals(openDate, deposit.openDate) && Objects.equals(percent, deposit.percent) && Objects.equals(termInMonths, deposit.termInMonths);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, client, bank, openDate, percent, termInMonths);
    }

    @Override
    public String toString() {
        return "Deposit{" +
                "id=" + id +
                ", client=" + client +
                ", bank=" + bank +
                ", openDate=" + openDate +
                ", percent=" + percent +
                ", termInMonths=" + termInMonths +
                '}';
    }
}
