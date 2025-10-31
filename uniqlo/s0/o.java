package s0;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;

/* compiled from: RequestExecutor.java */
/* loaded from: classes.dex */
public final class o<T> implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Callable<T> f30269a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final u0.a<T> f30270b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Handler f30271c;

    /* compiled from: RequestExecutor.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u0.a f30272a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f30273b;

        public a(u0.a aVar, Object obj) {
            this.f30272a = aVar;
            this.f30273b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f30272a.accept(this.f30273b);
        }
    }

    public o(@NonNull Handler handler, @NonNull i iVar, @NonNull j jVar) {
        this.f30269a = iVar;
        this.f30270b = jVar;
        this.f30271c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T t7;
        try {
            t7 = this.f30269a.call();
        } catch (Exception unused) {
            t7 = null;
        }
        this.f30271c.post(new a(this.f30270b, t7));
    }
}
