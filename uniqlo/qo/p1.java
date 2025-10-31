package qo;

import am.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class p1 extends ms.j implements Function1<e.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f28735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(c0 c0Var) {
        super(1);
        this.f28735a = c0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(e.g gVar) {
        e.g gVar2 = gVar;
        c0 c0Var = this.f28735a;
        Intrinsics.d(c0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterStoreSectionCell");
        Intrinsics.c(gVar2);
        ((x0) c0Var).B(gVar2);
        return Unit.f21786a;
    }
}
