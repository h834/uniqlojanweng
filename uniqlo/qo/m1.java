package qo;

import am.e;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class m1 extends ms.j implements Function1<Map<e.d, ? extends h1.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f28720a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(c0 c0Var) {
        super(1);
        this.f28720a = c0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<e.d, ? extends h1.n> map) {
        c0 c0Var = this.f28720a;
        Intrinsics.d(c0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterPriceSectionCell");
        t0 t0Var = (t0) c0Var;
        List<e.d> items = zr.z.M(map.keySet());
        Intrinsics.checkNotNullParameter(items, "items");
        t0Var.f28753j = items;
        t0Var.B();
        return Unit.f21786a;
    }
}
