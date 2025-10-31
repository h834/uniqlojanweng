package re;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements fg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29631a;

    @Override // fg.b
    public final Object get() {
        switch (this.f29631a) {
            case 0:
                return Collections.emptySet();
            case 1:
                m<ScheduledExecutorService> mVar = ExecutorsRegistrar.f9877a;
                return Executors.newSingleThreadScheduledExecutor(new se.a("Firebase Scheduler", 0, null));
            case 2:
                return Executors.newSingleThreadScheduledExecutor();
            default:
                Random random = ah.h.f1005j;
                return null;
        }
    }
}
