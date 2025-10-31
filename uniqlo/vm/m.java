package vm;

import an.i1;
import com.fastretailing.data.product.entity.StyleHintGender;
import com.fastretailing.data.product.entity.StyleHintUnit;
import hr.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.c1;
import r8.u2;
import vm.k;
import xl.a1;
import xl.b1;
import xl.d1;
import xl.e1;
import xl.r1;
import xl.z0;
import zr.b0;
import zr.z;

/* compiled from: StylingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m extends gk.a implements l {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final c1<z0, a1, xl.o> f33538g;

    @NotNull
    public final u2<b1> h;

    /* renamed from: i, reason: collision with root package name */
    public d1 f33539i;

    /* renamed from: j, reason: collision with root package name */
    public Integer f33540j;

    /* renamed from: k, reason: collision with root package name */
    public List<xl.k> f33541k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f33542l;

    /* renamed from: m, reason: collision with root package name */
    public List<r1> f33543m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f33544n;

    /* compiled from: StylingListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<wm.b, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f33545a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(wm.b bVar) {
            wm.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.f34809b;
        }
    }

    /* compiled from: StylingListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<wm.b, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f33546a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(wm.b bVar) {
            wm.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.f34809b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull c1<z0, a1, xl.o> stylesDataManager, @NotNull u2<b1> stylesDataManagers) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(stylesDataManager, "stylesDataManager");
        Intrinsics.checkNotNullParameter(stylesDataManagers, "stylesDataManagers");
        this.f33538g = stylesDataManager;
        this.h = stylesDataManagers;
    }

    @Override // vm.l
    @NotNull
    public final hr.l F1(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        f0 m4 = this.f33538g.m(productId);
        n nVar = new n(this);
        m4.getClass();
        hr.l lVar = new hr.l(new f0(m4, nVar), new o(this), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // vm.l
    @NotNull
    public final hr.l F4(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        f0 f10 = this.f33538g.f(productId);
        p pVar = new p(this);
        f10.getClass();
        hr.l lVar = new hr.l(new f0(f10, pVar), new q(this), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // vm.l
    public final void H3(@NotNull String productId, @NotNull wm.i filters) {
        String apiRequestVal;
        String apiRequestVal2;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        c1<z0, a1, xl.o> c1Var = this.f33538g;
        wm.g option = filters.f34821a;
        Intrinsics.checkNotNullParameter(option, "option");
        int i10 = k.a.f33536a[option.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        apiRequestVal = StyleHintGender.KIDS_BABY.getApiRequestVal();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    apiRequestVal = StyleHintGender.MEN.getApiRequestVal();
                }
            } else {
                apiRequestVal = StyleHintGender.WOMEN.getApiRequestVal();
            }
        } else {
            apiRequestVal = StyleHintGender.ALL.getApiRequestVal();
        }
        wm.h hVar = filters.f34822b;
        Integer num = hVar.f34815a;
        Integer num2 = hVar.f34816b;
        List<wm.d> list = filters.f34823c;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            zr.u.l(((wm.d) it.next()).f34812c, arrayList);
        }
        String z10 = z.z(arrayList, ",", null, null, null, 62);
        String z11 = z.z(filters.f34824d, ",", null, null, b.f33546a, 30);
        gk.m unit = hVar.f34819e;
        Intrinsics.checkNotNullParameter(unit, "unit");
        int i11 = k.a.f33537b[unit.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                apiRequestVal2 = "";
            } else {
                apiRequestVal2 = StyleHintUnit.CM.getApiRequestVal();
            }
        } else {
            apiRequestVal2 = StyleHintUnit.INCH.getApiRequestVal();
        }
        gk.a.G5(this, c1Var.g(productId, apiRequestVal, num, num2, z10, z11, apiRequestVal2, 20), null, 3);
    }

    @Override // vm.l
    @NotNull
    public final hr.l N0(@NotNull e1 type, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(type, "type");
        f0 a10 = this.h.a(productId);
        r rVar = new r(type, this);
        a10.getClass();
        hr.l lVar = new hr.l(new f0(a10, rVar), new s(this), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // vm.l
    public final void Z2(@NotNull String productId, @NotNull wm.i filters, boolean z10) {
        int i10;
        String apiRequestVal;
        String apiRequestVal2;
        List<r1> list;
        Integer num;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        if (z10 && (num = this.f33544n) != null && num.intValue() < 20) {
            return;
        }
        if (z10 && (list = this.f33543m) != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        if (!z10) {
            this.f33543m = b0.f39229a;
            this.f33544n = 0;
        }
        c1<z0, a1, xl.o> c1Var = this.f33538g;
        wm.g option = filters.f34821a;
        Intrinsics.checkNotNullParameter(option, "option");
        int i11 = k.a.f33536a[option.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        apiRequestVal = StyleHintGender.KIDS_BABY.getApiRequestVal();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    apiRequestVal = StyleHintGender.MEN.getApiRequestVal();
                }
            } else {
                apiRequestVal = StyleHintGender.WOMEN.getApiRequestVal();
            }
        } else {
            apiRequestVal = StyleHintGender.ALL.getApiRequestVal();
        }
        wm.h hVar = filters.f34822b;
        Integer num2 = hVar.f34815a;
        Integer num3 = hVar.f34816b;
        List<wm.d> list2 = filters.f34823c;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            zr.u.l(((wm.d) it.next()).f34812c, arrayList);
        }
        String z11 = z.z(arrayList, ",", null, null, null, 62);
        String z12 = z.z(filters.f34824d, ",", null, null, a.f33545a, 30);
        gk.m unit = hVar.f34819e;
        Intrinsics.checkNotNullParameter(unit, "unit");
        int i12 = k.a.f33537b[unit.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                apiRequestVal2 = "";
            } else {
                apiRequestVal2 = StyleHintUnit.CM.getApiRequestVal();
            }
        } else {
            apiRequestVal2 = StyleHintUnit.INCH.getApiRequestVal();
        }
        gk.a.G5(this, c1Var.i(productId, apiRequestVal, num2, num3, z11, z12, apiRequestVal2, i10, z10), null, 3);
    }

    @Override // vm.l
    public final void n2(@NotNull String productId, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Integer num = this.f33542l;
        if (num != null && num.intValue() < 20) {
            return;
        }
        List<xl.k> list = this.f33541k;
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        dr.p l10 = this.f33538g.k(i10, productId, z10).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // vm.l
    @NotNull
    public final wq.j<Integer> o2(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.f33538g.h(productId);
    }

    @Override // vm.l
    public final void o3(@NotNull String productId, @NotNull wm.i filters) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        c1<z0, a1, xl.o> c1Var = this.f33538g;
        String a10 = k.a(filters.f34821a);
        wm.h hVar = filters.f34822b;
        gk.a.G5(this, c1Var.j(productId, a10, hVar.f34815a, hVar.f34816b, k.b(hVar.f34819e), 20), null, 3);
    }

    @Override // vm.l
    public final void v5(@NotNull String productId, String str, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Integer num = this.f33540j;
        if (num != null && num.intValue() < 20) {
            return;
        }
        d1 d1Var = this.f33539i;
        if (d1Var != null) {
            i10 = d1Var.f35853d;
        } else {
            i10 = 0;
        }
        dr.p l10 = this.h.c(productId, str, null, 20, i10, z10, true).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }
}
