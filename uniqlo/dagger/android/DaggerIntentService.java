package dagger.android;

import aj.t;
import android.app.IntentService;

/* loaded from: classes2.dex */
public abstract class DaggerIntentService extends IntentService {
    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        t.S(this);
        super.onCreate();
    }
}
