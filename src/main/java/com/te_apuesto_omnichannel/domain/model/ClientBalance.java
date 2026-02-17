package com.te_apuesto_omnichannel.domain.model;

import java.math.BigDecimal;

public class ClientBalance {
    private Long clientId;
    private BigDecimal balance;

    public ClientBalance(Long clientId, BigDecimal balance) {
        this.clientId = clientId;
        this.balance = balance;
    }

    public Long getClientId() { return clientId; }
    public BigDecimal getBalance() { return balance; }
}
