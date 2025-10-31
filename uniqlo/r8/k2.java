package r8;

import com.fastretailing.data.product.entity.ProductStyleResultV1;
import jj.jq;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class k2<StylesProductT> implements u2<StylesProductT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final x0 f29257a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.x<StylesProductT, ProductStyleResultV1> f29258b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a8.f f29259c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, StylesProductT>> f29260d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, StylesProductT>> f29261e;

    public k2(@NotNull x0 remote, @NotNull w7.x<StylesProductT, ProductStyleResultV1> stylesProductMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(stylesProductMapper, "stylesProductMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f29257a = remote;
        this.f29258b = stylesProductMapper;
        this.f29259c = devicesDataManager;
        tr.a<Pair<String, StylesProductT>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29260d = D;
        this.f29261e = androidx.activity.b.l("create(...)");
    }

    @Override // r8.u2
    @NotNull
    public final hr.f0 a(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        i2 i2Var = new i2(productId);
        tr.b<Pair<String, StylesProductT>> bVar = this.f29261e;
        bVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(bVar, i2Var), j2.f29248a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.u2
    @NotNull
    public final hr.f0 b(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        g2 g2Var = new g2(productId);
        tr.a<Pair<String, StylesProductT>> aVar = this.f29260d;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(aVar, g2Var), h2.f29233a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.u2
    @NotNull
    public final dr.c c(@NotNull final String productId, final String str, final String str2, final int i10, final int i11, final boolean z10, final boolean z11) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.a2
            @Override // yq.l
            public final Object get() {
                boolean z12 = z10;
                String str3 = str2;
                int i12 = i10;
                int i13 = i11;
                boolean z13 = z11;
                k2 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (!z12 && this$0.f29260d.G()) {
                    this$0.f29261e.c(this$0.f29260d.F());
                    return dr.f.f12276a;
                }
                x0 x0Var = this$0.f29257a;
                String str4 = str;
                Intrinsics.c(str4);
                ir.h s12 = x0Var.b(str4, i12, i13, str3);
                ir.h s22 = this$0.f29257a.c(i12, i13, productId2);
                Intrinsics.checkNotNullParameter(s12, "s1");
                Intrinsics.checkNotNullParameter(s22, "s2");
                wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                ir.i iVar = new ir.i(m4, new e2(this$0, productId2));
                Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
                return w7.s.a(iVar, this$0.f29259c, z13, new f2(i12, i13, this$0, productId2, str4, str3, z12, z13));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }

    @Override // r8.u2
    @NotNull
    public final dr.c d(@NotNull final String productId, final String str, final int i10, final String str2, final boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.c cVar = new dr.c(new yq.l() { // from class: r8.b2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // yq.l
            public final Object get() {
                String str3;
                String str4 = str2;
                int i11 = i10;
                boolean z11 = z10;
                String str5 = str;
                k2 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String productId2 = productId;
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                if (this$0.f29260d.G()) {
                    Pair pair = (Pair) this$0.f29260d.F();
                    if (pair != null) {
                        str3 = (String) pair.f21784a;
                    } else {
                        str3 = null;
                    }
                    if (Intrinsics.a(str3, productId2)) {
                        return dr.f.f12276a;
                    }
                }
                x0 x0Var = this$0.f29257a;
                ir.h s12 = x0Var.b(productId2, i11, 0, str4);
                ir.h s22 = x0Var.c(i11, 0, productId2);
                Intrinsics.checkNotNullParameter(s12, "s1");
                Intrinsics.checkNotNullParameter(s22, "s2");
                wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                ir.i iVar = new ir.i(m4, new c2(this$0, productId2));
                Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
                return w7.s.a(iVar, this$0.f29259c, z11, new d2(i11, this$0, productId2, str5, str4, z11));
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        return cVar;
    }
}
