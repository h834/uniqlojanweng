package ws;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: CoroutineScope.kt */
/* loaded from: classes2.dex */
public final class h0 {
    @NotNull
    public static final bt.f a(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.get(o1.b.f34963a) == null) {
            coroutineContext = coroutineContext.plus(new q1(null));
        }
        return new bt.f(coroutineContext);
    }

    public static final <R> Object b(@NotNull Function2<? super g0, ? super cs.a<? super R>, ? extends Object> function2, @NotNull cs.a<? super R> frame) {
        bt.v vVar = new bt.v(frame, frame.getContext());
        Object a10 = ct.a.a(vVar, vVar, function2);
        if (a10 == ds.a.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return a10;
    }

    public static final boolean c(@NotNull g0 g0Var) {
        CoroutineContext i10 = g0Var.i();
        int i11 = o1.f34962n;
        o1 o1Var = (o1) i10.get(o1.b.f34963a);
        if (o1Var != null) {
            return o1Var.isActive();
        }
        return true;
    }
}
