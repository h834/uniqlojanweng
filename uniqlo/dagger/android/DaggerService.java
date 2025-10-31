package dagger.android;

import aj.t;
import android.app.Service;

/* loaded from: classes2.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public final void onCreate() {
        t.S(this);
        super.onCreate();
    }
}
