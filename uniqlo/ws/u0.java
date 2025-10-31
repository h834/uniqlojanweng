package ws;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: DispatchedTask.kt */
/* loaded from: classes2.dex */
public final class u0 {
    public static final <T> void a(@NotNull t0<? super T> t0Var, @NotNull cs.a<? super T> aVar, boolean z10) {
        Object g4;
        o2<?> o2Var;
        boolean a02;
        Object i10 = t0Var.i();
        Throwable d5 = t0Var.d(i10);
        if (d5 != null) {
            h.a aVar2 = yr.h.f37737b;
            g4 = yr.i.a(d5);
        } else {
            h.a aVar3 = yr.h.f37737b;
            g4 = t0Var.g(i10);
        }
        if (z10) {
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            bt.i iVar = (bt.i) aVar;
            cs.a<T> aVar4 = iVar.f6974e;
            CoroutineContext context = aVar4.getContext();
            Object b9 = bt.a0.b(context, iVar.f6976i);
            if (b9 != bt.a0.f6951a) {
                o2Var = b0.c(aVar4, context, b9);
            } else {
                o2Var = null;
            }
            try {
                iVar.f6974e.resumeWith(g4);
                Unit unit = Unit.f21786a;
                if (o2Var != null) {
                    if (!a02) {
                        return;
                    }
                }
                return;
            } finally {
                if (o2Var == null || o2Var.a0()) {
                    bt.a0.a(context, b9);
                }
            }
        }
        aVar.resumeWith(g4);
    }
}
