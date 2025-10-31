package yj;

import an.a0;
import an.o1;
import h1.n;
import h1.p;
import h1.q;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: CartAddedViewModel.kt */
/* loaded from: classes2.dex */
public final class b extends rj.a {

    @NotNull
    public final p A;
    public final boolean B;
    public final boolean C;
    public final boolean D;

    @NotNull
    public final n E;

    @NotNull
    public final n F;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final c f37545p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f37546q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f37547r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f37548s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f37549t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f37550v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final q f37551w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final p f37552x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final n f37553y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final p f37554z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c useCase, @NotNull a0 featureFlagsConfiguration, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f37545p = useCase;
        this.f37546q = observeOnScheduler;
        this.f37547r = subscribeOnScheduler;
        this.f37548s = androidx.activity.b.l("create(...)");
        this.f37549t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f37550v = new h1.o<>("");
        this.f37551w = new q(0);
        this.f37552x = new p(0.0f);
        this.f37553y = new n(false);
        this.f37554z = new p(0.0f);
        this.A = new p(0.0f);
        featureFlagsConfiguration.I0();
        this.B = false;
        this.C = featureFlagsConfiguration.J0();
        this.D = featureFlagsConfiguration.g0();
        this.E = new n(false);
        this.F = new n(false);
    }
}
