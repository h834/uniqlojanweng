package qo;

import am.e;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class s1 extends ms.j implements Function1<Map<e.f, ? extends h1.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f28749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f28750b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(c0 c0Var, h1 h1Var) {
        super(1);
        this.f28749a = c0Var;
        this.f28750b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<e.f, ? extends h1.n> map) {
        Map<e.f, ? extends h1.n> map2 = map;
        Intrinsics.c(map2);
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry<e.f, ? extends h1.n> entry : map2.entrySet()) {
            e.f key = entry.getKey();
            h1.n value = entry.getValue();
            dm.y yVar = this.f28750b.f28687i0;
            if (yVar != null) {
                arrayList.add(new v0(key, value, yVar));
            } else {
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
        }
        c0 c0Var = this.f28749a;
        Intrinsics.d(c0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterSizeSectionCell");
        ((w0) c0Var).A(arrayList);
        return Unit.f21786a;
    }
}
