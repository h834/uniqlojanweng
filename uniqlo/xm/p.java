package xm;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: WebViewModel.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36250a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(m mVar) {
        super(1);
        this.f36250a = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        List<String> list;
        List<String> list2;
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        m mVar = this.f36250a;
        ym.a aVar2 = mVar.Q;
        ym.a aVar3 = (ym.a) new jh.h().d(ym.a.class, it.M);
        if (aVar3 == null || (list = aVar3.a()) == null) {
            list = b0.f39229a;
        }
        aVar2.c(list);
        ym.a aVar4 = (ym.a) new jh.h().d(ym.a.class, it.P);
        if (aVar4 == null || (list2 = aVar4.b()) == null) {
            list2 = b0.f39229a;
        }
        mVar.Q.d(list2);
        return Unit.f21786a;
    }
}
