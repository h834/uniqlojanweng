package lj;

import an.i1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentExt.kt */
/* loaded from: classes2.dex */
public final class h0 implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final i1 f22518a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f22519b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final xq.a f22520c;

    public h0(@NotNull i1 observer, @NotNull s actionNetworkEnable) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(actionNetworkEnable, "actionNetworkEnable");
        this.f22518a = observer;
        this.f22519b = actionNetworkEnable;
        this.f22520c = new xq.a();
    }

    @Override // androidx.lifecycle.d
    public final void l(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f22520c.d();
    }

    @Override // androidx.lifecycle.d
    public final void n(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        androidx.lifecycle.k lifecycle = owner.getLifecycle();
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        lifecycle.c(this);
        this.f22520c.d();
    }

    @Override // androidx.lifecycle.d
    public final void p(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        hr.i iVar = this.f22518a.f1515b;
        h hVar = h.f22517a;
        iVar.getClass();
        hr.h0 r10 = new hr.s(iVar, hVar).r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new g0(this), 3), this.f22520c);
    }
}
