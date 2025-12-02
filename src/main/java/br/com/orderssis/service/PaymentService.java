package br.com.orderssis.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class PaymentService {


    private final int attempts;
    private final long delayMs;


    public PaymentService(
            @Value("${payment.retry.attempts:3}") int attempts,
            @Value("${payment.retry.delay-ms:200}") long delayMs) {
        this.attempts = attempts;
        this.delayMs = delayMs;
    }


    /**
     * Simula uma chamada de pagamento com retry simples.
     * Retorna true se pagamento aprovado.
     */
    public boolean processPayment(double amount) {
        int tried = 0;
        while (tried < attempts) {
            tried++;
// Simula chance de falha (30% de sucesso)
            boolean success = ThreadLocalRandom.current().nextInt(100) < 70;
            if (success) {
                return true;
            }
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }
}
