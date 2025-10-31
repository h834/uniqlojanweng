package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import g5.l;
import h5.l0;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p5.j;
import p5.n;
import p5.t;
import p5.x;
import t5.b;

/* compiled from: DiagnosticsWorker.kt */
@Metadata
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    @NotNull
    public final d.a.c f() {
        l0 c10 = l0.c(this.f5993a);
        Intrinsics.checkNotNullExpressionValue(c10, "getInstance(applicationContext)");
        WorkDatabase workDatabase = c10.f15494c;
        Intrinsics.checkNotNullExpressionValue(workDatabase, "workManager.workDatabase");
        t u = workDatabase.u();
        n s10 = workDatabase.s();
        x v4 = workDatabase.v();
        j r10 = workDatabase.r();
        c10.f15493b.f5979c.getClass();
        ArrayList g4 = u.g(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        ArrayList n10 = u.n();
        ArrayList c11 = u.c();
        if (!g4.isEmpty()) {
            l d5 = l.d();
            String str = b.f31534a;
            d5.e(str, "Recently completed work:\n\n");
            l.d().e(str, b.a(s10, v4, r10, g4));
        }
        if (!n10.isEmpty()) {
            l d10 = l.d();
            String str2 = b.f31534a;
            d10.e(str2, "Running work:\n\n");
            l.d().e(str2, b.a(s10, v4, r10, n10));
        }
        if (!c11.isEmpty()) {
            l d11 = l.d();
            String str3 = b.f31534a;
            d11.e(str3, "Enqueued work:\n\n");
            l.d().e(str3, b.a(s10, v4, r10, c11));
        }
        d.a.c cVar = new d.a.c();
        Intrinsics.checkNotNullExpressionValue(cVar, "success()");
        return cVar;
    }
}
