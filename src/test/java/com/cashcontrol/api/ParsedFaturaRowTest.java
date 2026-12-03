package com.cashcontrol.api;

/**
 * @author Andre
 * 3 de Dezembro. de 2026
 */

import com.cashcontrol.api.service.fatura.ParsedFaturaRow;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/** Que crédito da fatura é o pagamento da anterior, e não um estorno. */
class ParsedFaturaRowTest {

    @ParameterizedTest
    @ValueSource(strings = {"PAGTO DEBITO AUTOMATICO", "PAGAMENTO FATURA", "pagamento on line",
            "deb aut parcial", "DEB. AUT. FATURA", "Débito automático"})
    void creditThatPaysThePreviousInvoice_isAPayment(String description) {
        assertThat(row(description, "1832.83").isInvoicePayment()).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"AZUL WE BPP9874012038 BARUERI BRA", "ESTORNO DEBITO INDEVIDO", "AUTO PECAS DEBORA"})
    void otherCredit_isARefund(String description) {
        assertThat(row(description, "40.00").isInvoicePayment()).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"deb aut parcial", "PAGAMENTO FATURA"})
    void expense_isNeverAPayment(String description) {
        assertThat(row(description, "-40.00").isInvoicePayment()).isFalse();
    }

    private static ParsedFaturaRow row(String description, String signedAmount) {
        return new ParsedFaturaRow(1, LocalDate.of(2026, 11, 9), description, new BigDecimal(signedAmount), null, null);
    }
}
