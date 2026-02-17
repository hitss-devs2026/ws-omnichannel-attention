package com.te_apuesto_omnichannel.infrastructure.adapter.input.rest.controller;

import com.te_apuesto_omnichannel.application.useCase.GetClientBalanceUseCase;
import com.te_apuesto_omnichannel.domain.model.ClientBalance;
import org.springframework.web.bind.annotation.*;

//prueba para verificar cambios de ramificacion
@RestController
@RequestMapping("/wallet")
public class WalletController {
//GetClientBalanceUseCase
    private final GetClientBalanceUseCase useCase;

    public WalletController(GetClientBalanceUseCase useCase){
        this.useCase = useCase;
    }

    @GetMapping("/balance/")
    public ClientBalance getBalance(@RequestParam(name = "clientId") Long clientId){
        return useCase.execute(clientId);
    }
}
