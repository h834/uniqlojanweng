package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import g5.l;
import kotlin.jvm.internal.Intrinsics;
import n5.e;
import n5.f;
import org.jetbrains.annotations.NotNull;
import s5.b;

/* compiled from: BroadcastReceiverConstraintTracker.kt */
/* loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker<T> extends f<T> {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final BroadcastReceiverConstraintTracker$broadcastReceiver$1 f6063f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1] */
    public BroadcastReceiverConstraintTracker(@NotNull Context context, @NotNull b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f6063f = new BroadcastReceiver(this) { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BroadcastReceiverConstraintTracker<T> f6064a;

            {
                this.f6064a = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(@NotNull Context context2, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.f6064a.f(intent);
            }
        };
    }

    @Override // n5.f
    public final void c() {
        l.d().a(e.f24085a, getClass().getSimpleName().concat(": registering receiver"));
        this.f24087b.registerReceiver(this.f6063f, e());
    }

    @Override // n5.f
    public final void d() {
        l.d().a(e.f24085a, getClass().getSimpleName().concat(": unregistering receiver"));
        this.f24087b.unregisterReceiver(this.f6063f);
    }

    @NotNull
    public abstract IntentFilter e();

    public abstract void f(@NotNull Intent intent);
}
