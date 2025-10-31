package d2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* compiled from: SystemClock.java */
/* loaded from: classes.dex */
public final class s implements b {
    @Override // d2.b
    public final long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // d2.b
    public final t b(Looper looper, Handler.Callback callback) {
        return new t(new Handler(looper, callback));
    }

    @Override // d2.b
    public final long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override // d2.b
    public final void c() {
    }
}
