package r8;

import com.fastretailing.data.product.entity.ProductStyleResultV2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class t2<StylesProductT> implements u2<StylesProductT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final y0 f29450a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.x<StylesProductT, ProductStyleResultV2> f29451b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, StylesProductT>> f29452c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, StylesProductT>> f29453d;

    public t2(@NotNull y0 remote, @NotNull w7.x<StylesProductT, ProductStyleResultV2> stylesProductMapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(stylesProductMapper, "stylesProductMapper");
        this.f29450a = remote;
        this.f29451b = stylesProductMapper;
        tr.a<Pair<String, StylesProductT>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29452c = D;
        this.f29453d = androidx.activity.b.l("create(...)");
    }

    @Override // r8.u2
    @NotNull
    public final hr.f0 a(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        r2 r2Var = new r2(productId);
        tr.b<Pair<String, StylesProductT>> bVar = this.f29453d;
        bVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(bVar, r2Var), s2.f29398a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.u2
    @NotNull
    public final hr.f0 b(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        p2 p2Var = new p2(productId);
        tr.a<Pair<String, StylesProductT>> aVar = this.f29452c;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(aVar, p2Var), q2.f29379a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.u2
    @NotNull
    public final dr.c c(@NotNull final String productId, String str, String str2, int i10, final int i11, final boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.l2

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f29269d = 20;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str3;
                t2 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (!z10) {
                    Pair pair = (Pair) this$0.f29452c.F();
                    if (pair != null) {
                        str3 = (String) pair.f21784a;
                    } else {
                        str3 = null;
                    }
                    if (Intrinsics.a(str3, productId2)) {
                        this$0.f29453d.c(this$0.f29452c.F());
                        return dr.f.f12276a;
                    }
                }
                return new dr.j(new ir.f(this$0.f29450a.f(this.f29269d, i11, productId2), new o2(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.u2
    @NotNull
    public final dr.c d(@NotNull final String productId, String str, final int i10, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.m2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str3;
                t2 this$0 = t2.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (this$0.f29452c.G()) {
                    Pair pair = (Pair) this$0.f29452c.F();
                    if (pair != null) {
                        str3 = (String) pair.f21784a;
                    } else {
                        str3 = null;
                    }
                    if (Intrinsics.a(str3, productId2)) {
                        return dr.f.f12276a;
                    }
                }
                return new dr.j(new ir.f(this$0.f29450a.f(i10, 0, productId2), new n2(this$0, productId2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }
}
