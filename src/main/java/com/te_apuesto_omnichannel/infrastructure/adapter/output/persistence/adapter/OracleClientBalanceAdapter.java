package com.te_apuesto_omnichannel.infrastructure.adapter.output.persistence.adapter;

import com.te_apuesto_omnichannel.application.port.output.GetClientBalancePort;
import com.te_apuesto_omnichannel.domain.model.ClientBalance;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.Map;

//GetClientBalancePort
@Component
public class OracleClientBalanceAdapter implements GetClientBalancePort {

    private final SimpleJdbcCall simpleJdbcCall;

    public OracleClientBalanceAdapter(JdbcTemplate jdbcTemplate) {
        this.simpleJdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("PLAYER_WALLET") // schema
                .withCatalogName("WALLET")       // package
                .withProcedureName("SP_GET_CLIENT_BALANCE")
                .withoutProcedureColumnMetaDataAccess() // CLAVE
                .declareParameters(
                        new SqlOutParameter("p_balance", Types.NUMERIC), // OUT
                        new SqlParameter("p_client_id", Types.NUMERIC)   // IN
                );
    }

    @Override
    public ClientBalance getClientBalance(Long clientId) {

        Map<String, Object> result = simpleJdbcCall.execute(
                Map.of("p_client_id", clientId)
        );

        BigDecimal balance = (BigDecimal) result.get("p_balance");

        return new ClientBalance(clientId, balance);
    }
}
