package nm;

import an.i1;
import gk.o;
import ir.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;

/* compiled from: StoreDetailUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final x8.a<qm.d, om.b> f24515g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public String f24516i;

    /* compiled from: StoreDetailUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f24518b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10) {
            super(0);
            this.f24518b = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.J3(this.f24518b);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull x8.a<qm.d, om.b> storeDataManager, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(storeDataManager, "storeDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f24515g = storeDataManager;
        this.h = commonPreferencesDataManager;
        this.f24516i = "";
    }

    @Override // nm.b
    public final void J3(boolean z10) {
        F5(this.f24515g.e(this.f24516i, z10, true), o.c.RETRY, new a(z10));
    }

    @Override // nm.b
    @NotNull
    public final String a() {
        return this.h.a();
    }

    @Override // nm.b
    @NotNull
    public final s r4(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        s c10 = this.f24515g.c(storeId, false, true);
        d dVar = new d(this);
        c10.getClass();
        s sVar = new s(new ir.d(c10, dVar), e.f24520a);
        Intrinsics.checkNotNullExpressionValue(sVar, "onErrorResumeNext(...)");
        return sVar;
    }

    @Override // nm.b
    @NotNull
    public final wq.j<om.b> x4() {
        return this.f24515g.a(this.f24516i);
    }

    @Override // nm.b
    public final void z5(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        this.f24516i = storeId;
    }
}
