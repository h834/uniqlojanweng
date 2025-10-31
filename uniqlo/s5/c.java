package s5;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import q5.q;
import ws.h1;
import ws.n;

/* compiled from: WorkManagerTaskExecutor.java */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final q f30465a;

    /* renamed from: b, reason: collision with root package name */
    public final h1 f30466b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f30467c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final a f30468d = new a();

    /* compiled from: WorkManagerTaskExecutor.java */
    /* loaded from: classes.dex */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            c.this.f30467c.post(runnable);
        }
    }

    public c(@NonNull ExecutorService executorService) {
        q qVar = new q(executorService);
        this.f30465a = qVar;
        this.f30466b = n.a(qVar);
    }

    @Override // s5.b
    @NonNull
    public final h1 a() {
        return this.f30466b;
    }

    @Override // s5.b
    @NonNull
    public final a b() {
        return this.f30468d;
    }

    @Override // s5.b
    @NonNull
    public final q c() {
        return this.f30465a;
    }
}
