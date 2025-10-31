package jj;

import com.fastretailing.uqpay.service.NotificationRegistrationService;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18467a;

    public e60(t9 t9Var) {
        this.f18467a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((NotificationRegistrationService) obj).getClass();
        return new f60(this.f18467a);
    }
}
