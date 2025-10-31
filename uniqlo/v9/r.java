package v9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class r<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final r<T> f33250a = new r<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(androidx.activity.b.e("RegisterCreditCard to BFF error : ", it), new Object[0]);
    }
}
