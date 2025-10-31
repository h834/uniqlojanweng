package dagger.android;

import android.app.Application;

/* loaded from: classes2.dex */
public abstract class DaggerApplication extends Application implements kp.a {
    @Override // kp.a
    public final a<Object> a() {
        synchronized (this) {
            b().f(this);
            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
        }
    }

    public abstract a<? extends DaggerApplication> b();

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        synchronized (this) {
            b().f(this);
            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
        }
    }
}
