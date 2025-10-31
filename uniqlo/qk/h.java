package qk;

import an.o1;
import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: ForceUpdateViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f28517p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f28518q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f28519r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f28520s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28521t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f28522v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final n f28523w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f28524x;

    /* renamed from: y, reason: collision with root package name */
    public String f28525y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull a useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f28517p = useCase;
        this.f28518q = observeOnScheduler;
        this.f28519r = subscribeOnScheduler;
        this.f28520s = androidx.activity.b.l("create(...)");
        this.f28521t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f28522v = new h1.o<>("");
        this.f28523w = new n(false);
        this.f28524x = new h1.o<>("");
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }
}
