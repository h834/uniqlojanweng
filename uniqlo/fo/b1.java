package fo;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class b1 extends ms.j implements Function1<Integer, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14031a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(t0 t0Var) {
        super(1);
        this.f14031a = t0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Integer num) {
        String y10 = this.f14031a.y(num.intValue());
        Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
        return y10;
    }
}
