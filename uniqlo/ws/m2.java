package ws;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timeout.kt */
/* loaded from: classes2.dex */
public final class m2 {
    public static final <T> Object a(long j10, @NotNull Function2<? super g0, ? super cs.a<? super T>, ? extends Object> function2, @NotNull cs.a<? super T> frame) {
        Object wVar;
        Object L;
        if (j10 > 0) {
            l2 l2Var = new l2(j10, frame);
            l2Var.invokeOnCompletion(new a1(q0.b(l2Var.f7006d.getContext()).M(l2Var.f34949e, l2Var, l2Var.f34890c)));
            boolean z10 = false;
            try {
                ms.c0.b(2, function2);
                wVar = function2.invoke(l2Var, l2Var);
            } catch (Throwable th2) {
                wVar = new w(th2, false);
            }
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            if (wVar == aVar || (L = l2Var.L(wVar)) == w1.f35009b) {
                wVar = aVar;
            } else if (L instanceof w) {
                Throwable th3 = ((w) L).f35005a;
                if (!(th3 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th3).f21853a != l2Var) {
                    z10 = true;
                }
                if (!z10) {
                    if (wVar instanceof w) {
                        throw ((w) wVar).f35005a;
                    }
                } else {
                    throw th3;
                }
            } else {
                wVar = w1.a(L);
            }
            if (wVar == aVar) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return wVar;
        }
        throw new TimeoutCancellationException("Timed out immediately", null);
    }
}
