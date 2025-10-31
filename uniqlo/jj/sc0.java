package jj;

import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19622a;

    public sc0(t9 t9Var) {
        this.f19622a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        StoreActivity storeActivity = (StoreActivity) obj;
        storeActivity.getClass();
        return new qd0(this.f19622a, storeActivity);
    }
}
