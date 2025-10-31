package xe;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class r implements Callable<Void> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f35627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f35628b;

    public r(q qVar, long j10) {
        this.f35628b = qVar;
        this.f35627a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f35627a);
        this.f35628b.f35618k.c(bundle);
        return null;
    }
}
