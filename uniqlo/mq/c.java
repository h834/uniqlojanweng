package mq;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeCreate.java */
/* loaded from: classes2.dex */
public final class c<T> extends bq.i<T> {

    /* renamed from: a, reason: collision with root package name */
    public final i2.g f23615a;

    /* compiled from: MaybeCreate.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.j<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23616a;

        public a(bq.k<? super T> kVar) {
            this.f23616a = kVar;
        }

        public final void a() {
            dq.b andSet;
            dq.b bVar = get();
            gq.b bVar2 = gq.b.DISPOSED;
            if (bVar != bVar2 && (andSet = getAndSet(bVar2)) != bVar2) {
                try {
                    this.f23616a.a();
                } finally {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            }
        }

        public final void b(Throwable th2) {
            Throwable th3;
            boolean z10;
            dq.b andSet;
            if (th2 == null) {
                th3 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            } else {
                th3 = th2;
            }
            dq.b bVar = get();
            gq.b bVar2 = gq.b.DISPOSED;
            if (bVar != bVar2 && (andSet = getAndSet(bVar2)) != bVar2) {
                try {
                    this.f23616a.onError(th3);
                    z10 = true;
                } finally {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                uq.a.b(th2);
            }
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public c(i2.g gVar) {
        this.f23615a = gVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        a aVar = new a(kVar);
        kVar.b(aVar);
        try {
            i2.g gVar = this.f23615a;
            Task task = (Task) gVar.f16815b;
            Executor executor = (Executor) gVar.f16816c;
            task.addOnSuccessListener(executor, new a1.c(aVar, 1));
            task.addOnFailureListener(executor, new a1.d(aVar, 16));
        } catch (Throwable th2) {
            a7.g.P(th2);
            aVar.b(th2);
        }
    }
}
