package pm;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreChangeSkuViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function2<a, String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f27636a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(2);
        this.f27636a = lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(a aVar, String str) {
        h1.o<String> oVar;
        a type = aVar;
        String str2 = str;
        Intrinsics.checkNotNullParameter(type, "type");
        e eVar = this.f27636a.u.get(type);
        if (eVar != null && (oVar = eVar.f27612e) != null) {
            oVar.s(str2);
            return Unit.f21786a;
        }
        return null;
    }
}
