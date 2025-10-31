package jj;

import com.uniqlo.ja.catalogue.view.mobile.startupconsent.StartupConsentActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18998a;

    public lc0(t9 t9Var) {
        this.f18998a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        StartupConsentActivity startupConsentActivity = (StartupConsentActivity) obj;
        startupConsentActivity.getClass();
        return new pc0(this.f18998a, startupConsentActivity);
    }
}
