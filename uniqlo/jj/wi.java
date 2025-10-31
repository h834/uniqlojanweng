package jj;

import com.fastretailing.uqpay.screens.registration.bankaccount.DPayRegistrationActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wi implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20095a;

    public wi(t9 t9Var) {
        this.f20095a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((DPayRegistrationActivity) obj).getClass();
        return new yi(this.f20095a);
    }
}
