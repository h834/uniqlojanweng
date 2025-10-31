package dl;

import an.o1;
import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: MaintenanceModeViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends rj.a {

    @NotNull
    public final tr.b<o1> A;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f12006p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f12007q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f12008r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f12009s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12010t;

    @NotNull
    public final h1.o<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f12011v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f12012w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final n f12013x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final n f12014y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final n f12015z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull a useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f12006p = useCase;
        this.f12007q = observeOnScheduler;
        this.f12008r = subscribeOnScheduler;
        this.f12009s = androidx.activity.b.l("create(...)");
        this.f12010t = androidx.activity.b.l("create(...)");
        this.u = new h1.o<>("");
        this.f12011v = new h1.o<>("");
        this.f12012w = new h1.o<>("");
        this.f12013x = new n(false);
        this.f12014y = new n(false);
        this.f12015z = new n(false);
        this.A = androidx.activity.b.l("create(...)");
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }
}
