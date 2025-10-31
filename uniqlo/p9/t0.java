package p9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardSettingViewModel.kt */
/* loaded from: classes.dex */
public final class t0 extends g9.b {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f27340p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27341q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27342r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27343s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27344t;

    @NotNull
    public final tr.b<y9.g> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.n f27345v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.n f27346w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.n f27347x;

    public t0(@NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f27340p = manager;
        this.f27341q = androidx.activity.b.l("create(...)");
        this.f27342r = androidx.activity.b.l("create(...)");
        this.f27343s = androidx.activity.b.l("create(...)");
        this.f27344t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f27345v = new h1.n(false);
        this.f27346w = new h1.n(false);
        this.f27347x = new h1.n(false);
    }

    public final void x(boolean z10) {
        h1.n nVar = this.f27345v;
        if (nVar.f15069b == z10) {
            return;
        }
        if (z10) {
            this.f27341q.c(y9.g.f36739a);
        }
        nVar.s(z10);
        h9.q qVar = this.f27340p;
        qVar.B(z10);
        qVar.z(!z10);
    }
}
