package ko;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import zl.k3;

/* compiled from: ProductListFragment.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function2<zl.b, Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f21685a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j jVar) {
        super(2);
        this.f21685a = jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(zl.b bVar, Integer num) {
        zl.b item = bVar;
        int intValue = num.intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        k3 k3Var = this.f21685a.f21606r0;
        if (k3Var != null) {
            Intrinsics.checkNotNullParameter(item, "item");
            k3Var.D.put(item, Integer.valueOf(intValue));
        }
        return Unit.f21786a;
    }
}
