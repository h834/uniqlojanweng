package dagger.android;

import aj.t;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public abstract class DaggerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null) {
            ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
            if (componentCallbacks2 instanceof kp.a) {
                t.T(this, (kp.a) componentCallbacks2);
                return;
            }
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), kp.a.class.getCanonicalName()));
        }
        throw new NullPointerException("context");
    }
}
