package com.uniqlo.ja.catalogue.screen.storelist;

import an.a0;
import an.i1;
import an.o1;
import ar.a;
import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.b0;
import gk.o;
import hr.f0;
import hr.j0;
import hr.l0;
import hr.m0;
import hr.s0;
import i2.x;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import pm.c0;
import pm.e0;
import pm.g0;
import pm.h0;
import pm.i0;
import q8.w;
import v8.a;
import zr.z;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class StoreListUseCaseImpl extends gk.a implements com.uniqlo.ja.catalogue.screen.storelist.a {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public static final Pair<Double, Double> f10666y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public static final Pair<Double, Double> f10667z;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> f10668g;

    @NotNull
    public final x8.a<qm.d, om.b> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w f10669i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final h8.a f10670j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final e8.a<uk.a, uk.d> f10671k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final z8.b<xl.b, mm.a, mm.e, mm.f> f10672l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f10673m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final a0 f10674n;

    /* renamed from: o, reason: collision with root package name */
    public jm.c f10675o;

    /* renamed from: p, reason: collision with root package name */
    public a f10676p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<Double, Double>> f10677q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f10678r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f10679s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<gk.o> f10680t;

    @NotNull
    public final tr.a<Pair<String, Boolean>> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f10681v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f10682w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.a<qm.b> f10683x;

    /* compiled from: StoreListUseCaseImpl.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class StoreFetchException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Throwable f10684a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final o.a f10685b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreFetchException(@NotNull Throwable rootCause, @NotNull o.a failureType) {
            super(rootCause);
            Intrinsics.checkNotNullParameter(rootCause, "rootCause");
            Intrinsics.checkNotNullParameter(failureType, "failureType");
            this.f10684a = rootCause;
            this.f10685b = failureType;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f10686a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final Pair<Double, Double> f10687b;

        /* renamed from: c, reason: collision with root package name */
        public final String f10688c;

        /* renamed from: d, reason: collision with root package name */
        public final String f10689d;

        /* renamed from: e, reason: collision with root package name */
        public final b0 f10690e;

        /* renamed from: f, reason: collision with root package name */
        public final String f10691f;

        /* renamed from: g, reason: collision with root package name */
        public final Integer f10692g;

        public a(String str, @NotNull Pair<Double, Double> location, String str2, String str3, b0 b0Var, String str4, Integer num) {
            Intrinsics.checkNotNullParameter(location, "location");
            this.f10686a = str;
            this.f10687b = location;
            this.f10688c = str2;
            this.f10689d = str3;
            this.f10690e = b0Var;
            this.f10691f = str4;
            this.f10692g = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f10686a, aVar.f10686a) && Intrinsics.a(this.f10687b, aVar.f10687b) && Intrinsics.a(this.f10688c, aVar.f10688c) && Intrinsics.a(this.f10689d, aVar.f10689d) && this.f10690e == aVar.f10690e && Intrinsics.a(this.f10691f, aVar.f10691f) && Intrinsics.a(this.f10692g, aVar.f10692g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int i10 = 0;
            String str = this.f10686a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode6 = (this.f10687b.hashCode() + (hashCode * 31)) * 31;
            String str2 = this.f10688c;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i11 = (hashCode6 + hashCode2) * 31;
            String str3 = this.f10689d;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i12 = (i11 + hashCode3) * 31;
            b0 b0Var = this.f10690e;
            if (b0Var == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = b0Var.hashCode();
            }
            int i13 = (i12 + hashCode4) * 31;
            String str4 = this.f10691f;
            if (str4 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str4.hashCode();
            }
            int i14 = (i13 + hashCode5) * 31;
            Integer num = this.f10692g;
            if (num != null) {
                i10 = num.hashCode();
            }
            return i14 + i10;
        }

        @NotNull
        public final String toString() {
            return "RequestParams(skuId=" + this.f10686a + ", location=" + this.f10687b + ", keyword=" + this.f10688c + ", area1Code=" + this.f10689d + ", storeType=" + this.f10690e + ", storeItemCode=" + this.f10691f + ", parkingFlag=" + this.f10692g + ")";
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.D5();
            storeListUseCaseImpl.f10681v.c(Boolean.TRUE);
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10695b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f10696c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f10697d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f10698e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f10699f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f10700i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f10701p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f10702q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f10703r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ int f10704s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ boolean f10705t;
        public final /* synthetic */ String u;

        public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, boolean z10, String str10) {
            this.f10695b = str;
            this.f10696c = str2;
            this.f10697d = str3;
            this.f10698e = str4;
            this.f10699f = str5;
            this.f10700i = str6;
            this.f10701p = str7;
            this.f10702q = str8;
            this.f10703r = str9;
            this.f10704s = i10;
            this.f10705t = z10;
            this.u = str10;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.f10681v.c(Boolean.FALSE);
            storeListUseCaseImpl.f10680t.c(new gk.o(it, null, gk.p.b(it, o.a.BASKET), new com.uniqlo.ja.catalogue.screen.storelist.b(StoreListUseCaseImpl.this, this.f10695b, this.f10696c, this.f10697d, this.f10698e, this.f10699f, this.f10700i, this.f10701p, this.f10702q, this.f10703r, this.f10704s, this.f10705t, this.u), o.c.UNDEFINED, 2));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl.this.D5();
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a b9 = gk.p.b(it, o.a.BASKET);
            o.c cVar = o.c.UNDEFINED;
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.f10680t.c(new gk.o(it, null, b9, new com.uniqlo.ja.catalogue.screen.storelist.c(storeListUseCaseImpl), cVar, 2));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a b9 = gk.p.b(it, o.a.BASKET);
            o.c cVar = o.c.UNDEFINED;
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.f10680t.c(new gk.o(it, null, b9, new com.uniqlo.ja.catalogue.screen.storelist.d(storeListUseCaseImpl), cVar, 2));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final g<T, R> f10709a = new g<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            ((Number) obj).longValue();
            return StoreListUseCaseImpl.f10667z;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class h<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public static final h<T> f10710a = new h<>();

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.i(it, "get current location failed", new Object[0]);
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class i<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final i<T, R> f10711a = new i<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return wq.j.p(StoreListUseCaseImpl.f10667z);
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f10712a = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.h(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<Pair<? extends Double, ? extends Double>, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Double, ? extends Double> pair) {
            Pair<? extends Double, ? extends Double> it = pair;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl.this.f10677q.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class l<T> implements yq.e {
        public l() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl.this.f10678r.c(Boolean.TRUE);
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class m<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10716b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f10717c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f10718d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f10719e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f10720f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ b0 f10721i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f10722p;

        public m(String str, String str2, String str3, String str4, String str5, b0 b0Var, String str6) {
            this.f10716b = str;
            this.f10717c = str2;
            this.f10718d = str3;
            this.f10719e = str4;
            this.f10720f = str5;
            this.f10721i = b0Var;
            this.f10722p = str6;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            Throwable throwable = (Throwable) obj;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.f10678r.c(Boolean.FALSE);
            b9 = gk.p.b(throwable, o.a.DEFAULT);
            o.a aVar = o.a.ACCESS_RESTRICTION;
            if (b9 != aVar) {
                aVar = o.a.INVENTORY;
            }
            StoreListUseCaseImpl.I5(storeListUseCaseImpl, throwable, aVar, new com.uniqlo.ja.catalogue.screen.storelist.e(StoreListUseCaseImpl.this, this.f10716b, this.f10717c, this.f10718d, this.f10719e, this.f10720f, this.f10721i, this.f10722p));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10724b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f10725c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f10726d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f10727e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f10728f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ b0 f10729i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f10730p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, String str2, String str3, String str4, String str5, b0 b0Var, String str6) {
            super(0);
            this.f10724b = str;
            this.f10725c = str2;
            this.f10726d = str3;
            this.f10727e = str4;
            this.f10728f = str5;
            this.f10729i = b0Var;
            this.f10730p = str6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StoreListUseCaseImpl.this.m5(this.f10724b, this.f10725c, this.f10726d, this.f10727e, this.f10728f, this.f10729i, this.f10730p, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class o<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10732b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f10733c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f10734d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f10735e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f10736f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f10737i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f10738p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ b0 f10739q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f10740r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ Integer f10741s;

        public o(String str, int i10, String str2, String str3, String str4, String str5, String str6, b0 b0Var, String str7, Integer num) {
            this.f10732b = str;
            this.f10733c = i10;
            this.f10734d = str2;
            this.f10735e = str3;
            this.f10736f = str4;
            this.f10737i = str5;
            this.f10738p = str6;
            this.f10739q = b0Var;
            this.f10740r = str7;
            this.f10741s = num;
        }

        public static final Pair<Throwable, o.a> a(Throwable th2) {
            if (th2 instanceof CompositeException) {
                List<Throwable> list = ((CompositeException) th2).f17446a;
                Intrinsics.checkNotNullExpressionValue(list, "getExceptions(...)");
                Throwable th3 = (Throwable) z.v(list);
                if (th3 != null) {
                    return a(th3);
                }
            } else if (th2 instanceof StoreFetchException) {
                StoreFetchException storeFetchException = (StoreFetchException) th2;
                return new Pair<>(storeFetchException.f10684a, storeFetchException.f10685b);
            }
            return new Pair<>(th2, o.a.DEFAULT);
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable original = (Throwable) obj;
            Intrinsics.checkNotNullParameter(original, "original");
            Pair<Throwable, o.a> a10 = a(original);
            Throwable th2 = a10.f21784a;
            o.a aVar = a10.f21785b;
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            StoreListUseCaseImpl.I5(storeListUseCaseImpl, th2, aVar, new com.uniqlo.ja.catalogue.screen.storelist.f(storeListUseCaseImpl, this.f10732b, this.f10733c, this.f10734d, this.f10735e, this.f10736f, this.f10737i, this.f10738p, this.f10739q, this.f10740r, this.f10741s));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class p<T> implements yq.e {
        public p() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            StoreListUseCaseImpl.this.f10683x.c(new qm.b(it.f39073z, (qm.a) new jh.h().d(qm.a.class, it.A)));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class q<T> implements yq.e {
        public q() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable throwable = (Throwable) obj;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            StoreListUseCaseImpl storeListUseCaseImpl = StoreListUseCaseImpl.this;
            storeListUseCaseImpl.E5();
            StoreListUseCaseImpl.I5(storeListUseCaseImpl, throwable, o.a.OFFLINE, new com.uniqlo.ja.catalogue.screen.storelist.h(storeListUseCaseImpl));
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function0<Unit> {
        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StoreListUseCaseImpl.this.l5();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class s<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ StoreListUseCaseImpl f10745a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10746b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f10747c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f10748d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f10749e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f10750f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ b0 f10751i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f10752p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ Integer f10753q;

        public s(b0 b0Var, StoreListUseCaseImpl storeListUseCaseImpl, Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
            this.f10745a = storeListUseCaseImpl;
            this.f10746b = str;
            this.f10747c = str2;
            this.f10748d = str3;
            this.f10749e = str4;
            this.f10750f = str5;
            this.f10751i = b0Var;
            this.f10752p = str6;
            this.f10753q = num;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        public final void accept(Object obj) {
            Pair pair;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof StoreFetchException) {
                StoreFetchException storeFetchException = (StoreFetchException) it;
                pair = new Pair(storeFetchException.f10684a, storeFetchException.f10685b);
            } else {
                pair = new Pair(it, o.a.DEFAULT);
            }
            Throwable th2 = (Throwable) pair.f21784a;
            o.a aVar = (o.a) pair.f21785b;
            StoreListUseCaseImpl storeListUseCaseImpl = this.f10745a;
            String str = this.f10746b;
            String str2 = this.f10747c;
            String str3 = this.f10748d;
            String str4 = this.f10749e;
            String str5 = this.f10750f;
            StoreListUseCaseImpl.I5(storeListUseCaseImpl, th2, aVar, new com.uniqlo.ja.catalogue.screen.storelist.i(this.f10751i, storeListUseCaseImpl, this.f10753q, str, str2, str3, str4, str5, this.f10752p));
        }
    }

    static {
        Double valueOf = Double.valueOf(-1.0d);
        f10666y = new Pair<>(valueOf, valueOf);
        f10667z = new Pair<>(null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreListUseCaseImpl(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull v8.a<am.f, jm.c, jm.b, qm.f> searchDataManager, @NotNull x8.a<qm.d, om.b> storeDataManager, @NotNull w commonPreferencesDataManager, @NotNull h8.a locationDataManager, @NotNull e8.a<uk.a, uk.d> inventoryDataManager, @NotNull z8.b<xl.b, mm.a, mm.e, mm.f> storeBasketDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull a0 featureFlagsConfiguration) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(storeDataManager, "storeDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(locationDataManager, "locationDataManager");
        Intrinsics.checkNotNullParameter(inventoryDataManager, "inventoryDataManager");
        Intrinsics.checkNotNullParameter(storeBasketDataManager, "storeBasketDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f10668g = searchDataManager;
        this.h = storeDataManager;
        this.f10669i = commonPreferencesDataManager;
        this.f10670j = locationDataManager;
        this.f10671k = inventoryDataManager;
        this.f10672l = storeBasketDataManager;
        this.f10673m = remoteConfigDataManager;
        this.f10674n = featureFlagsConfiguration;
        tr.a<Pair<Double, Double>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f10677q = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f10678r = D2;
        this.f10679s = androidx.activity.b.l("create(...)");
        this.f10680t = androidx.activity.b.l("create(...)");
        tr.a<Pair<String, Boolean>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.u = D3;
        tr.a<Boolean> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f10681v = D4;
        this.f10682w = androidx.activity.b.l("create(...)");
        tr.a<qm.b> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f10683x = D5;
    }

    public static final void I5(StoreListUseCaseImpl storeListUseCaseImpl, Throwable th2, o.a aVar, Function0 function0) {
        storeListUseCaseImpl.getClass();
        if (th2 instanceof NetworkNotAvailableException) {
            aVar = o.a.OFFLINE;
        }
        storeListUseCaseImpl.C5(new gk.o(th2, null, aVar, function0, o.c.RETRY, 2));
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void E4(int i10, @NotNull String key, @NotNull String skuCode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(skuCode, "skuCode");
        xq.b m4 = J5(i10).k(this.f14801b).o(this.f14800a).g(new com.uniqlo.ja.catalogue.screen.storelist.g(this, key, i10, skuCode)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void I0() {
        ir.n x10 = this.f10673m.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        dr.j jVar = new dr.j(new ir.f(new ir.r(x10, null, aVar).g(vq.b.a()), new p()));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j<qm.d> I3() {
        return this.h.d();
    }

    public final ir.i J5(int i10) {
        ir.n x10 = this.f10673m.x();
        x xVar = new x(3);
        x10.getClass();
        ir.i iVar = new ir.i(new ir.r(x10, xVar, null), new e0());
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }

    public final fr.d K5(String str, String str2, String str3, String str4, String str5, b0 b0Var, String str6, Integer num) {
        fr.d dVar = new fr.d(new hr.o(new j0(g5().x(this.f14800a), com.uniqlo.ja.catalogue.screen.storelist.j.f10801a)), new com.uniqlo.ja.catalogue.screen.storelist.l(b0Var, this, num, str2, str4, str5, str6, str, str3));
        Intrinsics.checkNotNullExpressionValue(dVar, "flatMapCompletable(...)");
        return dVar;
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void L1() {
        gk.a.G5(this, this.f10669i.E0(), null, 3);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 O3() {
        tr.b<gk.o> bVar = this.f10680t;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j P1(@NotNull List skuFilters, @NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter("key_search_recommended_stores", "key");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
        f0 H0 = this.f10668g.H0("key_search_recommended_stores");
        H0.getClass();
        wq.j<T> source1 = new hr.o(H0).a();
        Intrinsics.checkNotNullExpressionValue(source1, "toObservable(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        tr.b<String> source2 = this.f10682w;
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        g0 g0Var = new g0(this, productId, str, skuFilters);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        f10.getClass();
        f0 f0Var = new f0(new m0(new l0(new hr.l(f10, g0Var, iVar, hVar))), h0.f27628a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        f0 f0Var2 = new f0(or.b.a(this.f10671k.a(), f0Var), i0.f27631a);
        Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
        wq.j q10 = wq.j.q(new hr.s(f0Var, ac.g.f450a0), f0Var2);
        Intrinsics.checkNotNullExpressionValue(q10, "merge(...)");
        return q10;
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void Q3(@NotNull String l2Id, @NotNull String priceGroup, @NotNull String communicationCode, String str, String str2, String str3, String str4, @NotNull String g1ImsStoreId6, @NotNull String basketId, int i10, boolean z10, String str5) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        dr.s o10 = this.f10672l.b(l2Id, priceGroup, communicationCode, str, str2, str3, str4, g1ImsStoreId6, basketId, i10, true, z10, str5).k(this.f14801b).o(this.f14800a);
        b bVar = new b();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(bVar, iVar, hVar, hVar).f(new s7.c(this, 10)).g(new c(l2Id, priceGroup, communicationCode, str, str2, str3, str4, g1ImsStoreId6, basketId, i10, z10, str5)).l();
        cr.f fVar = new cr.f(new c8.q(this, 10));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 U() {
        tr.a<Pair<String, Boolean>> aVar = this.u;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void U2(boolean z10) {
        Pair<Double, Double> pair = f10666y;
        tr.a<Pair<Double, Double>> aVar = this.f10677q;
        aVar.c(pair);
        if (!z10) {
            aVar.c(f10667z);
            return;
        }
        wq.j<Pair<Double, Double>> a10 = this.f10670j.a();
        a10.getClass();
        f0 f0Var = new f0(a10, new a.g());
        Intrinsics.checkNotNullExpressionValue(f0Var, "cast(R::class.java)");
        s0 x10 = new j0(new hr.l(new hr.b(new wq.m[]{f0Var, new f0(wq.j.z(5L, TimeUnit.SECONDS), g.f10709a)}), ar.a.f6229d, h.f10710a, ar.a.f6228c), i.f10711a).x(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
        or.a.a(or.c.h(x10, j.f10712a, null, new k(), 2), this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final boolean U3() {
        return this.f10669i.E();
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j<mm.f> U4() {
        return this.f10672l.c();
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final f0 Y2() {
        Intrinsics.checkNotNullParameter("key_search_stores", "key");
        f0 t02 = this.f10668g.t0("key_search_stores");
        pm.j0 j0Var = new pm.j0(this);
        t02.getClass();
        f0 f0Var = new f0(t02, j0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final String a() {
        return this.f10669i.a();
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j<mm.e> a0() {
        return this.f10672l.a0();
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void a4(@NotNull String key, String str, String str2, String str3, String str4, b0 b0Var, String str5, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        xq.b m4 = K5(key, str, str2, str3, str4, b0Var, str5, num).k(this.f14801b).o(this.f14800a).g(new s(b0Var, this, num, key, str, str2, str3, str4, str5)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 d0() {
        tr.b<o1> bVar = this.f10679s;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j<mm.a> e4() {
        return this.f10672l.d();
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final wq.j f5() {
        Intrinsics.checkNotNullParameter("key_search_stores_filter", "key");
        return this.f10668g.t0("key_search_stores_filter");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.s g5() {
        rg.b bVar = rg.b.f29683e;
        tr.a<Pair<Double, Double>> aVar = this.f10677q;
        aVar.getClass();
        hr.s sVar = new hr.s(aVar, bVar);
        Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
        return sVar;
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 k2() {
        tr.a<qm.b> aVar = this.f10683x;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 l2() {
        tr.a<Boolean> aVar = this.f10678r;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void l5() {
        dr.p l10 = this.h.b(true).o(this.f14800a).g(new q()).f(new pm.b0(this, 0)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        F5(l10, o.c.RETRY, new r());
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void m5(@NotNull String key, String str, String str2, String str3, String str4, b0 b0Var, String str5, Integer num) {
        a.f fVar;
        Intrinsics.checkNotNullParameter(key, "key");
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f10668g;
        String str6 = null;
        if (b0Var != null) {
            fVar = b0Var.toEntityType();
        } else {
            fVar = null;
        }
        if (str != null) {
            str6 = o0.k(str);
        }
        if (str6 == null) {
            str6 = "";
        }
        dr.s o10 = a.C0472a.c(aVar, key, str, str2, null, null, null, str3, str4, fVar, str5, num, 20, 0, str6, 2339640).o(this.f14800a);
        l lVar = new l();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(lVar, iVar, hVar, hVar).g(new m(key, str, str2, str3, str4, b0Var, str5)).f(new c0(this, 0)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        F5(l10, o.c.RETRY, new n(key, str, str2, str3, str4, b0Var, str5));
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void s0() {
        dr.s o10 = this.f10672l.s0().k(this.f14801b).o(this.f14800a);
        d dVar = new d();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(dVar, iVar, hVar, hVar).g(new e()).l();
        cr.f fVar = new cr.f(new pm.b0(this, 1));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    @NotNull
    public final hr.a0 v4() {
        tr.a<Boolean> aVar = this.f10681v;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void x5(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3, String str4, String str5, String str6, b0 b0Var, String str7, Integer num) {
        ag.x.l(str, "keyRecommendedStores", str2, "skuCode", str3, "keyStores");
        xq.b m4 = new dr.n(new wq.d[]{J5(i10), K5(str3, str2, str4, str5, str6, b0Var, str7, num)}).k(this.f14801b).o(this.f14800a).g(new o(str, i10, str2, str3, str4, str5, str6, b0Var, str7, num)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // com.uniqlo.ja.catalogue.screen.storelist.a
    public final void y0() {
        xq.b m4 = this.f10672l.y0().k(this.f14801b).o(this.f14800a).g(new f()).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }
}
