package gl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<hl.h, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14903a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j jVar) {
        super(1);
        this.f14903a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(hl.h hVar) {
        boolean z10;
        hl.h tickerBusinessModel = hVar;
        Intrinsics.checkNotNullParameter(tickerBusinessModel, "tickerBusinessModel");
        boolean z11 = true;
        if (tickerBusinessModel.f15989b.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            String str = tickerBusinessModel.f15988a;
            if (str.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                j jVar = this.f14903a;
                jVar.I.s(tickerBusinessModel.f15989b);
                h1.o<String> oVar = jVar.J;
                oVar.s(str);
                Object a10 = lj.g.a(jVar.I);
                Intrinsics.checkNotNullParameter(oVar, "<this>");
                or.a.a(or.c.h(jVar.f14886p.h0(), null, null, new m(a10 + "-" + ((Object) oVar.f15070b), jVar), 3), jVar.f29715i);
            }
        }
        return Unit.f21786a;
    }
}
