package jj;

import com.fastretailing.uqpay.service.NotificationRegistrationService;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f60 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18538a;

    public f60(t9 t9Var) {
        this.f18538a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ((NotificationRegistrationService) obj).f8324a = this.f18538a.Q0.get();
    }
}
