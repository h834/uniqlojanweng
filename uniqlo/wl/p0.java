package wl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class p0 extends ms.j implements Function1<xl.m1, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final p0 f34756a = new p0();

    public p0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(xl.m1 m1Var) {
        xl.m1 store = m1Var;
        Intrinsics.checkNotNullParameter(store, "store");
        String str = store.h;
        if (str == null) {
            return "";
        }
        return str;
    }
}
