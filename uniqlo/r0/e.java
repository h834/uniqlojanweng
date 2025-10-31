package r0;

import android.os.CancellationSignal;

/* compiled from: CancellationSignal.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f28956a;

    /* renamed from: b, reason: collision with root package name */
    public b f28957b;

    /* renamed from: c, reason: collision with root package name */
    public CancellationSignal f28958c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28959d;

    /* compiled from: CancellationSignal.java */
    /* loaded from: classes.dex */
    public static class a {
        public static void a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        public static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* compiled from: CancellationSignal.java */
    /* loaded from: classes.dex */
    public interface b {
        void onCancel();
    }

    public final void a() {
        synchronized (this) {
            if (this.f28956a) {
                return;
            }
            this.f28956a = true;
            this.f28959d = true;
            b bVar = this.f28957b;
            CancellationSignal cancellationSignal = this.f28958c;
            if (bVar != null) {
                try {
                    bVar.onCancel();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f28959d = false;
                        notifyAll();
                        throw th2;
                    }
                }
            }
            if (cancellationSignal != null) {
                a.a(cancellationSignal);
            }
            synchronized (this) {
                this.f28959d = false;
                notifyAll();
            }
        }
    }

    public final void b(b bVar) {
        synchronized (this) {
            while (this.f28959d) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f28957b == bVar) {
                return;
            }
            this.f28957b = bVar;
            if (this.f28956a) {
                bVar.onCancel();
            }
        }
    }
}
