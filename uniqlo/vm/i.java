package vm;

import an.a0;
import an.o1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.c1;
import xl.r1;

/* compiled from: StyleHintListViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends rj.a implements j {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l f33529p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a0 f33530q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f33531r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public wm.e f33532s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.a<List<r1>> f33533t;

    @NotNull
    public final tr.b<c1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<wm.f> f33534v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f33535w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull l useCase, @NotNull a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler) {
        super(useCase);
        gk.m mVar;
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f33529p = useCase;
        this.f33530q = featureFlagsConfiguration;
        this.f33531r = observeOnScheduler;
        if (featureFlagsConfiguration.E()) {
            mVar = gk.m.CM;
        } else {
            mVar = gk.m.INCH;
        }
        this.f33532s = a.a(mVar, null);
        tr.a<List<r1>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33533t = D;
        this.u = androidx.activity.b.l("create(...)");
        this.f33534v = androidx.activity.b.l("create(...)");
        this.f33535w = androidx.activity.b.l("create(...)");
    }

    @Override // vm.j
    public final void o(@NotNull wm.f filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.f33534v.c(filterType);
    }
}
