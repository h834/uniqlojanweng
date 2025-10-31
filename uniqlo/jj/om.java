package jj;

import com.uniqlo.ja.catalogue.notification.FcmService;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class om implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19287a;

    public om(t9 t9Var) {
        this.f19287a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        FcmService fcmService = (FcmService) obj;
        t9 t9Var = this.f19287a;
        fcmService.f10643a = t9Var.O0.get();
        fcmService.f10644b = t9Var.Q0.get();
    }
}
