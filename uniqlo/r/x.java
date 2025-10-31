package r;

import android.os.CancellationSignal;

/* compiled from: CancellationSignalProvider.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final a f28953a = new a();

    /* renamed from: b, reason: collision with root package name */
    public CancellationSignal f28954b;

    /* renamed from: c, reason: collision with root package name */
    public r0.e f28955c;

    /* compiled from: CancellationSignalProvider.java */
    /* loaded from: classes.dex */
    public class a {
    }

    /* compiled from: CancellationSignalProvider.java */
    /* loaded from: classes.dex */
    public static class b {
        public static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        public static CancellationSignal b() {
            return new CancellationSignal();
        }
    }
}
