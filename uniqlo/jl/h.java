package jl;

import androidx.lifecycle.p0;
import h1.q;
import hr.h0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: CartBadgeViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f20415d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final o f20416e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final o f20417f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final xq.a f20418i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final q f20419p;

    public h(@NotNull a useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f20415d = useCase;
        this.f20416e = observeOnScheduler;
        this.f20417f = subscribeOnScheduler;
        this.f20418i = new xq.a();
        this.f20419p = new q(0);
    }

    @Override // androidx.lifecycle.p0
    public final void r() {
        this.f20418i.d();
        this.f20415d.dispose();
    }

    public final void s(boolean z10) {
        this.f20415d.K0(z10);
    }

    public final void t() {
        h0 r10 = this.f20415d.Y1().x(this.f20417f).r(this.f20416e);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new g(this), 3), this.f20418i);
    }
}
