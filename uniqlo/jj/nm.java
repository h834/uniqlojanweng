package jj;

import com.uniqlo.ja.catalogue.notification.FcmService;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nm implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19210a;

    public nm(t9 t9Var) {
        this.f19210a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((FcmService) obj).getClass();
        return new om(this.f19210a);
    }
}
