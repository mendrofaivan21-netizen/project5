public class MainGateway {
    public static void main(String[] args) {

        // 🔼 UPCASTING (WAJIB ADA KOMENTAR)
        Payment[] payments = new Payment[2];
        payments[0] = new EWallet();     // Upcasting: EWallet → Payment
        payments[1] = new CreditCard();  // Upcasting: CreditCard → Payment

        // Loop
        for (Payment p : payments) {

            p.process(100000); // Polymorphism terjadi di sini

            // 🔽 DOWNCASTING + instanceof
            if (p instanceof EWallet) {
                EWallet ew = (EWallet) p; // Downcasting
                ew.inputPin();
            }

            System.out.println("-------------------");
        }

        // Contoh Overloading
        Payment p = new Payment();
        p.process(50000, "DISKON50");
    }
}
