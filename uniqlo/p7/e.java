package p7;

import a2.p;
import com.fastretailing.data.basket.entity.AlterationDetailBasket;
import com.fastretailing.data.basket.entity.BasketMergeV2Ids;
import com.fastretailing.data.basket.entity.BasketResultV2;
import com.fastretailing.data.basket.entity.NewBasketItemV2;
import com.fastretailing.data.basket.entity.OrderSummary;
import com.fastretailing.data.common.entity.SPAResponseT;
import dr.r;
import hr.a0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;
import org.jetbrains.annotations.NotNull;
import p7.j;
import w7.s;
import w7.x;
import w7.y;
import zr.o;

/* compiled from: BasketDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class e<T> implements p7.a<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f27167a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, SPAResponseT<BasketResultV2>> f27168b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final h f27169c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f27170d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<T> f27171e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final y<Integer> f27172f;

    /* compiled from: BasketDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<T> f27173a;

        public a(e<T> eVar) {
            this.f27173a = eVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String str;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            BasketResultV2 basketResultV2 = (BasketResultV2) it.getResult();
            if (basketResultV2 != null) {
                str = basketResultV2.getBasketId();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            e.a(this.f27173a, it, str);
        }
    }

    /* compiled from: BasketDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<T> f27174a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f27175b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f27176c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f27177d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f27178e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f27179f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f27180i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f27181p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f27182q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f27183r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ String f27184s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ String f27185t;
        public final /* synthetic */ String u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f27186v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e<T> eVar, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            super(0);
            this.f27174a = eVar;
            this.f27175b = str;
            this.f27176c = str2;
            this.f27177d = str3;
            this.f27178e = str4;
            this.f27179f = i10;
            this.f27180i = str5;
            this.f27181p = str6;
            this.f27182q = str7;
            this.f27183r = str8;
            this.f27184s = str9;
            this.f27185t = str10;
            this.u = str11;
            this.f27186v = str12;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f27174a.h0(this.f27175b, this.f27176c, this.f27177d, this.f27178e, this.f27179f, this.f27180i, this.f27181p, this.f27182q, this.f27183r, this.f27184s, this.f27185t, this.u, this.f27186v, false);
        }
    }

    public e(@NotNull h local, @NotNull j remote, @NotNull x basketMapperV2, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(basketMapperV2, "basketMapperV2");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f27167a = remote;
        this.f27168b = basketMapperV2;
        this.f27169c = local;
        this.f27170d = devicesDataManager;
        tr.a<T> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f27171e = D;
        this.f27172f = new y<>(0);
    }

    public static final void a(e eVar, SPAResponseT sPAResponseT, String str) {
        int i10;
        OrderSummary orderSummary;
        eVar.f27171e.c(eVar.f27168b.a(sPAResponseT));
        BasketResultV2 basketResultV2 = (BasketResultV2) sPAResponseT.getResult();
        if (basketResultV2 != null && (orderSummary = basketResultV2.getOrderSummary()) != null) {
            i10 = orderSummary.getProductsCount();
        } else {
            i10 = 0;
        }
        eVar.f27169c.f27191a.edit().putInt("basket_item_count", i10).apply();
        eVar.f27172f.b(Integer.valueOf(i10), str);
    }

    @Override // p7.a
    @NotNull
    public final wq.b e0(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        throw new IllegalStateException("Function not implemented");
    }

    @Override // p7.a
    @NotNull
    public final r f0(String str, @NotNull String conciergeBasketId, boolean z10) {
        Intrinsics.checkNotNullParameter(conciergeBasketId, "conciergeBasketId");
        j jVar = this.f27167a;
        jVar.getClass();
        Intrinsics.checkNotNullParameter(conciergeBasketId, "conciergeBasketId");
        w7.b bVar = jVar.f27197b;
        return s.a(ag.x.d(new ir.f(s.f(jVar.f27196a.b(bVar.B0(), bVar.getLocale(), new BasketMergeV2Ids(str, conciergeBasketId), true), jVar.f27198c), new f(this)), "ignoreElement(...)"), this.f27170d, z10, new g(this, str, conciergeBasketId));
    }

    @Override // p7.a
    @NotNull
    public final a0 g0() {
        tr.a<T> aVar = this.f27171e;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // p7.a
    @NotNull
    public final wq.b h0(String str, @NotNull String productId, @NotNull String l2Id, @NotNull String communicationCode, int i10, String str2, String str3, String str4, String priceGroupSequence, String str5, String str6, String str7, @NotNull String itemName, boolean z10) {
        Float f10;
        boolean z11;
        List list;
        a0.a.t(productId, "productId", l2Id, "l2Id", communicationCode, "communicationCode", itemName, "itemName");
        if (priceGroupSequence != null) {
            if (str3 != null) {
                f10 = l.e(str3);
            } else {
                f10 = null;
            }
            j jVar = this.f27167a;
            jVar.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(l2Id, "l2Id");
            Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
            Intrinsics.checkNotNullParameter(itemName, "itemName");
            Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
            boolean z12 = false;
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11 && f10 != null) {
                if (str4 == null || str4.length() == 0) {
                    z12 = true;
                }
                if (!z12) {
                    list = o.b(new AlterationDetailBasket(str2, f10, f10.toString(), str4));
                    j.a aVar = jVar.f27196a;
                    w7.b bVar = jVar.f27197b;
                    return s.a(ag.x.d(new ir.f(s.f(aVar.a(productId, null, bVar.B0(), bVar.getLocale(), new NewBasketItemV2(str, l2Id, priceGroupSequence, communicationCode, i10, itemName, str5, str6, str7, list), Boolean.TRUE, true), jVar.f27198c), new a(this)), "ignoreElement(...)"), this.f27170d, z10, new b(this, str, productId, l2Id, communicationCode, i10, str2, str3, str4, priceGroupSequence, str5, str6, str7, itemName));
                }
            }
            list = null;
            j.a aVar2 = jVar.f27196a;
            w7.b bVar2 = jVar.f27197b;
            return s.a(ag.x.d(new ir.f(s.f(aVar2.a(productId, null, bVar2.B0(), bVar2.getLocale(), new NewBasketItemV2(str, l2Id, priceGroupSequence, communicationCode, i10, itemName, str5, str6, str7, list), Boolean.TRUE, true), jVar.f27198c), new a(this)), "ignoreElement(...)"), this.f27170d, z10, new b(this, str, productId, l2Id, communicationCode, i10, str2, str3, str4, priceGroupSequence, str5, str6, str7, itemName));
        }
        return wq.b.i(new IllegalArgumentException("priceGroupSequence is null"));
    }
}
