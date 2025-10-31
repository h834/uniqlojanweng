package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public abstract class c1 extends d0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34906f = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f34907c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f34908d;

    /* renamed from: e, reason: collision with root package name */
    public zr.h<t0<?>> f34909e;

    public final void J0(boolean z10) {
        long j10;
        long j11 = this.f34907c;
        if (z10) {
            j10 = 4294967296L;
        } else {
            j10 = 1;
        }
        long j12 = j11 - j10;
        this.f34907c = j12;
        if (j12 <= 0 && this.f34908d) {
            shutdown();
        }
    }

    public final void K0(@NotNull t0<?> t0Var) {
        zr.h<t0<?>> hVar = this.f34909e;
        if (hVar == null) {
            hVar = new zr.h<>();
            this.f34909e = hVar;
        }
        hVar.addLast(t0Var);
    }

    public final void L0(boolean z10) {
        long j10;
        long j11 = this.f34907c;
        if (z10) {
            j10 = 4294967296L;
        } else {
            j10 = 1;
        }
        this.f34907c = j10 + j11;
        if (!z10) {
            this.f34908d = true;
        }
    }

    public final boolean M0() {
        if (this.f34907c >= 4294967296L) {
            return true;
        }
        return false;
    }

    public long N0() {
        if (!O0()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final boolean O0() {
        t0<?> removeFirst;
        zr.h<t0<?>> hVar = this.f34909e;
        if (hVar == null) {
            return false;
        }
        if (hVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = hVar.removeFirst();
        }
        t0<?> t0Var = removeFirst;
        if (t0Var == null) {
            return false;
        }
        t0Var.run();
        return true;
    }

    public void shutdown() {
    }
}
