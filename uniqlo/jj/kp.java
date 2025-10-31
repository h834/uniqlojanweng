package jj;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kp implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18950a;

    public kp(t9 t9Var) {
        this.f18950a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        PaymentCardFragment paymentCardFragment = (PaymentCardFragment) obj;
        t9 t9Var = this.f18950a;
        paymentCardFragment.g0 = t9Var.Q0.get();
        paymentCardFragment.f8289h0 = t9.d(t9Var);
    }
}
