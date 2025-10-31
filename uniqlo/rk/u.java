package rk;

import java.util.Date;

/* compiled from: HomeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final u<T, R> f29830a = new u<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        if (((Number) obj).longValue() < new Date().getTime()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
