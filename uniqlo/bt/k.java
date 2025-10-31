package bt;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.f0;
import ws.l2;
import ws.m0;
import ws.p0;
import ws.y0;

/* compiled from: LimitedDispatcher.kt */
/* loaded from: classes2.dex */
public final class k extends ws.d0 implements p0 {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f6979p = AtomicIntegerFieldUpdater.newUpdater(k.class, "runningWorkers");

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ws.d0 f6980c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f6982e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final n<Runnable> f6983f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f6984i;
    private volatile int runningWorkers;

    /* compiled from: LimitedDispatcher.kt */
    /* loaded from: classes2.dex */
    public final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public Runnable f6985a;

        public a(@NotNull Runnable runnable) {
            this.f6985a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f6985a.run();
                } catch (Throwable th2) {
                    f0.a(kotlin.coroutines.e.f21798a, th2);
                }
                k kVar = k.this;
                Runnable J0 = kVar.J0();
                if (J0 == null) {
                    return;
                }
                this.f6985a = J0;
                i10++;
                if (i10 >= 16) {
                    ws.d0 d0Var = kVar.f6980c;
                    if (d0Var.I0()) {
                        d0Var.G0(kVar, this);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull dt.l lVar, int i10) {
        p0 p0Var;
        this.f6980c = lVar;
        this.f6981d = i10;
        if (lVar instanceof p0) {
            p0Var = (p0) lVar;
        } else {
            p0Var = null;
        }
        this.f6982e = p0Var == null ? m0.f34955a : p0Var;
        this.f6983f = new n<>();
        this.f6984i = new Object();
    }

    @Override // ws.p0
    public final void C(long j10, @NotNull ws.m mVar) {
        this.f6982e.C(j10, mVar);
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        boolean z10;
        Runnable J0;
        this.f6983f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6979p;
        if (atomicIntegerFieldUpdater.get(this) < this.f6981d) {
            synchronized (this.f6984i) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f6981d) {
                    z10 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z10 = true;
                }
            }
            if (z10 && (J0 = J0()) != null) {
                this.f6980c.G0(this, new a(J0));
            }
        }
    }

    @Override // ws.d0
    public final void H0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        boolean z10;
        Runnable J0;
        this.f6983f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6979p;
        if (atomicIntegerFieldUpdater.get(this) < this.f6981d) {
            synchronized (this.f6984i) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f6981d) {
                    z10 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z10 = true;
                }
            }
            if (z10 && (J0 = J0()) != null) {
                this.f6980c.H0(this, new a(J0));
            }
        }
    }

    public final Runnable J0() {
        while (true) {
            Runnable d5 = this.f6983f.d();
            if (d5 == null) {
                synchronized (this.f6984i) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6979p;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.f6983f.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return d5;
            }
        }
    }

    @Override // ws.p0
    @NotNull
    public final y0 M(long j10, @NotNull l2 l2Var, @NotNull CoroutineContext coroutineContext) {
        return this.f6982e.M(j10, l2Var, coroutineContext);
    }
}
