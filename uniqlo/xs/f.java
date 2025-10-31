package xs;

import android.os.Handler;
import android.os.Looper;
import bt.q;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.b2;
import ws.l2;
import ws.m;
import ws.r1;
import ws.w0;
import ws.y0;
import ws.z1;

/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes2.dex */
public final class f extends g {
    private volatile f _immediate;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f36392c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36393d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f36394e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final f f36395f;

    public f(Handler handler, String str, boolean z10) {
        this.f36392c = handler;
        this.f36393d = str;
        this.f36394e = z10;
        this._immediate = z10 ? this : null;
        f fVar = this._immediate;
        if (fVar == null) {
            fVar = new f(handler, str, true);
            this._immediate = fVar;
        }
        this.f36395f = fVar;
    }

    @Override // ws.p0
    public final void C(long j10, @NotNull m mVar) {
        d dVar = new d(mVar, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f36392c.postDelayed(dVar, j10)) {
            mVar.v(new e(this, dVar));
        } else {
            K0(mVar.f34954e, dVar);
        }
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        if (!this.f36392c.post(runnable)) {
            K0(coroutineContext, runnable);
        }
    }

    @Override // ws.d0
    public final boolean I0() {
        if (this.f36394e && Intrinsics.a(Looper.myLooper(), this.f36392c.getLooper())) {
            return false;
        }
        return true;
    }

    @Override // ws.z1
    public final z1 J0() {
        return this.f36395f;
    }

    public final void K0(CoroutineContext coroutineContext, Runnable runnable) {
        r1.b(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        w0.f35007b.G0(coroutineContext, runnable);
    }

    @Override // xs.g, ws.p0
    @NotNull
    public final y0 M(long j10, @NotNull final l2 l2Var, @NotNull CoroutineContext coroutineContext) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f36392c.postDelayed(l2Var, j10)) {
            return new y0() { // from class: xs.c
                @Override // ws.y0
                public final void dispose() {
                    f.this.f36392c.removeCallbacks(l2Var);
                }
            };
        }
        K0(coroutineContext, l2Var);
        return b2.f34897a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f) && ((f) obj).f36392c == this.f36392c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f36392c);
    }

    @Override // ws.z1, ws.d0
    @NotNull
    public final String toString() {
        z1 z1Var;
        String str;
        dt.c cVar = w0.f35006a;
        z1 z1Var2 = q.f7001a;
        if (this == z1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                z1Var = z1Var2.J0();
            } catch (UnsupportedOperationException unused) {
                z1Var = null;
            }
            if (this == z1Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String str2 = this.f36393d;
            if (str2 == null) {
                str2 = this.f36392c.toString();
            }
            if (this.f36394e) {
                return a0.f.h(str2, ".immediate");
            }
            return str2;
        }
        return str;
    }

    public f(Handler handler) {
        this(handler, null, false);
    }
}
