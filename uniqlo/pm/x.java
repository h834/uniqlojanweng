package pm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class x extends ms.j implements Function1<jm.c, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f27735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(s sVar) {
        super(1);
        this.f27735a = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(jm.c cVar) {
        jm.c it = cVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f27735a.I.s(it.f20432a);
        return Unit.f21786a;
    }
}
