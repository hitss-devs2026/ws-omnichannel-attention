package com.te_apuesto_omnichannel.application.port.output;

import com.te_apuesto_omnichannel.domain.model.ClientBalance;

public interface GetClientBalancePort {
    ClientBalance getClientBalance(Long clientId);
}
