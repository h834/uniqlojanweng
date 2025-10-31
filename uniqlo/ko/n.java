package ko;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zl.k3;

/* compiled from: ProductListFragment.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<zl.b, Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f21687a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j jVar) {
        super(1);
        this.f21687a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(zl.b bVar) {
        zl.b item = bVar;
        Intrinsics.checkNotNullParameter(item, "it");
        k3 k3Var = this.f21687a.f21606r0;
        if (k3Var != null) {
            Intrinsics.checkNotNullParameter(item, "item");
            return (Integer) k3Var.D.get(item);
        }
        return null;
    }
}
