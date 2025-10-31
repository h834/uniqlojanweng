package wl;

import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class t1 extends ms.j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34790a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(i1 i1Var) {
        super(1);
        this.f34790a = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        boolean z10;
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i1 i1Var = this.f34790a;
        if (z10) {
            i1Var.f34541d4.s(true);
            i1Var.f34531b4.s(true);
            i1Var.f34536c4.s(false);
            i1Var.f34545e4.s(i1Var.J.a(R.string.text_size_recommendation_recommend_size, it));
        } else {
            i1Var.f34541d4.s(false);
            i1Var.f34526a4.s(false);
        }
        i1.G(i1Var);
        return Unit.f21786a;
    }
}
