package nm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDetailViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<om.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f24524a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(1);
        this.f24524a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(om.b bVar) {
        om.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        j jVar = this.f24524a;
        jVar.f24530s.s(it);
        jVar.f24531t.s(false);
        jVar.u.s(false);
        return Unit.f21786a;
    }
}
