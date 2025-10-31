package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KeywordProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final p f38844a = new p();

    public p() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable error = th2;
        Intrinsics.checkNotNullParameter(error, "error");
        vt.a.f33658a.d(error, a0.a.k("This should never happen!! error: ", error.getMessage()), new Object[0]);
        return Unit.f21786a;
    }
}
