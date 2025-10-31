package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class f2 extends s1 {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final cs.a<Unit> f34934e;

    public f2(@NotNull m mVar) {
        this.f34934e = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        l(th2);
        return Unit.f21786a;
    }

    @Override // ws.y
    public final void l(Throwable th2) {
        h.a aVar = yr.h.f37737b;
        this.f34934e.resumeWith(Unit.f21786a);
    }
}
