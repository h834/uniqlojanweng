package um;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f32741a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(z zVar) {
        super(1);
        this.f32741a = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        d9.h mVar;
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        tr.b<d9.h> bVar = this.f32741a.A;
        if (!it.booleanValue()) {
            mVar = new d9.l();
        } else {
            mVar = new d9.m();
        }
        bVar.c(mVar);
        return Unit.f21786a;
    }
}
