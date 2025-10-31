package v9;

import i9.q1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import l9.g;

/* compiled from: CardRegistrationFragment.kt */
/* loaded from: classes.dex */
public final class k extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f33243a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar) {
        super(1);
        this.f33243a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        e eVar = this.f33243a;
        d0 d0Var = eVar.f33216i0;
        if (d0Var != null) {
            q1 q1Var = eVar.f33217j0;
            if (q1Var != null) {
                int selectionStart = q1Var.H.getSelectionStart();
                String str = d0Var.u.f15070b;
                if (str == null) {
                    str = "";
                }
                String x10 = d0.x(str);
                int length = str.length();
                int length2 = d0Var.f33213y.length();
                IntRange intRange = new IntRange(selectionStart, selectionStart);
                if (length <= selectionStart) {
                    selectionStart = x10.length();
                } else if (length2 < length && Intrinsics.a(kotlin.text.r.N(x10, intRange), "/")) {
                    selectionStart++;
                } else if (length2 > length && Intrinsics.a(kotlin.text.r.N(x10, intRange), "/")) {
                    int i10 = selectionStart - 1;
                    x10 = d0.x(kotlin.text.r.H(str, i10, selectionStart).toString());
                    selectionStart = i10;
                }
                d0Var.f33213y = x10;
                d0Var.A.s(!g.a.e(x10));
                if (!Intrinsics.a(str, x10)) {
                    d0Var.G.c(new Pair<>(x10, Integer.valueOf(selectionStart)));
                }
                if (x10.length() == 5) {
                    d0Var.I.c(y9.g.f36739a);
                }
                d0Var.B();
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
