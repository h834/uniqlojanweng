package yb;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.zzdg;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class b2<V> extends FutureTask<V> implements Comparable<b2<V>> {

    /* renamed from: a, reason: collision with root package name */
    public final long f36843a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f36844b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36845c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f36846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(a2 a2Var, Runnable runnable, boolean z10, String str) {
        super(zzdg.zza().zza(runnable), null);
        this.f36846d = a2Var;
        long andIncrement = a2.f36757t.getAndIncrement();
        this.f36843a = andIncrement;
        this.f36845c = str;
        this.f36844b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            a2Var.zzj().f37404i.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull Object obj) {
        b2 b2Var = (b2) obj;
        boolean z10 = b2Var.f36844b;
        boolean z11 = this.f36844b;
        if (z11 != z10) {
            if (!z11) {
                return 1;
            }
            return -1;
        }
        long j10 = this.f36843a;
        long j11 = b2Var.f36843a;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        w0 zzj = this.f36846d.zzj();
        zzj.f37405p.b("Two tasks share the same index. index", Long.valueOf(j10));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        w0 zzj = this.f36846d.zzj();
        zzj.f37404i.b(this.f36845c, th2);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(a2 a2Var, Callable callable, boolean z10) {
        super(zzdg.zza().zza(callable));
        this.f36846d = a2Var;
        long andIncrement = a2.f36757t.getAndIncrement();
        this.f36843a = andIncrement;
        this.f36845c = "Task exception on worker thread";
        this.f36844b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            a2Var.zzj().f37404i.a("Tasks index overflow");
        }
    }
}
