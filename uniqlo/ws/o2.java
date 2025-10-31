package ws;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes2.dex */
public final class o2<T> extends bt.v<T> {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Pair<CoroutineContext, Object>> f34964e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o2(@NotNull cs.a aVar, @NotNull CoroutineContext coroutineContext) {
        super(aVar, r0);
        CoroutineContext coroutineContext2;
        p2 p2Var = p2.f34966a;
        if (coroutineContext.get(p2Var) == null) {
            coroutineContext2 = coroutineContext.plus(p2Var);
        } else {
            coroutineContext2 = coroutineContext;
        }
        this.f34964e = new ThreadLocal<>();
        if (!(aVar.getContext().get(kotlin.coroutines.d.f21796l) instanceof d0)) {
            Object b9 = bt.a0.b(coroutineContext, null);
            bt.a0.a(coroutineContext, b9);
            b0(coroutineContext, b9);
        }
    }

    @Override // bt.v, ws.a
    public final void X(Object obj) {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.f34964e.get();
            if (pair != null) {
                bt.a0.a(pair.f21784a, pair.f21785b);
            }
            this.f34964e.remove();
        }
        Object a10 = z.a(obj);
        cs.a<T> aVar = this.f7006d;
        CoroutineContext context = aVar.getContext();
        o2<?> o2Var = null;
        Object b9 = bt.a0.b(context, null);
        if (b9 != bt.a0.f6951a) {
            o2Var = b0.c(aVar, context, b9);
        }
        try {
            this.f7006d.resumeWith(a10);
            Unit unit = Unit.f21786a;
        } finally {
            if (o2Var == null || o2Var.a0()) {
                bt.a0.a(context, b9);
            }
        }
    }

    public final boolean a0() {
        boolean z10;
        if (this.threadLocalIsSet && this.f34964e.get() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f34964e.remove();
        return !z10;
    }

    public final void b0(@NotNull CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f34964e.set(new Pair<>(coroutineContext, obj));
    }
}
