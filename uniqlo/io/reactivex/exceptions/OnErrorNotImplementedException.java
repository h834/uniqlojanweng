package io.reactivex.exceptions;

/* loaded from: classes2.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OnErrorNotImplementedException(Throwable th2) {
        super(r0, th2 == null ? new NullPointerException() : th2);
        String str;
        if (th2 != null) {
            str = th2.getMessage();
        } else {
            str = null;
        }
    }
}
