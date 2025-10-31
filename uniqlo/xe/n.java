package xe;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class n implements Callable<Task<Void>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f35601a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f35602b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f35603c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ff.h f35604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f35605e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f35606f;

    public n(q qVar, long j10, Throwable th2, Thread thread, ff.h hVar) {
        this.f35606f = qVar;
        this.f35601a = j10;
        this.f35602b = th2;
        this.f35603c = thread;
        this.f35604d = hVar;
    }

    @Override // java.util.concurrent.Callable
    public final Task<Void> call() {
        df.d dVar;
        String str;
        long j10 = this.f35601a;
        long j11 = j10 / 1000;
        q qVar = this.f35606f;
        String e10 = qVar.e();
        if (e10 == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        qVar.f35611c.b();
        Throwable th2 = this.f35602b;
        Thread thread = this.f35603c;
        i0 i0Var = qVar.f35620m;
        i0Var.getClass();
        String concat = "Persisting fatal event for session ".concat(e10);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        i0Var.e(th2, thread, e10, "crash", j11, true);
        try {
            dVar = qVar.f35615g;
            str = ".ae" + j10;
            dVar.getClass();
        } catch (IOException e11) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e11);
        }
        if (!new File(dVar.f11951c, str).createNewFile()) {
            throw new IOException("Create new file failed.");
        }
        ff.h hVar = this.f35604d;
        qVar.b(false, hVar, false);
        qVar.c(new f().f35569a, Boolean.valueOf(this.f35605e));
        if (!qVar.f35610b.b()) {
            return Tasks.forResult(null);
        }
        return ((ff.f) hVar).f13822i.get().getTask().onSuccessTask(qVar.f35613e.f37513a, new m(this, e10));
    }
}
