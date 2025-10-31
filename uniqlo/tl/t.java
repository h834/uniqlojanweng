package tl;

import an.o1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<List<? extends a>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31765a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(j jVar) {
        super(1);
        this.f31765a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends a> list) {
        List<? extends a> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        j jVar = this.f31765a;
        jVar.f31747x.c(it);
        jVar.f31748y.c(o1.f1589a);
        return Unit.f21786a;
    }
}
