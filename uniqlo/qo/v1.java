package qo;

import am.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class v1 extends ms.j implements Function1<List<? extends e.h>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f28771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f28772b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(c0 c0Var, h1 h1Var) {
        super(1);
        this.f28771a = c0Var;
        this.f28772b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends e.h> list) {
        List<? extends e.h> list2 = list;
        c0 c0Var = this.f28771a;
        Intrinsics.d(c0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterTaxonomySectionCell");
        g1 g1Var = (g1) c0Var;
        Intrinsics.c(list2);
        dm.y yVar = this.f28772b.f28687i0;
        Integer num = null;
        if (yVar != null) {
            e.h hVar = yVar.f12111f0;
            if (hVar != null) {
                num = Integer.valueOf(hVar.f1256a);
            }
            g1Var.C(num, list2);
            return Unit.f21786a;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
