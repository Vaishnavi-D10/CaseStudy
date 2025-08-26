package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import com.eshopping.WalletService.pojo.Ewallet;
import com.eshopping.WalletService.pojo.Statement;
import com.eshopping.WalletService.repository.EwalletRepository;
import com.eshopping.WalletService.repository.StatementsRepository;
import com.eshopping.WalletService.service.EwalletServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class WalletServiceApplicationTests {

	@Mock
    private EwalletRepository ewalletRepo;

    @Mock
    private StatementsRepository statementRepo;

    @InjectMocks
    private EwalletServiceImpl service;

    private Ewallet testWallet;

    @BeforeEach
    public void setup() {
        testWallet = new Ewallet(1, 1000.0, null);
    }

    @Test
    public void testAddWallet() {
        when(ewalletRepo.save(testWallet)).thenReturn(testWallet);
        Ewallet saved = service.addWallet(testWallet);
        assertEquals(testWallet, saved);
        verify(ewalletRepo, times(1)).save(testWallet);
    }

    @Test
    public void testGetWallets() {
        List<Ewallet> wallets = Arrays.asList(testWallet);
        when(ewalletRepo.findAll()).thenReturn(wallets);
        List<Ewallet> result = service.getWallets();
        assertEquals(1, result.size());
    }

    @Test
    public void testGetById() {
        when(ewalletRepo.findById(1)).thenReturn(Optional.of(testWallet));
        Ewallet wallet = service.getById(1);
        assertNotNull(wallet);
        assertEquals(1000.0, wallet.getCurrentBalance());
    }

    @Test
    public void testAddMoney() {
        service.addMoney(testWallet, 500.0, "Deposit");

        assertEquals(1500.0, testWallet.getCurrentBalance());
        verify(ewalletRepo).save(testWallet);
        verify(statementRepo).save(any(Statement.class));
    }

    @Test
    public void testWithdrawMoney() {
        service.addMoney(testWallet, -200.0, "Withdraw");

        assertEquals(800.0, testWallet.getCurrentBalance());
        verify(ewalletRepo).save(testWallet);
        verify(statementRepo).save(any(Statement.class));
    }

    @Test
    public void testUpdateWithOrderId() {
        service.update(testWallet, 300.0, "Payment", 101);

        assertEquals(1300.0, testWallet.getCurrentBalance());
        verify(ewalletRepo).save(testWallet);
        verify(statementRepo).save(any(Statement.class));
    }

    @Test
    public void testGetStatementsById() {
        Statement s = new Statement(1, "Deposit", 200.0, LocalDateTime.now(), 0, "Added");
        testWallet.setStatements(Arrays.asList(s));
        when(ewalletRepo.findById(1)).thenReturn(Optional.of(testWallet));
        List<Statement> result = service.getStatementsById(1);
        assertEquals(1, result.size());
    }

    @Test
    public void testGetStatements() {
        Statement s = new Statement(1, "Deposit", 200.0, LocalDateTime.now(), 0, "Added");
        when(statementRepo.findAll()).thenReturn(Arrays.asList(s));
        List<Statement> result = service.getStatements();
        assertEquals(1, result.size());
    }

    @Test
    public void testDeleteWalletById() {
        doNothing().when(ewalletRepo).deleteById(1);
        service.deleteById(1);
        verify(ewalletRepo).deleteById(1);
    }

    @Test
    public void testAddStatement() {
        Statement statement = new Statement(0, "Deposit", 200.0, null, 0, "Test deposit");
        when(ewalletRepo.findById(1)).thenReturn(Optional.of(testWallet));
        service.addStatement(1, statement);
        verify(statementRepo).save(statement);
        verify(ewalletRepo).save(testWallet);
        assertEquals(1200.0, testWallet.getCurrentBalance());
    }
}