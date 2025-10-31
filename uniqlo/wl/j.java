package wl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodygramMySizeAssistUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j extends gk.a implements f {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q7.a<xl.l> f34713g;

    @NotNull
    public final an.a0 h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final q8.w f34714i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull an.i1 networkStateObserver, @NotNull q7.a<xl.l> bodygramMySizeAssistDataManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull q8.w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(bodygramMySizeAssistDataManager, "bodygramMySizeAssistDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f34713g = bodygramMySizeAssistDataManager;
        this.h = featureFlagsConfiguration;
        this.f34714i = commonPreferencesDataManager;
    }

    @Override // wl.f
    @NotNull
    public final hr.j0 Z3(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        an.a0 a0Var = this.h;
        hr.f0 X = this.f34713g.X(a0Var.z(), a0Var.y(), productId);
        g gVar = new g(this);
        X.getClass();
        hr.j0 j0Var = new hr.j0(new hr.f0(X, gVar), h.f34491a);
        Intrinsics.checkNotNullExpressionValue(j0Var, "onErrorResumeNext(...)");
        return j0Var;
    }

    @Override // wl.f
    @NotNull
    public final hr.j0 z2(@NotNull String productId, @NotNull String token) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(token, "token");
        an.a0 a0Var = this.h;
        wq.j<String> Y = this.f34713g.Y(token, a0Var.z(), a0Var.y(), productId);
        yq.j jVar = i.f34520a;
        Y.getClass();
        hr.j0 j0Var = new hr.j0(Y, jVar);
        Intrinsics.checkNotNullExpressionValue(j0Var, "onErrorResumeNext(...)");
        return j0Var;
    }
}
