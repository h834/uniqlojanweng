package q5;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* compiled from: WorkTimer.java */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String f28102e = g5.l.f("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    public final g5.r f28103a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f28104b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f28105c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Object f28106d = new Object();

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NonNull p5.l lVar);
    }

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final a0 f28107a;

        /* renamed from: b, reason: collision with root package name */
        public final p5.l f28108b;

        public b(@NonNull a0 a0Var, @NonNull p5.l lVar) {
            this.f28107a = a0Var;
            this.f28108b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.f28107a.f28106d) {
                if (((b) this.f28107a.f28104b.remove(this.f28108b)) != null) {
                    a aVar = (a) this.f28107a.f28105c.remove(this.f28108b);
                    if (aVar != null) {
                        aVar.a(this.f28108b);
                    }
                } else {
                    g5.l.d().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f28108b));
                }
            }
        }
    }

    public a0(@NonNull h5.c cVar) {
        this.f28103a = cVar;
    }

    public final void a(@NonNull p5.l lVar) {
        synchronized (this.f28106d) {
            if (((b) this.f28104b.remove(lVar)) != null) {
                g5.l.d().a(f28102e, "Stopping timer for " + lVar);
                this.f28105c.remove(lVar);
            }
        }
    }
}
