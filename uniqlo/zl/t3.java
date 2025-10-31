package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentlyViewedProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class t3 extends m1 {

    /* renamed from: m1, reason: collision with root package name */
    @NotNull
    public final s2 f38932m1;

    /* renamed from: n1, reason: collision with root package name */
    @NotNull
    public final wq.o f38933n1;

    /* renamed from: o1, reason: collision with root package name */
    @NotNull
    public final wq.o f38934o1;

    /* renamed from: p1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f38935p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(@NotNull s2 recentlyViewedListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUseCase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(recentlyViewedListUseCase, storeSelectionUseCase, favoriteListUseCase, filterManager, analyticsManager, firebaseAnalyticsManager, certonaDataCollectionManager, featureFlagsConfiguration, observeOnScheduler, computationScheduler);
        Intrinsics.checkNotNullParameter(recentlyViewedListUseCase, "recentlyViewedListUseCase");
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
        this.f38932m1 = recentlyViewedListUseCase;
        this.f38933n1 = observeOnScheduler;
        this.f38934o1 = subscribeOnScheduler;
        this.f38935p1 = new h1.o<>();
    }

    @Override // zl.m1
    public final void P() {
        super.P();
        m1.x(this, false, false, null, null, false, 60);
    }

    @Override // zl.m1
    public final void y(boolean z10, boolean z11, boolean z12, Integer num) {
        this.f38932m1.u5();
    }
}
