package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.impl.workers.DiagnosticsWorker;
import g5.l;
import g5.o;
import h5.l0;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6065a = l.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        l d5 = l.d();
        String str = f6065a;
        d5.a(str, "Requesting diagnostics");
        try {
            l0 c10 = l0.c(context);
            Intrinsics.checkNotNullParameter(DiagnosticsWorker.class, "workerClass");
            o a10 = new o.a(DiagnosticsWorker.class).a();
            c10.getClass();
            c10.a(Collections.singletonList(a10));
        } catch (IllegalStateException e10) {
            l.d().c(str, "WorkManager is not initialized", e10);
        }
    }
}
