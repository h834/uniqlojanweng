package zl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: CategoryProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final e<T> f38572a = new e<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        a.C0488a c0488a = vt.a.f33658a;
        throwable.printStackTrace();
        c0488a.a("getPlpErResponse: " + Unit.f21786a, new Object[0]);
    }
}
