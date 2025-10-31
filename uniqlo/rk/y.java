package rk;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class y extends ms.j implements Function1<Pair<? extends List<? extends String>, ? extends sk.w>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29887a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(u0 u0Var) {
        super(1);
        this.f29887a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends List<? extends String>, ? extends sk.w> pair) {
        Pair<? extends List<? extends String>, ? extends sk.w> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        List<sk.t> list = ((sk.w) it.f21785b).f31116c;
        if (list == null) {
            list = zr.b0.f39229a;
        }
        u0 u0Var = this.f29887a;
        u0Var.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        u0Var.g0 = list;
        B b9 = it.f21785b;
        sk.w wVar = (sk.w) b9;
        if (!wVar.f31115b.isEmpty()) {
            u0Var.f29839k0.c(wVar.f31115b);
        }
        u0Var.f29835f0.c(b9);
        return Unit.f21786a;
    }
}
