package km;

import an.o1;
import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartupConsentViewModel.kt */
/* loaded from: classes2.dex */
public final class c extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f21463p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f21464q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f21465r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f21466s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final n f21467t;

    @NotNull
    public final n u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull a useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f21463p = useCase;
        this.f21464q = androidx.activity.b.l("create(...)");
        this.f21465r = androidx.activity.b.l("create(...)");
        this.f21466s = androidx.activity.b.l("create(...)");
        this.f21467t = new n(false);
        this.u = new n(false);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }
}
