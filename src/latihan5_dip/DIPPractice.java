package latihan5_dip;

import latihan5_dip.good.*; // Import semua interface dan class hasil refactoring

public class DIPPractice {
    public static void main(String[] args) {
        /*
         * LATIHAN 5: DEPENDENCY INVERSION PRINCIPLE (DIP)
         */

        // ===== PART 1: BAD PRACTICE - Melanggar DIP =====
        System.out.println("=== BAD PRACTICE: Melanggar DIP ===\n");

        latihan5_dip.bad.PaymentService badService = new latihan5_dip.bad.PaymentService();
        badService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("PaymentService TIGHTLY COUPLED dengan concrete classes (new ...() di dalam constructor).");
        System.out.println("✗ High-level module depend on low-level modules.");

        System.out.println("\n" + "=".repeat(70));

        // ===== PART 2: GOOD PRACTICE - Mengikuti DIP =====
        System.out.println("\n=== GOOD PRACTICE: Mengikuti DIP ===\n");

        // --- Setup 1: Stripe Payment Gateway ---
        System.out.println("--- Setup 1: Stripe Payment Gateway ---");

        // 1. Inisialisasi Low-Level Modules (Concrete Classes)
        CardValidator cardValidator = new LuhnCardValidator();
        FraudDetector fraudDetector = new RuleBasedFraudDetector();
        PaymentGateway stripeGateway = new StripePaymentGateway();
        TransactionLogger transactionLogger = new DatabaseTransactionLogger();
        NotificationSender notificationSender = new EmailNotificationSender();

        // 2. Inject dependencies ke High-Level Module (PaymentService) via Constructor
        PaymentService stripePaymentService = new PaymentService(
                cardValidator,
                fraudDetector,
                stripeGateway,
                transactionLogger,
                notificationSender
        );

        stripePaymentService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n" + "=".repeat(70));

        // --- Setup 2: (Setup asli yang melibatkan PayPal dihilangkan agar sesuai struktur) ---
        // Jika Anda ingin menguji swapping, Anda harus menambahkan PayPalPaymentGateway.java secara manual.

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Loose coupling: High-level module depend on abstractions.");
        System.out.println("✓ Flexible: Siap untuk swap implementasi (cukup inject class baru).");
        System.out.println("✓ Easy to test: Bisa inject mock objects untuk unit testing.");
    }
}