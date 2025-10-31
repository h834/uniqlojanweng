package zm;

import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final n<T, R> f39109a = new n<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        e.a it = (e.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == e.a.Green) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
