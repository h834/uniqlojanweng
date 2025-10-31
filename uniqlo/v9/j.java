package v9;

import i9.q1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import yr.h;

/* compiled from: CardRegistrationFragment.kt */
/* loaded from: classes.dex */
public final class j extends ms.j implements Function1<Pair<? extends String, ? extends Integer>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f33242a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar) {
        super(1);
        this.f33242a = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends String, ? extends Integer> pair) {
        q1 q1Var;
        Pair<? extends String, ? extends Integer> pair2 = pair;
        e eVar = this.f33242a;
        try {
            h.a aVar = yr.h.f37737b;
            q1Var = eVar.f33217j0;
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            yr.i.a(th2);
        }
        if (q1Var != null) {
            q1Var.F.setText((CharSequence) pair2.f21784a);
            q1 q1Var2 = eVar.f33217j0;
            if (q1Var2 != null) {
                q1Var2.F.setSelection(((Number) pair2.f21785b).intValue());
                Unit unit = Unit.f21786a;
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
