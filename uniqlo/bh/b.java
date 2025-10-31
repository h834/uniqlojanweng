package bh;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: ConfigCacheClient.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f6776d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final k4.c f6777e = new k4.c(3);

    /* renamed from: a, reason: collision with root package name */
    public final Executor f6778a;

    /* renamed from: b, reason: collision with root package name */
    public final g f6779b;

    /* renamed from: c, reason: collision with root package name */
    public Task<c> f6780c = null;

    /* compiled from: ConfigCacheClient.java */
    /* loaded from: classes2.dex */
    public static class a<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {

        /* renamed from: a, reason: collision with root package name */
        public final CountDownLatch f6781a = new CountDownLatch(1);

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public final void onCanceled() {
            this.f6781a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(@NonNull Exception exc) {
            this.f6781a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public final void onSuccess(TResult tresult) {
            this.f6781a.countDown();
        }
    }

    public b(ScheduledExecutorService scheduledExecutorService, g gVar) {
        this.f6778a = scheduledExecutorService;
        this.f6779b = gVar;
    }

    public static Object a(Task task, TimeUnit timeUnit) {
        a aVar = new a();
        Executor executor = f6777e;
        task.addOnSuccessListener(executor, aVar);
        task.addOnFailureListener(executor, aVar);
        task.addOnCanceledListener(executor, aVar);
        if (aVar.f6781a.await(5L, timeUnit)) {
            if (task.isSuccessful()) {
                return task.getResult();
            }
            throw new ExecutionException(task.getException());
        }
        throw new TimeoutException("Task await timed out.");
    }

    public final synchronized Task<c> b() {
        Task<c> task = this.f6780c;
        if (task == null || (task.isComplete() && !this.f6780c.isSuccessful())) {
            Executor executor = this.f6778a;
            g gVar = this.f6779b;
            Objects.requireNonNull(gVar);
            this.f6780c = Tasks.call(executor, new a8.g(gVar, 4));
        }
        return this.f6780c;
    }

    public final c c() {
        synchronized (this) {
            Task<c> task = this.f6780c;
            if (task != null && task.isSuccessful()) {
                return this.f6780c.getResult();
            }
            try {
                return (c) a(b(), TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e10);
                return null;
            }
        }
    }

    public final Task<c> d(c cVar) {
        g9.c cVar2 = new g9.c(2, this, cVar);
        Executor executor = this.f6778a;
        return Tasks.call(executor, cVar2).onSuccessTask(executor, new w2.f(this, cVar));
    }
}
