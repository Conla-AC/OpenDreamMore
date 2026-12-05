package net.ccbluex.liquidbounce.features.account;

import java.util.concurrent.CompletableFuture;
import net.ccbluex.liquidbounce.utils.net.ApiException;

public class TheAlteningFutureFacade {
    private final TheAlteningClient the;

    public TheAlteningFutureFacade(TheAlteningClient to2) {
        this.the = to2;
    }

    public CompletableFuture the() {
        CompletableFuture<LicenseData> completableFuture = new CompletableFuture<LicenseData>();
        try {
            completableFuture.complete(this.the.the());
            return completableFuture;
        } catch (ApiException recoveredClass_b7afa8f0cffc2) {
            ApiException recoveredClass_b7afa8f0cffc3;

            completableFuture.completeExceptionally(recoveredClass_b7afa8f0cffc3 = recoveredClass_b7afa8f0cffc2);
            return completableFuture;
        }
    }

    public CompletableFuture be() {
        CompletableFuture<AccountData> completableFuture = new CompletableFuture<AccountData>();
        try {
            completableFuture.complete(this.the.be());
            return completableFuture;
        } catch (ApiException recoveredClass_b7afa8f0cffc2) {
            ApiException recoveredClass_b7afa8f0cffc3;

            completableFuture.completeExceptionally(recoveredClass_b7afa8f0cffc3 = recoveredClass_b7afa8f0cffc2);
            return completableFuture;
        }
    }

    public CompletableFuture the(String text) {
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        ApiException caughtFailure;
        try {
            Boolean flag = this.the.the(text);

            completableFuture.complete(flag);
            return completableFuture;
        } catch (ApiException exception) {
            caughtFailure = exception;
        }

        completableFuture.completeExceptionally(caughtFailure);
        return completableFuture;
    }

    public CompletableFuture be(String text) {
        ApiException recoveredClass_b7afa8f0cffc2;
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        try {
            Boolean flag = this.the.be(text);

            completableFuture.complete(flag);
            return completableFuture;
        } catch (ApiException recoveredClass_b7afa8f0cffc3) {
            recoveredClass_b7afa8f0cffc2 = recoveredClass_b7afa8f0cffc3;
        }

        completableFuture.completeExceptionally(recoveredClass_b7afa8f0cffc2);
        return completableFuture;
    }
}
