package p7;

import a2.p;
import com.fastretailing.data.basket.entity.AlterationDetailBasket;
import com.fastretailing.data.basket.entity.Basket;
import com.fastretailing.data.basket.entity.BasketMergence;
import com.fastretailing.data.basket.entity.BasketOrderSummary;
import com.fastretailing.data.basket.entity.BasketResult;
import com.fastretailing.data.basket.entity.NewBasketItemV1;
import dr.r;
import hr.a0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p7.i;
import w7.s;
import w7.x;
import w7.y;
import yr.l;
import zr.o;

/* compiled from: BasketDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class b<T> implements p7.a<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f27140a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, Basket> f27141b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final h f27142c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f27143d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<T> f27144e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final y<Integer> f27145f;

    /* compiled from: BasketDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<T> f27146a;

        public a(b<T> bVar) {
            this.f27146a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String str;
            Basket it = (Basket) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            BasketResult result = it.getResult();
            if (result != null) {
                str = result.getBasketId();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            b.a(this.f27146a, it, str);
        }
    }

    /* compiled from: BasketDataManagerV1Impl.kt */
    /* renamed from: p7.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0363b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<T> f27147a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f27148b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f27149c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f27150d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f27151e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f27152f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f27153i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f27154p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f27155q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f27156r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ String f27157s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ String f27158t;
        public final /* synthetic */ String u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f27159v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0363b(b<T> bVar, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            super(0);
            this.f27147a = bVar;
            this.f27148b = str;
            this.f27149c = str2;
            this.f27150d = str3;
            this.f27151e = str4;
            this.f27152f = i10;
            this.f27153i = str5;
            this.f27154p = str6;
            this.f27155q = str7;
            this.f27156r = str8;
            this.f27157s = str9;
            this.f27158t = str10;
            this.u = str11;
            this.f27159v = str12;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f27147a.h0(this.f27148b, this.f27149c, this.f27150d, this.f27151e, this.f27152f, this.f27153i, this.f27154p, this.f27155q, this.f27156r, this.f27157s, this.f27158t, this.u, this.f27159v, false);
        }
    }

    /* compiled from: BasketDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<T> f27160a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f27161b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b<T> bVar, String str) {
            super(0);
            this.f27160a = bVar;
            this.f27161b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f27160a.e0(this.f27161b);
        }
    }

    public b(@NotNull h local, @NotNull i remote, @NotNull x basketMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(basketMapper, "basketMapper");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f27140a = remote;
        this.f27141b = basketMapper;
        this.f27142c = local;
        this.f27143d = devicesDataManager;
        tr.a<T> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f27144e = D;
        this.f27145f = new y<>(0);
    }

    public static final void a(b bVar, Basket basket, String str) {
        int i10;
        BasketOrderSummary orderSummary;
        bVar.f27144e.c(bVar.f27141b.a(basket));
        BasketResult result = basket.getResult();
        if (result != null && (orderSummary = result.getOrderSummary()) != null) {
            i10 = orderSummary.getProductsCount();
        } else {
            i10 = 0;
        }
        bVar.f27142c.f27191a.edit().putInt("basket_item_count", i10).apply();
        bVar.f27145f.b(Integer.valueOf(i10), str);
    }

    @Override // p7.a
    @NotNull
    public final wq.b e0(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        i iVar = this.f27140a;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        i.b bVar = iVar.f27193b;
        w7.b bVar2 = iVar.f27194c;
        dr.j jVar = new dr.j(s.d(bVar.a(bVar2.a(), bVar2.B0(), productId, bVar2.getLocale(), bVar2.getLocale()), iVar.f27195d));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return s.a(jVar, this.f27143d, true, new c(this, productId));
    }

    @Override // p7.a
    @NotNull
    public final r f0(String str, @NotNull String extraBasketId, boolean z10) {
        Intrinsics.checkNotNullParameter(extraBasketId, "extraBasketId");
        i iVar = this.f27140a;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(extraBasketId, "extraBasketId");
        w7.b bVar = iVar.f27194c;
        return s.a(ag.x.d(new ir.f(s.d(iVar.f27192a.b(bVar.a(), bVar.B0(), new BasketMergence(str, extraBasketId)), iVar.f27195d), new p7.c(this)), "ignoreElement(...)"), this.f27143d, z10, new d(this, str, extraBasketId, z10));
    }

    @Override // p7.a
    @NotNull
    public final a0 g0() {
        tr.a<T> aVar = this.f27144e;
        return p.g(aVar, aVar, "hide(...)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p7.a
    @NotNull
    public final wq.b h0(String str, @NotNull String str2, @NotNull String l2Id, @NotNull String str3, int i10, String str4, String str5, String str6, String str7, String str8, String str9, String str10, @NotNull String str11, boolean z10) {
        l lVar;
        a0.a.t(str2, "productId", l2Id, "l2Id", str3, "communicationCode", str11, "itemName");
        List list = null;
        Float f10 = null;
        if (str4 != null) {
            lVar = new l(str4, str5, str6);
        } else {
            lVar = null;
        }
        i iVar = this.f27140a;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        if (lVar != null) {
            String str12 = (String) lVar.f37747a;
            B b9 = lVar.f37748b;
            String str13 = (String) b9;
            if (str13 != null) {
                f10 = kotlin.text.l.e(str13);
            }
            list = o.b(new AlterationDetailBasket(str12, f10, String.valueOf(b9), (String) lVar.f37749c));
        }
        w7.b bVar = iVar.f27194c;
        return s.a(ag.x.d(new ir.f(s.d(iVar.f27192a.a(bVar.a(), bVar.B0(), new NewBasketItemV1(str, l2Id, i10, list)), iVar.f27195d), new a(this)), "ignoreElement(...)"), this.f27143d, z10, new C0363b(this, str, str2, l2Id, str3, i10, str4, str5, str6, str7, str8, str9, str10, str11));
    }
}
