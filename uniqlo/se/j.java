package se;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements fg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30748a;

    @Override // fg.b
    public final Object get() {
        switch (this.f30748a) {
            case 0:
                re.m<ScheduledExecutorService> mVar = ExecutorsRegistrar.f9877a;
                return new g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), ExecutorsRegistrar.f9880d.get());
            default:
                c0 c0Var = FirebaseMessaging.f9928l;
                return null;
        }
    }
}
