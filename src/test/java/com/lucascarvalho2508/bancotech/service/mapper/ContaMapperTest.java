package com.lucascarvalho2508.bancotech.service.mapper;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.model.Corrente;
import com.lucascarvalho2508.bancotech.model.Poupanca;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.CorrenteEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.PoupancaEntity;
import com.lucascarvalho2508.bancotech.resource.dto.ContaRespDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ContaMapperTest {

    private ContaMapper mapper;
    private UUID id;
    private String agenciaStr;
    private String numeroContaStr;
    private BigDecimal saldoValor;

    @BeforeEach
    void setUp() {
        mapper = new ContaMapper();
        id = UUID.randomUUID();
        agenciaStr = "001-1";
        numeroContaStr = "12345-6";
        saldoValor = new BigDecimal("1000.00");
    }

    @Test
    void deveConverterPoupancaDomainParaEntity() {
        Poupanca domain = new Poupanca(new AccountId(id), new Agencia(agenciaStr), new NumeroConta(numeroContaStr), new Saldo(saldoValor));
        ContaEntity entity = mapper.toEntity(domain);
        assertNotNull(entity);
        assertTrue(entity instanceof PoupancaEntity);
        assertEquals(id, entity.getId());
    }

    @Test
    void deveConverterCorrenteDomainParaEntity() {
        Corrente domain = new Corrente(new AccountId(id), new Agencia(agenciaStr), new NumeroConta(numeroContaStr), new Saldo(saldoValor));
        ContaEntity entity = mapper.toEntity(domain);
        assertNotNull(entity);
        assertTrue(entity instanceof CorrenteEntity);
        assertEquals(id, entity.getId());
    }

    @Test
    void deveConverterPoupancaEntityParaDomain() {
        PoupancaEntity entity = new PoupancaEntity(id, agenciaStr, numeroContaStr, saldoValor);
        Conta domain = mapper.toDomain(entity);
        assertNotNull(domain);
        assertTrue(domain instanceof Poupanca);
        assertEquals(id, domain.getId().getValue());
    }

    @Test
    void deveConverterCorrenteEntityParaDomain() {
        CorrenteEntity entity = new CorrenteEntity(id, agenciaStr, numeroContaStr, saldoValor);
        Conta domain = mapper.toDomain(entity);
        assertNotNull(domain);
        assertTrue(domain instanceof Corrente);
        assertEquals(id, domain.getId().getValue());
    }
    
    @Test
    void deveConverterPoupancaDomainParaDTO() {
        Poupanca domain = new Poupanca(new AccountId(id), new Agencia(agenciaStr), new NumeroConta(numeroContaStr), new Saldo(saldoValor));
        ContaRespDTO dto = mapper.toDTO(domain);
        assertNotNull(dto);
        assertEquals(id, dto.getId());
        assertEquals(agenciaStr, dto.getAgencia());
        assertEquals(numeroContaStr, dto.getNumeroConta());
        assertEquals(saldoValor, dto.getSaldo());
        assertEquals("POUPANCA", dto.getTipoConta());
    }

    @Test
    void deveConverterCorrenteDomainParaDTO() {
        Corrente domain = new Corrente(new AccountId(id), new Agencia(agenciaStr), new NumeroConta(numeroContaStr), new Saldo(saldoValor));
        ContaRespDTO dto = mapper.toDTO(domain);
        assertNotNull(dto);
        assertEquals(id, dto.getId());
        assertEquals(agenciaStr, dto.getAgencia());
        assertEquals(numeroContaStr, dto.getNumeroConta());
        assertEquals(saldoValor, dto.getSaldo());
        assertEquals("CORRENTE", dto.getTipoConta());
    }

    @Test
    void deveRetornarNullQuandoEntradaForNull() {
        assertNull(mapper.toEntity(null));
        assertNull(mapper.toDomain(null));
        assertNull(mapper.toDTO(null));
    }

    @Test
    void deveLancarExcecaoAoConverterEntityParaDomainComDadosInvalidos() {
        PoupancaEntity entityInvalida = new PoupancaEntity(id, "AGENCIA_INVALIDA", numeroContaStr, saldoValor);
        assertThrows(IllegalArgumentException.class, () -> mapper.toDomain(entityInvalida));
    }
}
