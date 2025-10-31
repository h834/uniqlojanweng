package bm;

import an.i1;
import em.e;
import em.f;
import em.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;
import xl.q0;
import xl.r;
import xl.t;
import xl.y;

/* compiled from: ProductMaterialUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final r8.a<y, cm.a, tm.a, j, e, f, q0, am.f, xj.a, ul.b, t, r, xl.f> f6855g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    public String f6856i;

    /* renamed from: j, reason: collision with root package name */
    public String f6857j;

    /* compiled from: ProductMaterialUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.G3();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull r8.a<y, cm.a, tm.a, j, e, f, q0, am.f, xj.a, ul.b, t, r, xl.f> productDataManager, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f6855g = productDataManager;
        this.h = commonPreferencesDataManager;
    }

    @Override // bm.b
    public final void G3() {
        String str = this.f6856i;
        if (str != null) {
            gk.a.G5(this, this.f6855g.F(str, this.f6857j, this.h.e(), true), new a(), 1);
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // bm.b
    public final void l(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.f6856i = productId;
        this.f6857j = str;
    }

    @Override // bm.b
    @NotNull
    public final wq.j<cm.a> m4() {
        String str = this.f6856i;
        if (str != null) {
            return this.f6855g.v(str, this.f6857j);
        }
        Intrinsics.k("productId");
        throw null;
    }
}
