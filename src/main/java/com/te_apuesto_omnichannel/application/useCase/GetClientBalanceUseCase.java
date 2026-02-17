package com.te_apuesto_omnichannel.application.useCase;

import com.te_apuesto_omnichannel.application.port.output.GetClientBalancePort;
import com.te_apuesto_omnichannel.domain.model.ClientBalance;
import org.springframework.stereotype.Service;

@Service
public class GetClientBalanceUseCase {

    private final GetClientBalancePort getClientBalancePort;

    public GetClientBalanceUseCase(GetClientBalancePort getClientBalancePort) {
        this.getClientBalancePort = getClientBalancePort;
    }

    public ClientBalance execute(Long clientId) {
        return getClientBalancePort.getClientBalance(clientId);
    }
}

