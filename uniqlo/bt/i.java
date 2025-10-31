package bt;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.c1;
import ws.k0;
import ws.k2;
import ws.t0;

/* compiled from: DispatchedContinuation.kt */
/* loaded from: classes2.dex */
public final class i<T> extends t0<T> implements es.d, cs.a<T> {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f6972p = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ws.d0 f6973d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final cs.a<T> f6974e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6975f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f6976i;

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull ws.d0 d0Var, @NotNull cs.a<? super T> aVar) {
        super(-1);
        this.f6973d = d0Var;
        this.f6974e = aVar;
        this.f6975f = j.f6977a;
        Object fold = getContext().fold(0, a0.f6952b);
        Intrinsics.c(fold);
        this.f6976i = fold;
    }

    @Override // ws.t0
    public final void a(Object obj, @NotNull CancellationException cancellationException) {
        if (obj instanceof ws.x) {
            ((ws.x) obj).f35016b.invoke(cancellationException);
        }
    }

    @Override // es.d
    public final es.d getCallerFrame() {
        cs.a<T> aVar = this.f6974e;
        if (aVar instanceof es.d) {
            return (es.d) aVar;
        }
        return null;
    }

    @Override // cs.a
    @NotNull
    public final CoroutineContext getContext() {
        return this.f6974e.getContext();
    }

    @Override // ws.t0
    public final Object i() {
        Object obj = this.f6975f;
        this.f6975f = j.f6977a;
        return obj;
    }

    @Override // cs.a
    public final void resumeWith(@NotNull Object obj) {
        Object wVar;
        cs.a<T> aVar = this.f6974e;
        CoroutineContext context = aVar.getContext();
        Throwable a10 = yr.h.a(obj);
        if (a10 == null) {
            wVar = obj;
        } else {
            wVar = new ws.w(a10, false);
        }
        ws.d0 d0Var = this.f6973d;
        if (d0Var.I0()) {
            this.f6975f = wVar;
            this.f34973c = 0;
            d0Var.G0(context, this);
            return;
        }
        c1 a11 = k2.a();
        if (a11.M0()) {
            this.f6975f = wVar;
            this.f34973c = 0;
            a11.K0(this);
            return;
        }
        a11.L0(true);
        try {
            CoroutineContext context2 = getContext();
            Object b9 = a0.b(context2, this.f6976i);
            try {
                aVar.resumeWith(obj);
                Unit unit = Unit.f21786a;
                do {
                } while (a11.O0());
            } finally {
                a0.a(context2, b9);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @NotNull
    public final String toString() {
        return "DispatchedContinuation[" + this.f6973d + ", " + k0.b(this.f6974e) + ']';
    }

    @Override // ws.t0
    @NotNull
    public final cs.a<T> c() {
        return this;
    }
}
