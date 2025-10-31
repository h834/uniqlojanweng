package jj;

import com.uniqlo.ja.catalogue.view.mobile.startup.StartupActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18865a;

    public jc0(t9 t9Var) {
        this.f18865a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        StartupActivity startupActivity = (StartupActivity) obj;
        startupActivity.getClass();
        return new kc0(this.f18865a, startupActivity);
    }
}
