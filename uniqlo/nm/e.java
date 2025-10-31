package nm;

import ir.o;
import kotlin.jvm.internal.Intrinsics;
import yq.k;
import yr.l;

/* compiled from: StoreDetailUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e implements yq.j, k {

    /* renamed from: a, reason: collision with root package name */
    public static final e f24520a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final e f24521b = new e();

    @Override // yq.j
    public Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return o.f17504a;
    }

    @Override // yq.k
    public boolean test(Object obj) {
        l it = (l) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((CharSequence) it.f37748b).length() > 0) {
            return true;
        }
        return false;
    }
}
