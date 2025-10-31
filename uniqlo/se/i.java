package se;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements fg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30747a;

    public /* synthetic */ i(int i10) {
        this.f30747a = i10;
    }

    @Override // fg.b
    public final Object get() {
        wg.c lambda$new$1;
        switch (this.f30747a) {
            case 0:
                re.m<ScheduledExecutorService> mVar = ExecutorsRegistrar.f9877a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                detectNetwork.detectResourceMismatches();
                detectNetwork.detectUnbufferedIo();
                return new g(Executors.newFixedThreadPool(4, new a("Firebase Background", 10, detectNetwork.penaltyLog().build())), ExecutorsRegistrar.f9880d.get());
            default:
                lambda$new$1 = GaugeManager.lambda$new$1();
                return lambda$new$1;
        }
    }
}
