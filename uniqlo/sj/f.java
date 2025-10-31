package sj;

import an.a0;
import an.o1;
import ar.a;
import g9.h;
import h1.n;
import hj.j;
import il.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: AccountSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends rj.a {

    @NotNull
    public final tr.b<o1> A;

    @NotNull
    public final tr.b<a> B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final tr.b<o1> D;

    @NotNull
    public final b E;
    public boolean F;
    public boolean G;
    public boolean H;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final il.a f30848p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a0 f30849q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final j f30850r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h f30851s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final o f30852t;

    @NotNull
    public final o u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final n f30853v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f30854w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f30855x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f30856y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f30857z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull il.a useCase, @NotNull a0 featureFlagsConfiguration, @NotNull j firebaseAnalyticsManager, @NotNull h paymentHelper, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f30848p = useCase;
        this.f30849q = featureFlagsConfiguration;
        this.f30850r = firebaseAnalyticsManager;
        this.f30851s = paymentHelper;
        this.f30852t = observeOnScheduler;
        this.u = subscribeOnScheduler;
        this.f30853v = new n(false);
        this.f30854w = new h1.o<>();
        this.f30855x = androidx.activity.b.l("create(...)");
        this.f30856y = androidx.activity.b.l("create(...)");
        this.f30857z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.E = useCase.G0();
    }

    public static void x(f fVar, boolean z10, boolean z11, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        a.C0237a.a(fVar.f30848p, z10, false, z11, 2);
    }

    public static void y(f fVar, boolean z10, boolean z11, int i10) {
        boolean z12 = false;
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        fVar.F = z11;
        fVar.G = z10;
        il.a aVar = fVar.f30848p;
        wq.j<tj.a> j10 = aVar.j();
        d dVar = new d(fVar);
        a.m mVar = ar.a.f6230e;
        a.h hVar = ar.a.f6228c;
        xq.b v4 = j10.v(dVar, mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        xq.a aVar2 = fVar.f29715i;
        or.a.a(v4, aVar2);
        xq.b v10 = aVar.c().j().r(fVar.f30852t).x(fVar.u).v(new e(fVar, z12), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
        or.a.a(v10, aVar2);
    }
}
