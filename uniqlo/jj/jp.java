package jj;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18882a;

    public jp(t9 t9Var, dv dvVar) {
        this.f18882a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((PaymentCardFragment) obj).getClass();
        return new kp(this.f18882a);
    }
}
