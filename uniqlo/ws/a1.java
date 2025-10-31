package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class a1 extends s1 {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y0 f34891e;

    public a1(@NotNull y0 y0Var) {
        this.f34891e = y0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        l(th2);
        return Unit.f21786a;
    }

    @Override // ws.y
    public final void l(Throwable th2) {
        this.f34891e.dispose();
    }
}
