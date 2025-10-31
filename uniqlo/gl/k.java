package gl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14899a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar) {
        super(1);
        this.f14899a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String memberId = str;
        Intrinsics.checkNotNullParameter(memberId, "it");
        j jVar = this.f14899a;
        jVar.D.s(memberId);
        g9.h hVar = jVar.u;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(memberId, "value");
        hVar.f14698f = memberId;
        h9.q qVar = hVar.f14693a;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        if (!kotlin.text.n.k(memberId)) {
            tr.b<String> bVar = qVar.f15714z;
            if (bVar != null) {
                bVar.c(memberId);
            } else {
                Intrinsics.k("memberIdSubject");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
