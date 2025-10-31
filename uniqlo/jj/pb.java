package jj;

import com.fastretailing.uqpay.screens.registration.creditcard.CardRegistrationActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pb implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19341a;

    public pb(t9 t9Var) {
        this.f19341a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((CardRegistrationActivity) obj).getClass();
        return new tb(this.f19341a);
    }
}
