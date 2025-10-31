package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocomoDataManager.kt */
/* loaded from: classes.dex */
public final class a<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final a<T> f15631a = new a<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.g(androidx.activity.b.e("DocomoDataManager::ERROR :: requestOpenId :", it), new Object[0]);
    }
}
