package zl;

import am.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class x3 extends m1 {
    public Boolean A1;

    /* renamed from: m1, reason: collision with root package name */
    @NotNull
    public final x2 f39003m1;

    /* renamed from: n1, reason: collision with root package name */
    @NotNull
    public final wq.o f39004n1;

    /* renamed from: o1, reason: collision with root package name */
    @NotNull
    public final wq.o f39005o1;

    /* renamed from: p1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f39006p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    public final h1.o<Boolean> f39007q1;
    public String r1;

    /* renamed from: s1, reason: collision with root package name */
    public String f39008s1;
    public String t1;

    /* renamed from: u1, reason: collision with root package name */
    public String f39009u1;

    /* renamed from: v1, reason: collision with root package name */
    public String f39010v1;

    /* renamed from: w1, reason: collision with root package name */
    public Integer f39011w1;

    /* renamed from: x1, reason: collision with root package name */
    public Boolean f39012x1;

    /* renamed from: y1, reason: collision with root package name */
    public String f39013y1;

    /* renamed from: z1, reason: collision with root package name */
    public Boolean f39014z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(@NotNull x2 productRecommendationListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUseCase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(productRecommendationListUseCase, storeSelectionUseCase, favoriteListUseCase, filterManager, analyticsManager, firebaseAnalyticsManager, certonaDataCollectionManager, featureFlagsConfiguration, observeOnScheduler, computationScheduler);
        Intrinsics.checkNotNullParameter(productRecommendationListUseCase, "productRecommendationListUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(filterManager, "filterManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        this.f39003m1 = productRecommendationListUseCase;
        this.f39004n1 = observeOnScheduler;
        this.f39005o1 = subscribeOnScheduler;
        this.f39006p1 = new h1.o<>();
        this.f39007q1 = new h1.o<>();
        this.f39008s1 = "";
        this.f39009u1 = "";
        this.f39011w1 = 30;
    }

    @Override // zl.m1
    public final void P() {
        super.P();
        m1.x(this, false, false, null, null, false, 60);
    }

    @Override // zl.m1
    public final void y(boolean z10, boolean z11, boolean z12, Integer num) {
        String str;
        x2 x2Var = this.f39003m1;
        String str2 = this.r1;
        if (str2 != null) {
            String str3 = this.f39008s1;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            String str5 = this.t1;
            if (str5 != null) {
                String str6 = this.f39009u1;
                e.g gVar = this.f38793z.f15070b;
                if (gVar != null) {
                    str = gVar.f1254a;
                } else {
                    str = null;
                }
                String str7 = this.f39010v1;
                Integer num2 = this.f39011w1;
                Boolean bool = this.f39012x1;
                String str8 = this.f39013y1;
                if (str8 != null) {
                    x2Var.s1(bool, this.f39014z1, this.A1, num2, str2, str4, str5, str6, str, str7, str8);
                    return;
                } else {
                    Intrinsics.k("screenType");
                    throw null;
                }
            }
            Intrinsics.k("scheme");
            throw null;
        }
        Intrinsics.k("screen");
        throw null;
    }
}
