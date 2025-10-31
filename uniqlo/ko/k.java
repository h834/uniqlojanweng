package ko;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListFragment.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f21680a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar) {
        super(1);
        this.f21680a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        rk.d dVar = this.f21680a.f21608t0;
        if (dVar != null) {
            if (num2 == null) {
                num2 = -1;
            }
            dVar.t(num2.intValue());
            return Unit.f21786a;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }
}
