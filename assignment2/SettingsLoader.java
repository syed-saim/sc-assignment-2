package assignment2;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class SettingsLoader {

    private final String settingsFileName;

    public SettingsLoader(String settingsFileName) {
        this.settingsFileName = settingsFileName;
    }

    public Settings loadSettings() throws IOException {
        File file = new File(settingsFileName);

        int userTypeCode = 1;
        String paymentTypeString = "CASH";

        if (!file.exists()) {
            // default settings
            return new Settings(UserType.REGULAR, PaymentType.CASH);
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.startsWith("U")) {
                    userTypeCode = Integer.parseInt(line.substring(2));
                } else if (line.startsWith("P")) {
                    paymentTypeString = line.substring(2);
                }
            }
        }

        UserType userType = UserType.fromCode(userTypeCode);
        PaymentType paymentType = PaymentType.fromString(paymentTypeString);

        return new Settings(userType, paymentType);
    }
}