package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class ExoTimeoutException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExoTimeoutException(int i10) {
        super(r2);
        String str;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    str = "Undefined timeout.";
                } else {
                    str = "Detaching surface timed out.";
                }
            } else {
                str = "Setting foreground mode timed out.";
            }
        } else {
            str = "Player release timed out.";
        }
    }
}
