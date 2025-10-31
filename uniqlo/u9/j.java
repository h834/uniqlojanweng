package u9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class j<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final j<T> f32414a = new j<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.b(androidx.activity.b.e("RegisterBankAccount to BFF error : ", it), new Object[0]);
    }
}
