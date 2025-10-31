package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<em.a, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1167a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i10) {
        super(1);
        this.f1167a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(em.a aVar) {
        boolean z10;
        em.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.f13284a == this.f1167a) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
