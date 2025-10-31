package ak;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CategoryUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1146a;

    public b(String str) {
        this.f1146a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.a(it.f21784a, this.f1146a);
    }
}
