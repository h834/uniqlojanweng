package v9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class p<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final p<T> f33248a = new p<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(androidx.activity.b.e("getAccessTokenStream  error : ", it), new Object[0]);
    }
}
