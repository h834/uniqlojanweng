package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ws.t1;
import yr.h;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class e2<T> extends s1 {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m<T> f34930e;

    public e2(@NotNull t1.a aVar) {
        this.f34930e = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        l(th2);
        return Unit.f21786a;
    }

    @Override // ws.y
    public final void l(Throwable th2) {
        Object F = m().F();
        boolean z10 = F instanceof w;
        m<T> mVar = this.f34930e;
        if (z10) {
            h.a aVar = yr.h.f37737b;
            mVar.resumeWith(yr.i.a(((w) F).f35005a));
        } else {
            h.a aVar2 = yr.h.f37737b;
            mVar.resumeWith(w1.a(F));
        }
    }
}
