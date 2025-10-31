package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19177a;

    public n5(t9 t9Var) {
        this.f19177a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        AccountRegistrationActivity accountRegistrationActivity = (AccountRegistrationActivity) obj;
        accountRegistrationActivity.getClass();
        return new s8(this.f19177a, accountRegistrationActivity);
    }
}
