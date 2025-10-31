package ws;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: Builders.common.kt */
/* loaded from: classes2.dex */
public final class x1<T> extends o0<T> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final cs.a<Unit> f35018d;

    public x1(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super g0, ? super cs.a<? super T>, ? extends Object> function2) {
        super(coroutineContext, false);
        this.f35018d = ds.b.b(function2, this, this);
    }

    @Override // ws.t1
    public final void Q() {
        try {
            cs.a c10 = ds.b.c(this.f35018d);
            h.a aVar = yr.h.f37737b;
            bt.j.c(c10, Unit.f21786a, null);
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            resumeWith(yr.i.a(th2));
            throw th2;
        }
    }
}
