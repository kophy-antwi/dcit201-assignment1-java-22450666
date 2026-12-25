// Name: Antwi Silas
// Student ID: 22450666
// Question 1

public class MoMoWallet {
        public static final double DAILY_LIMIT = 5000.0;

        private String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private double withdrawnToday;
        private int transactionCount;

        public MoMoWallet(String ownerName, String phoneNumber, String pin) {
            if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
                throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
            }
            if (pin == null || !pin.matches("\\d{4}")) {
                throw new IllegalArgumentException("PIN must be exactly 4 digits");
            }

            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0;
        }
    }

