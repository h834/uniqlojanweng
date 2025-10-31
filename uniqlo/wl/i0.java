package wl;

import java.util.concurrent.TimeoutException;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final i0<T, R> f34521a = new i0<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        ((Number) obj).longValue();
        throw new TimeoutException("Cannot get location.");
    }
}
