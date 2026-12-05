package net.ccbluex.liquidbounce;


final class VerificationImageDownloadTask implements Runnable {
    public static final VerificationImageDownloadTask the;

    @Override
    public final void run() {}

    VerificationImageDownloadTask() {}

    static {
        the = new VerificationImageDownloadTask();
    }
}
