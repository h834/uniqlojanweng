package xm;

import an.i1;
import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import hr.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;

/* compiled from: WebBrowserUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j extends gk.a implements i {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q8.a f36233g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final q7.a<xl.l> f36234i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f36235j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.a<zm.a> f36236k;

    /* compiled from: WebBrowserUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            j.this.f36236k.c(it);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull q8.a accountPreferences, @NotNull w commonPreferencesDataManager, @NotNull q7.a<xl.l> bodygramMySizeAssistDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(bodygramMySizeAssistDataManager, "bodygramMySizeAssistDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f36233g = accountPreferences;
        this.h = commonPreferencesDataManager;
        this.f36234i = bodygramMySizeAssistDataManager;
        this.f36235j = remoteConfigDataManager;
        tr.a<zm.a> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f36236k = D;
    }

    @Override // xm.i
    public final void N() {
        ir.n x10 = this.f36235j.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        dr.j jVar = new dr.j(new ir.f(new ir.r(x10, null, aVar), new a()));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // xm.i
    public final void W() {
        this.f36234i.W();
    }

    @Override // xm.i
    @NotNull
    public final String Z4(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.h.F(key);
    }

    @Override // xm.i
    @NotNull
    public final String d() {
        String d5 = this.f36233g.d();
        if (d5 == null) {
            return "";
        }
        return d5;
    }

    @Override // xm.i
    public final void g2(@NotNull String productId, @NotNull String size) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(size, "size");
        BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache = new BodyGramRecommendedSizeCache();
        bodyGramRecommendedSizeCache.e(productId);
        bodyGramRecommendedSizeCache.f(size);
        this.f36234i.saveRecommendedSize(bodyGramRecommendedSizeCache);
    }

    @Override // xm.i
    @NotNull
    public final wq.j<String> h() {
        return this.h.h();
    }

    @Override // xm.i
    public final void o(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        gk.a.G5(this, this.h.o(token), null, 3);
    }

    @Override // xm.i
    @NotNull
    public final a0 p2() {
        tr.a<zm.a> aVar = this.f36236k;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // xm.i
    @NotNull
    public final wq.j<String> q() {
        return this.h.q();
    }

    @Override // xm.i
    public final void z3(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.h.b0(key, value);
    }
}
