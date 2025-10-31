package mk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final m f23271a = new m();

    public m() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.d(it, a0.a.k("error: ", it.getMessage()), new Object[0]);
        return Unit.f21786a;
    }
}
