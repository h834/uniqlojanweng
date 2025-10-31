package ws;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Delay.kt */
/* loaded from: classes2.dex */
public final class q0 {
    public static final Object a(long j10, @NotNull cs.a<? super Unit> frame) {
        if (j10 <= 0) {
            return Unit.f21786a;
        }
        m mVar = new m(1, ds.b.c(frame));
        mVar.t();
        if (j10 < Long.MAX_VALUE) {
            b(mVar.f34954e).C(j10, mVar);
        }
        Object s10 = mVar.s();
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (s10 == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (s10 == aVar) {
            return s10;
        }
        return Unit.f21786a;
    }

    @NotNull
    public static final p0 b(@NotNull CoroutineContext coroutineContext) {
        p0 p0Var;
        CoroutineContext.Element element = coroutineContext.get(kotlin.coroutines.d.f21796l);
        if (element instanceof p0) {
            p0Var = (p0) element;
        } else {
            p0Var = null;
        }
        if (p0Var == null) {
            return m0.f34955a;
        }
        return p0Var;
    }
}
