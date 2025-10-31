package mk;

import an.i1;
import c8.d0;
import c8.i;
import gk.o;
import hr.f0;
import hr.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e extends gk.a implements c {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f23245g;

    @NotNull
    public final h8.a h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final q8.w f23246i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final hj.b f23247j;

    /* renamed from: k, reason: collision with root package name */
    public nk.e f23248k;

    /* renamed from: l, reason: collision with root package name */
    public int f23249l;

    /* compiled from: FavoriteListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f23251b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f23252c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f23253d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f23254e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f23255f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f23256i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f23257p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            super(0);
            this.f23251b = str;
            this.f23252c = str2;
            this.f23253d = str3;
            this.f23254e = str4;
            this.f23255f = str5;
            this.f23256i = str6;
            this.f23257p = str7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e.this.u1(this.f23251b, this.f23252c, this.f23253d, this.f23254e, this.f23255f, this.f23256i, this.f23257p, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<gk.k> f23259b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<gk.k> list) {
            super(0);
            this.f23259b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e.this.I5(this.f23259b);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull c8.i<nk.e, nk.a> favoritesDataManager, @NotNull h8.a locationDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull hj.b appsFlyerManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        Intrinsics.checkNotNullParameter(locationDataManager, "locationDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        this.f23245g = favoritesDataManager;
        this.h = locationDataManager;
        this.f23246i = commonPreferencesDataManager;
        this.f23247j = appsFlyerManager;
    }

    @Override // mk.c
    public final void E2(@NotNull gk.k id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        I5(zr.o.b(id2));
    }

    public final void I5(@NotNull List<gk.k> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        List<gk.k> list = ids;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (gk.k kVar : list) {
            arrayList.add(new d0(kVar.f14828a, kVar.f14829b, kVar.f14830c, kVar.f14831d, kVar.f14832e, (Boolean) null, 96));
        }
        gk.a.G5(this, this.f23245g.Z(arrayList, true), new b(ids), 1);
    }

    @Override // mk.c
    @NotNull
    public final h0 S2() {
        f0 f02 = this.f23245g.f0();
        yq.k kVar = h.f23266a;
        f02.getClass();
        h0 r10 = new hr.l(new hr.s(f02, kVar), new i(this), ar.a.f6229d, ar.a.f6228c).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // mk.c
    @NotNull
    public final String a() {
        return this.f23246i.a();
    }

    @Override // mk.c
    public final void a5(@NotNull List deleteIds, boolean z10) {
        Intrinsics.checkNotNullParameter(deleteIds, "deleteIds");
        if (z10) {
            this.f23248k = null;
            this.f23249l = 0;
        }
        int i10 = this.f23249l * 20;
        nk.e eVar = this.f23248k;
        if (eVar != null && i10 >= eVar.f24509a && deleteIds.isEmpty()) {
            return;
        }
        boolean isEmpty = deleteIds.isEmpty();
        q8.w wVar = this.f23246i;
        if (isEmpty) {
            dr.q f10 = i.a.a(this.f23245g, 20, i10, false, wVar.e(), 12).f(new l7.b(this, 11));
            Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
            F5(f10, o.c.RETRY, new f(this, z10, deleteIds));
            return;
        }
        List list = deleteIds;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            gk.k kVar = (gk.k) it.next();
            arrayList.add(new d0(kVar.f14828a, kVar.f14829b, kVar.f14830c, kVar.f14831d, kVar.f14832e, (Boolean) null, 96));
        }
        dr.a c10 = this.f23245g.Z(arrayList, true).c(i.a.a(this.f23245g, 20, i10, false, wVar.e(), 12));
        Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
        F5(c10, o.c.RETRY, new g(this, z10, deleteIds));
    }

    @Override // gk.a, gk.d0
    public final void dispose() {
        super.dispose();
    }

    @Override // mk.c
    @NotNull
    public final String e() {
        return this.f23246i.e();
    }

    @Override // mk.c
    public final boolean t() {
        return this.f23246i.t();
    }

    @Override // mk.c
    public final void u1(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6, String str7, boolean z10) {
        a0.a.t(str, "productId", str2, "productName", str3, "l1Id", str4, "colorCode");
        dr.q f10 = this.f23245g.c0(str3, str4, str5, str6, str7, Boolean.valueOf(z10)).f(new d(this, str, str2, 0));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        F5(f10, o.c.RETRY, new a(str, str2, str3, str4, str5, str6, str7));
    }
}
