package jj;

import com.fastretailing.uqpay.screens.registration.bankaccount.BankRegistrationActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class aa implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18104a;

    public aa(t9 t9Var) {
        this.f18104a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((BankRegistrationActivity) obj).getClass();
        return new fa(this.f18104a);
    }
}
