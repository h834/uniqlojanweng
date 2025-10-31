package qo;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class o1 extends ms.j implements Function1<List<? extends h0>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f28730a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(c0 c0Var) {
        super(1);
        this.f28730a = c0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends h0> list) {
        List<? extends h0> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        c0 c0Var = this.f28730a;
        Intrinsics.d(c0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterFlagSectionCell");
        ((j0) c0Var).A(it);
        return Unit.f21786a;
    }
}
