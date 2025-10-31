package rk;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScanActionMenuViewModel.kt */
/* loaded from: classes2.dex */
public final class x0 extends androidx.lifecycle.p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tl.c f29884d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<o1> f29885e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f29886f;

    public x0(@NotNull tl.c storeModeUseCase) {
        Intrinsics.checkNotNullParameter(storeModeUseCase, "storeModeUseCase");
        this.f29884d = storeModeUseCase;
        tr.a<o1> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29885e = D;
        this.f29886f = new xq.a();
    }

    @Override // androidx.lifecycle.p0
    public final void r() {
        this.f29886f.d();
        this.f29884d.dispose();
    }
}
