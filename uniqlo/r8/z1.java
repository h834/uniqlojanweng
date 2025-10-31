package r8;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.product.entity.HomeStylingListResult;
import com.fastretailing.data.product.entity.ProductStyleBookResult;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class z1<StyleBookProductT, StyleHintProductT, StylesHomeT> implements c1<StyleBookProductT, StyleHintProductT, StylesHomeT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final y0 f29482a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.x<StyleBookProductT, ProductStyleBookResult> f29483b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<StyleHintProductT, ProductStyleHintResult> f29484c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<StylesHomeT, HomeStylingListResult> f29485d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, StyleBookProductT>> f29486e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, StyleBookProductT>> f29487f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, StyleHintProductT>> f29488g;

    @NotNull
    public final tr.b<Pair<String, StyleHintProductT>> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, Integer>> f29489i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, Integer>> f29490j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.a<String> f29491k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, StylesHomeT>> f29492l;

    public z1(@NotNull y0 remote, @NotNull w7.x<StyleBookProductT, ProductStyleBookResult> styleBookProductMapper, @NotNull w7.x<StyleHintProductT, ProductStyleHintResult> styleHintProductMapper, @NotNull w7.x<StylesHomeT, HomeStylingListResult> stylesHomeMapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(styleBookProductMapper, "styleBookProductMapper");
        Intrinsics.checkNotNullParameter(styleHintProductMapper, "styleHintProductMapper");
        Intrinsics.checkNotNullParameter(stylesHomeMapper, "stylesHomeMapper");
        this.f29482a = remote;
        this.f29483b = styleBookProductMapper;
        this.f29484c = styleHintProductMapper;
        this.f29485d = stylesHomeMapper;
        tr.a<Pair<String, StyleBookProductT>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29486e = D;
        this.f29487f = androidx.activity.b.l("create(...)");
        tr.a<Pair<String, StyleHintProductT>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f29488g = D2;
        this.h = androidx.activity.b.l("create(...)");
        tr.a<Pair<String, Integer>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f29489i = D3;
        tr.a<Pair<String, Integer>> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f29490j = D4;
        tr.a<String> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f29491k = D5;
        this.f29492l = androidx.activity.b.l("create(...)");
    }

    public static String n(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        return str + ' ' + num + ' ' + num2 + ' ' + str2 + ' ' + str3 + ' ' + str4;
    }

    @Override // r8.c1
    @NotNull
    public final dr.c a(final int i10, @NotNull final String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.i1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str;
                z1 this$0 = z1.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (this$0.f29486e.G()) {
                    Pair pair = (Pair) this$0.f29486e.F();
                    if (pair != null) {
                        str = (String) pair.f21784a;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.a(str, productId2)) {
                        return dr.f.f12276a;
                    }
                }
                return new dr.j(new ir.f(this$0.f29482a.d(i10, 0, productId2), new j1(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final hr.f0 b(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        q1 q1Var = new q1(productId);
        tr.a<Pair<String, StyleBookProductT>> aVar = this.f29486e;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(aVar, q1Var), r1.f29385a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.c1
    @NotNull
    public final dr.j c(String str, boolean z10, int i10, String str2, String str3, @NotNull String order, @NotNull CmsDataType dataType) {
        ir.h f10;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        y0 y0Var = this.f29482a;
        if (z10) {
            z0 z0Var = y0Var.f29476a;
            w7.b bVar = y0Var.f29477b;
            f10 = w7.s.f(z0Var.e(bVar.B0(), bVar.getLocale(), str, order, i10, null, str3), y0Var.f29478c);
        } else {
            z0 z0Var2 = y0Var.f29476a;
            w7.b bVar2 = y0Var.f29477b;
            f10 = w7.s.f(z0Var2.d(bVar2.B0(), bVar2.getLocale(), str, order, i10, null, str2, str3), y0Var.f29478c);
        }
        return ag.x.d(new ir.f(f10, new p1(dataType, z10, str, str3, str2, this)), "ignoreElement(...)");
    }

    @Override // r8.c1
    @NotNull
    public final dr.c d(@NotNull final String productId, @NotNull final String gender, final Integer num, final Integer num2, @NotNull final String unit, final int i10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.g1

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ String f29209f = null;

            /* renamed from: i, reason: collision with root package name */
            public final /* synthetic */ String f29210i = null;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str;
                String productId2 = productId;
                String gender2 = gender;
                Integer num3 = num;
                Integer num4 = num2;
                String str2 = this.f29209f;
                String str3 = this.f29210i;
                String unit2 = unit;
                int i11 = i10;
                z1 this$0 = z1.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                Intrinsics.checkNotNullParameter(gender2, "$gender");
                Intrinsics.checkNotNullParameter(unit2, "$unit");
                if (this$0.f29488g.G()) {
                    tr.a<Pair<String, StyleHintProductT>> aVar = this$0.f29488g;
                    Pair pair = (Pair) aVar.F();
                    String str4 = null;
                    if (pair != null) {
                        str = (String) pair.f21784a;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.a(str, productId2)) {
                        tr.a<Pair<String, Integer>> aVar2 = this$0.f29490j;
                        Pair<String, Integer> F = aVar2.F();
                        if (F != null) {
                            str4 = F.f21784a;
                        }
                        if (Intrinsics.a(str4, productId2) && Intrinsics.a(this$0.f29491k.F(), z1.n(gender2, str2, str3, unit2, num3, num4))) {
                            aVar.c(aVar.F());
                            this$0.f29489i.c(aVar2.F());
                            return dr.f.f12276a;
                        }
                    }
                }
                return new dr.j(new ir.f(y0.e(this$0.f29482a, productId2, gender2, num3, num4, str2, str3, unit2, i11, 0, 768), new m1(this$0, productId2, gender2, num3, num4, str2, str3, unit2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final hr.f0 e(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        u1 u1Var = new u1(productId);
        tr.a<Pair<String, StyleHintProductT>> aVar = this.f29488g;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(aVar, u1Var), v1.f29460a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.c1
    @NotNull
    public final hr.f0 f(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        w1 w1Var = new w1(productId);
        tr.b<Pair<String, StyleHintProductT>> bVar = this.h;
        bVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(bVar, w1Var), x1.f29473a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.c1
    @NotNull
    public final dr.c g(@NotNull final String productId, @NotNull final String gender, final Integer num, final Integer num2, final String str, final String str2, @NotNull final String unit, final int i10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.d1
            @Override // yq.l
            public final Object get() {
                String str3;
                String productId2 = productId;
                String gender2 = gender;
                Integer num3 = num;
                Integer num4 = num2;
                String str4 = str;
                String str5 = str2;
                String unit2 = unit;
                int i11 = i10;
                z1 this$0 = z1.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                Intrinsics.checkNotNullParameter(gender2, "$gender");
                Intrinsics.checkNotNullParameter(unit2, "$unit");
                Pair<String, Integer> F = this$0.f29490j.F();
                if (F != null) {
                    str3 = F.f21784a;
                } else {
                    str3 = null;
                }
                if (Intrinsics.a(str3, productId2) && Intrinsics.a(this$0.f29491k.F(), z1.n(gender2, str4, str5, unit2, num3, num4))) {
                    this$0.f29489i.c(this$0.f29490j.F());
                    return dr.f.f12276a;
                }
                return new dr.j(new ir.f(y0.e(this$0.f29482a, productId2, gender2, num3, num4, str4, str5, unit2, i11, 0, 768), new l1(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final hr.f0 h(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        lh.d dVar = new lh.d(productId);
        tr.a<Pair<String, Integer>> aVar = this.f29489i;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(aVar, dVar), y1.f29480a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.c1
    @NotNull
    public final dr.c i(@NotNull final String productId, @NotNull final String gender, final Integer num, final Integer num2, @NotNull final String colors, @NotNull final String sizes, @NotNull final String unit, final int i10, final boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(unit, "unit");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.h1

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ int f29231r = 20;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                int i11;
                z1 z1Var;
                String str;
                String productId2 = productId;
                String gender2 = gender;
                Integer num3 = num;
                Integer num4 = num2;
                String colors2 = colors;
                String sizes2 = sizes;
                String unit2 = unit;
                int i12 = this.f29231r;
                int i13 = i10;
                z1 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                Intrinsics.checkNotNullParameter(gender2, "$gender");
                Intrinsics.checkNotNullParameter(colors2, "$colors");
                Intrinsics.checkNotNullParameter(sizes2, "$sizes");
                Intrinsics.checkNotNullParameter(unit2, "$unit");
                if (!z10) {
                    Pair pair = (Pair) this$0.f29488g.F();
                    String str2 = null;
                    if (pair != null) {
                        str = (String) pair.f21784a;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.a(str, productId2)) {
                        tr.a<Pair<String, Integer>> aVar = this$0.f29490j;
                        Pair<String, Integer> F = aVar.F();
                        if (F != null) {
                            str2 = F.f21784a;
                        }
                        if (Intrinsics.a(str2, productId2)) {
                            i11 = i13;
                            z1Var = this$0;
                            if (Intrinsics.a(this$0.f29491k.F(), z1.n(gender2, colors2, sizes2, unit2, num3, num4))) {
                                Pair pair2 = (Pair) z1Var.f29488g.F();
                                if (pair2 != null) {
                                    z1Var.h.c(pair2);
                                }
                                z1Var.f29489i.c(aVar.F());
                                return dr.f.f12276a;
                            }
                            return new dr.j(new ir.f(y0.e(z1Var.f29482a, productId2, gender2, num3, num4, colors2, sizes2, unit2, i12, i11, 256), new o1(z1Var, productId2)));
                        }
                    }
                }
                i11 = i13;
                z1Var = this$0;
                return new dr.j(new ir.f(y0.e(z1Var.f29482a, productId2, gender2, num3, num4, colors2, sizes2, unit2, i12, i11, 256), new o1(z1Var, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final dr.c j(@NotNull final String productId, @NotNull final String gender, final Integer num, final Integer num2, @NotNull final String unit, final int i10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.f1

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ String f29190f = null;

            /* renamed from: i, reason: collision with root package name */
            public final /* synthetic */ String f29191i = null;

            @Override // yq.l
            public final Object get() {
                String str;
                String productId2 = productId;
                String gender2 = gender;
                Integer num3 = num;
                Integer num4 = num2;
                String str2 = this.f29190f;
                String str3 = this.f29191i;
                String unit2 = unit;
                int i11 = i10;
                z1 this$0 = z1.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                Intrinsics.checkNotNullParameter(gender2, "$gender");
                Intrinsics.checkNotNullParameter(unit2, "$unit");
                Pair<String, Integer> F = this$0.f29490j.F();
                if (F != null) {
                    str = F.f21784a;
                } else {
                    str = null;
                }
                if (Intrinsics.a(str, productId2) && Intrinsics.a(this$0.f29491k.F(), z1.n(gender2, str2, str3, unit2, num3, num4))) {
                    this$0.f29489i.c(this$0.f29490j.F());
                    return dr.f.f12276a;
                }
                return new dr.j(new ir.f(y0.e(this$0.f29482a, productId2, gender2, num3, num4, str2, str3, unit2, i11, 0, 768), new n1(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final dr.c k(final int i10, @NotNull final String productId, final boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.e1

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f29178d = 20;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str;
                z1 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (!z10) {
                    Pair pair = (Pair) this$0.f29486e.F();
                    if (pair != null) {
                        str = (String) pair.f21784a;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.a(str, productId2)) {
                        this$0.f29487f.c(this$0.f29486e.F());
                        return dr.f.f12276a;
                    }
                }
                return new dr.j(new ir.f(this$0.f29482a.d(this.f29178d, i10, productId2), new k1(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.c1
    @NotNull
    public final hr.a0 l() {
        tr.b<Pair<String, StylesHomeT>> bVar = this.f29492l;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // r8.c1
    @NotNull
    public final hr.f0 m(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        s1 s1Var = new s1(productId);
        tr.b<Pair<String, StyleBookProductT>> bVar = this.f29487f;
        bVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(bVar, s1Var), t1.f29449a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
