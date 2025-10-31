package fh;

/* compiled from: ApplicationInfo.kt */
/* loaded from: classes2.dex */
public enum q implements lf.g {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    private final int number;

    q(int i10) {
        this.number = i10;
    }

    @Override // lf.g
    public int getNumber() {
        return this.number;
    }
}
