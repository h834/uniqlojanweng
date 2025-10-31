package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RankingProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class p3 extends m1 {

    /* renamed from: m1, reason: collision with root package name */
    @NotNull
    public final g2 f38868m1;

    /* renamed from: n1, reason: collision with root package name */
    @NotNull
    public final wq.o f38869n1;

    /* renamed from: o1, reason: collision with root package name */
    @NotNull
    public final wq.o f38870o1;

    /* renamed from: p1, reason: collision with root package name */
    public String f38871p1;

    /* renamed from: q1, reason: collision with root package name */
    public String f38872q1;
    public Boolean r1;

    /* renamed from: s1, reason: collision with root package name */
    public Boolean f38873s1;
    public String t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(@NotNull g2 productRankingListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUseCase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(productRankingListUseCase, storeSelectionUseCase, favoriteListUseCase, filterManager, analyticsManager, firebaseAnalyticsManager, certonaDataCollectionManager, featureFlagsConfiguration, observeOnScheduler, computationScheduler);
        Intrinsics.checkNotNullParameter(productRankingListUseCase, "productRankingListUseCase");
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
        this.f38868m1 = productRankingListUseCase;
        this.f38869n1 = observeOnScheduler;
        this.f38870o1 = subscribeOnScheduler;
    }

    @Override // zl.m1
    public final void P() {
        super.P();
        m1.x(this, false, false, null, null, false, 60);
    }

    @Override // zl.m1
    public final void y(boolean z10, boolean z11, boolean z12, Integer num) {
        g2 g2Var = this.f38868m1;
        String str = this.f38871p1;
        if (str != null) {
            String str2 = this.f38872q1;
            Boolean bool = this.r1;
            String str3 = this.t1;
            if (str3 != null) {
                g2Var.E3(bool, null, this.f38873s1, str, str2, str3);
                return;
            } else {
                Intrinsics.k("screenType");
                throw null;
            }
        }
        Intrinsics.k("gender");
        throw null;
    }
}
