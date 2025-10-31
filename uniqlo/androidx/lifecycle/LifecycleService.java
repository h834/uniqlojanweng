package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LifecycleService.kt */
@Metadata
/* loaded from: classes.dex */
public class LifecycleService extends Service implements r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final n0 f3682a = new n0(this);

    @Override // androidx.lifecycle.r
    @NotNull
    public final k getLifecycle() {
        return this.f3682a.f3743a;
    }

    @Override // android.app.Service
    public final IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        n0 n0Var = this.f3682a;
        n0Var.getClass();
        n0Var.a(k.a.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        n0 n0Var = this.f3682a;
        n0Var.getClass();
        n0Var.a(k.a.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        n0 n0Var = this.f3682a;
        n0Var.getClass();
        n0Var.a(k.a.ON_STOP);
        n0Var.a(k.a.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i10) {
        n0 n0Var = this.f3682a;
        n0Var.getClass();
        n0Var.a(k.a.ON_START);
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
