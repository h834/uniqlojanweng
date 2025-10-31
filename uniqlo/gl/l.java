package gl;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14900a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar) {
        super(1);
        this.f14900a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        String valueOf;
        boolean z10;
        int intValue = num.intValue();
        if (intValue > 9) {
            valueOf = "9+";
        } else {
            valueOf = String.valueOf(intValue);
        }
        j jVar = this.f14900a;
        jVar.F.s(valueOf);
        if (intValue > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        jVar.T = z10;
        jVar.B.c(o1.f1589a);
        return Unit.f21786a;
    }
}
