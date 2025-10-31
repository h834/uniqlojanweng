package zl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class z0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final z0<T, R> f39044a = new z0<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        am.f it = (am.f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        am.e eVar = it.f1261d;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
