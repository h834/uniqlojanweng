package jj;

import com.uniqlo.ja.catalogue.view.mobile.forceupdate.ForceUpdateActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pm implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19364a;

    public pm(t9 t9Var) {
        this.f19364a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ForceUpdateActivity forceUpdateActivity = (ForceUpdateActivity) obj;
        forceUpdateActivity.getClass();
        return new rm(this.f19364a, forceUpdateActivity);
    }
}
