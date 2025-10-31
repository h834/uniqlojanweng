package ql;

import an.o1;
import h1.n;
import hj.j;
import hr.a0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rl.l;
import wq.o;

/* compiled from: OrderStatusViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends rj.a {

    @NotNull
    public final a0 A;

    @NotNull
    public final tr.a<Integer> B;

    @NotNull
    public final tr.a<Integer> C;

    @NotNull
    public final tr.b<Boolean> D;

    @NotNull
    public final tr.b<o1> E;

    @NotNull
    public final tr.b<o1> F;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f28543p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final j f28544q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f28545r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final o f28546s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final n f28547t;

    @NotNull
    public final tr.a<List<l>> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28548v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final a0 f28549w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28550x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final a0 f28551y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28552z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull b useCase, @NotNull j firebaseAnalyticsManager, @NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f28543p = useCase;
        this.f28544q = firebaseAnalyticsManager;
        this.f28545r = subscribeOnScheduler;
        this.f28546s = observeOnScheduler;
        this.f28547t = new n(false);
        tr.a<List<l>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.u = D;
        tr.b<String> l10 = androidx.activity.b.l("create(...)");
        this.f28548v = l10;
        a0 a0Var = new a0(l10);
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        this.f28549w = a0Var;
        tr.b<String> l11 = androidx.activity.b.l("create(...)");
        this.f28550x = l11;
        a0 a0Var2 = new a0(l11);
        Intrinsics.checkNotNullExpressionValue(a0Var2, "hide(...)");
        this.f28551y = a0Var2;
        tr.b<String> l12 = androidx.activity.b.l("create(...)");
        this.f28552z = l12;
        a0 a0Var3 = new a0(l12);
        Intrinsics.checkNotNullExpressionValue(a0Var3, "hide(...)");
        this.A = a0Var3;
        tr.a<Integer> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.B = D2;
        tr.a<Integer> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.C = D3;
        this.D = androidx.activity.b.l("create(...)");
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
    }
}
