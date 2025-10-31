package gm;

import an.i1;
import hr.a0;
import hr.f0;
import ir.u;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: ReviewUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f extends gk.a implements e {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final o f14918g;

    @NotNull
    public final u8.a<hm.b, hm.c> h;

    /* renamed from: i, reason: collision with root package name */
    public String f14919i;

    /* renamed from: j, reason: collision with root package name */
    public hm.b f14920j;

    /* compiled from: ReviewUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {
        public a() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            int i10;
            ((Number) obj).longValue();
            f fVar = f.this;
            hm.b bVar = fVar.f14920j;
            if (bVar != null) {
                i10 = bVar.f15992a.size();
            } else {
                i10 = 0;
            }
            String str = fVar.f14919i;
            if (str != null) {
                return fVar.h.d(str, 20, Integer.valueOf(i10), true);
            }
            Intrinsics.k("productId");
            throw null;
        }
    }

    /* compiled from: ReviewUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            f.this.p3();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull o computationScheduler, @NotNull i1 networkStateObserver, @NotNull u8.a<hm.b, hm.c> reviewDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(reviewDataManager, "reviewDataManager");
        this.f14918g = computationScheduler;
        this.h = reviewDataManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[ORIG_RETURN, RETURN] */
    @Override // gm.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p3() {
        boolean z10;
        boolean booleanValue;
        boolean z11;
        hm.b bVar = this.f14920j;
        boolean z12 = false;
        if (bVar != null) {
            int size = bVar.f15992a.size();
            Integer num = bVar.f15993b;
            if (num != null && num.intValue() == size) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                z10 = true;
                if (z10) {
                    Boolean F = this.f14803d.F();
                    if (F == null) {
                        booleanValue = false;
                    } else {
                        booleanValue = F.booleanValue();
                    }
                    if (!booleanValue) {
                        String str = this.f14919i;
                        if (str != null) {
                            if (str.length() == 0) {
                                z12 = true;
                            }
                            if (!z12) {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                Objects.requireNonNull(timeUnit, "unit is null");
                                o oVar = this.f14918g;
                                Objects.requireNonNull(oVar, "scheduler is null");
                                ir.i iVar = new ir.i(new u(timeUnit, oVar), new a());
                                Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
                                gk.a.G5(this, iVar, new b(), 1);
                                return;
                            }
                            return;
                        }
                        Intrinsics.k("productId");
                        throw null;
                    }
                    return;
                }
                return;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    @Override // gm.e
    @NotNull
    public final hr.l x3() {
        String str = this.f14919i;
        if (str != null) {
            a0 c10 = this.h.c(str);
            g gVar = new g(this);
            c10.getClass();
            hr.l lVar = new hr.l(new f0(c10, gVar), new h(this), ar.a.f6229d, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
            return lVar;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // gm.e
    public final void y3(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.f14919i = productId;
    }
}
