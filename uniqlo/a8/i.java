package a8;

import jj.jq;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mt.k;
import org.jetbrains.annotations.NotNull;
import q8.y0;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class i implements f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f406a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final y0 f407b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final q8.a f408c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final b0 f409d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final d f410e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f411f;

    /* renamed from: g, reason: collision with root package name */
    public String f412g;

    /* compiled from: DevicesDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f413a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f414b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f415c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f416d;

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            a0.a.t(str, "loginHash", str2, "deviceHash", str3, "memberId", str4, "sub");
            this.f413a = str;
            this.f414b = str2;
            this.f415c = str3;
            this.f416d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f413a, aVar.f413a) && Intrinsics.a(this.f414b, aVar.f414b) && Intrinsics.a(this.f415c, aVar.f415c) && Intrinsics.a(this.f416d, aVar.f416d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f416d.hashCode() + a0.a.d(this.f415c, a0.a.d(this.f414b, this.f413a.hashCode() * 31, 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TmpData(loginHash=");
            sb2.append(this.f413a);
            sb2.append(", deviceHash=");
            sb2.append(this.f414b);
            sb2.append(", memberId=");
            sb2.append(this.f415c);
            sb2.append(", sub=");
            return androidx.activity.b.h(sb2, this.f416d, ')');
        }
    }

    /* compiled from: DevicesDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<Boolean, wq.p<String>> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final wq.p<String> invoke(Boolean bool) {
            wq.t d5;
            boolean booleanValue = bool.booleanValue();
            i iVar = i.this;
            q8.a aVar = iVar.f408c;
            if (c.a(aVar)) {
                d5 = wq.p.f("");
                Intrinsics.checkNotNullExpressionValue(d5, "just(...)");
            } else if (aVar.P()) {
                d5 = wq.p.f("");
                Intrinsics.checkNotNullExpressionValue(d5, "just(...)");
            } else {
                int i10 = 2;
                if (aVar.O()) {
                    y0 y0Var = iVar.f407b;
                    if (y0Var.O()) {
                        d5 = iVar.d();
                    } else {
                        d5 = iVar.f(y0Var, y0Var.R()).f(new l7.b(iVar, i10)).d(wq.p.f(aVar.c0()));
                        Intrinsics.checkNotNullExpressionValue(d5, "andThen(...)");
                    }
                } else if (booleanValue) {
                    d5 = iVar.d();
                } else {
                    ir.k s12 = new ir.k(new l7.k(iVar, 1));
                    Intrinsics.checkNotNullExpressionValue(s12, "fromCallable(...)");
                    ir.k s22 = new ir.k(new q5.g(iVar, i10));
                    Intrinsics.checkNotNullExpressionValue(s22, "fromCallable(...)");
                    Intrinsics.checkNotNullParameter(s12, "s1");
                    Intrinsics.checkNotNullParameter(s22, "s2");
                    wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                    Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                    d5 = new ir.i(m4, new p(iVar)).d(new ir.k(new l7.l(iVar, 1)));
                    Intrinsics.checkNotNullExpressionValue(d5, "andThen(...)");
                }
            }
            ir.f fVar = new ir.f(d5, new n(iVar));
            Intrinsics.checkNotNullExpressionValue(fVar, "doOnSuccess(...)");
            return fVar;
        }
    }

    public i(@NotNull d deviceNameProvider, @NotNull v remote, @NotNull b0 loginHashProvider, @NotNull q8.a newPreferences, @NotNull y0 oldAccountPreferences, @NotNull String channelKey) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(oldAccountPreferences, "oldAccountPreferences");
        Intrinsics.checkNotNullParameter(newPreferences, "newPreferences");
        Intrinsics.checkNotNullParameter(loginHashProvider, "loginHashProvider");
        Intrinsics.checkNotNullParameter(deviceNameProvider, "deviceNameProvider");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        this.f406a = remote;
        this.f407b = oldAccountPreferences;
        this.f408c = newPreferences;
        this.f409d = loginHashProvider;
        this.f410e = deviceNameProvider;
        this.f411f = channelKey;
    }

    @Override // a8.f
    @NotNull
    public final dr.h a() {
        dr.h hVar = new dr.h(new l7.q(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // a8.f
    @NotNull
    public final ir.k b() {
        ir.k kVar = new ir.k(new h(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    public final ir.n c(wq.p pVar) {
        ir.n nVar = new ir.n(new ir.f(new ir.h(pVar, new k(this)), new l(this)), m.f421a);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    public final ir.n d() {
        wq.p pVar;
        q8.a aVar = this.f408c;
        String u = aVar.u();
        String b9 = aVar.b();
        if (u != null && b9 != null) {
            pVar = wq.p.f(new Pair(u, b9));
        } else {
            ir.k kVar = new ir.k(new h(this, 1));
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            pVar = kVar;
        }
        return c(pVar);
    }

    @NotNull
    public final String e(String str) {
        String a10 = this.f410e.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f411f);
        if (str == null) {
            str = this.f409d.a();
        }
        String n10 = a0.a.n(sb2, str, a10);
        mt.k kVar = mt.k.f23745d;
        String e10 = k.a.c(n10).h("SHA-256").e();
        Intrinsics.checkNotNullExpressionValue(e10, "base64Url(...)");
        return e10;
    }

    public final dr.j f(q8.s sVar, boolean z10) {
        ir.k kVar = new ir.k(new h(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return ag.x.d(new ir.f(new ir.h(kVar, new t(this, sVar, z10)), new u(this)), "ignoreElement(...)");
    }

    @Override // a8.f
    @NotNull
    public final ir.k u() {
        ir.k kVar = new ir.k(new g(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // a8.f
    @NotNull
    public final wq.p<String> v(boolean z10) {
        ir.m mVar;
        b bVar = new b();
        if (z10) {
            return bVar.invoke(Boolean.TRUE);
        }
        String str = this.f412g;
        if (str != null) {
            mVar = wq.p.f(str);
        } else {
            mVar = null;
        }
        if (mVar == null) {
            return bVar.invoke(Boolean.FALSE);
        }
        return mVar;
    }
}
