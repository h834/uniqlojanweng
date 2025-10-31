package dagger.android;

import aj.t;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;

/* loaded from: classes2.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        ComponentCallbacks2 componentCallbacks2 = (Application) getContext().getApplicationContext();
        if (componentCallbacks2 instanceof kp.a) {
            t.T(this, (kp.a) componentCallbacks2);
            return true;
        }
        throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), kp.a.class.getCanonicalName()));
    }
}
