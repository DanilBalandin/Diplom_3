package testAccountData;


import accountProfile.Account;

import java.util.UUID;

public class TestAccountBuilder {

    public static Account createRandomAccount() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        return new Account(
                "user." + uniqueId + "@testmail.com",
                "TestAccount_" + uniqueId,
                "samplePassword@" + uniqueId
        );
    }
}
