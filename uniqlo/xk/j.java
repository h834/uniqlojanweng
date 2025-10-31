package xk;

import an.a0;
import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;
import xl.p;
import xl.v0;

/* compiled from: ItemRecommendationViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends rj.a {
    public yk.b A;
    public String B;
    public yk.a C;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final o f35793p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f35794q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final mk.c f35795r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.j f35796s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.a f35797t;

    @NotNull
    public final a0 u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final a f35798v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f35799w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<p> f35800x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f35801y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<v0> f35802z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler, @NotNull mk.c favoriteListUseCase, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.a analyticsManager, @NotNull a0 featureFlagsConfiguration, @NotNull a recommendationUseCase) {
        super(recommendationUseCase);
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(recommendationUseCase, "recommendationUseCase");
        this.f35793p = observeOnScheduler;
        this.f35794q = subscribeOnScheduler;
        this.f35795r = favoriteListUseCase;
        this.f35796s = firebaseAnalyticsManager;
        this.f35797t = analyticsManager;
        this.u = featureFlagsConfiguration;
        this.f35798v = recommendationUseCase;
        this.f35799w = androidx.activity.b.l("create(...)");
        this.f35800x = androidx.activity.b.l("create(...)");
        this.f35801y = featureFlagsConfiguration.g0();
        this.f35802z = androidx.activity.b.l("create(...)");
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        super.r();
        this.f29715i.d();
        this.f35798v.dispose();
    }
}
