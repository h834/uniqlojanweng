package hq;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: Functions.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final f f16135a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final d f16136b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static final b f16137c = new b();

    /* renamed from: d, reason: collision with root package name */
    public static final c f16138d = new c();

    /* renamed from: e, reason: collision with root package name */
    public static final i f16139e = new i();

    /* renamed from: f, reason: collision with root package name */
    public static final j f16140f = new j();

    /* compiled from: Functions.java */
    /* renamed from: hq.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0220a<T1, T2, R> implements fq.c<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final a2.d f16141a;

        public C0220a(a2.d dVar) {
            this.f16141a = dVar;
        }

        @Override // fq.c, ba.g
        public final Object apply(Object obj) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length == 2) {
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                this.f16141a.getClass();
                return new ag.d((String) obj2, (gg.f) obj3);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class e<T> implements fq.d<T> {

        /* renamed from: a, reason: collision with root package name */
        public final T f16142a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(String str) {
            this.f16142a = str;
        }

        @Override // fq.d
        public final boolean test(T t7) {
            T t10 = this.f16142a;
            if (t7 != t10 && (t7 == null || !t7.equals(t10))) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class g<T, U> implements Callable<U>, fq.c<T, U> {

        /* renamed from: a, reason: collision with root package name */
        public final U f16143a;

        public g(U u) {
            this.f16143a = u;
        }

        @Override // fq.c, ba.g
        public final U apply(T t7) {
            return this.f16143a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
            return this.f16143a;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class h<T> implements fq.c<List<T>, List<T>> {

        /* renamed from: a, reason: collision with root package name */
        public final Comparator<? super T> f16144a;

        public h(w2.b bVar) {
            this.f16144a = bVar;
        }

        @Override // fq.c, ba.g
        public final Object apply(Object obj) {
            List list = (List) obj;
            Collections.sort(list, this.f16144a);
            return list;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class i implements fq.b<Throwable> {
        @Override // fq.b
        public final void accept(Throwable th2) {
            uq.a.b(new OnErrorNotImplementedException(th2));
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class j implements fq.d<Object> {
        @Override // fq.d
        public final boolean test(Object obj) {
            return true;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class b implements fq.a {
        public final String toString() {
            return "EmptyAction";
        }

        @Override // fq.a
        public final void run() {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class d implements Runnable {
        public final String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class c implements fq.b<Object> {
        public final String toString() {
            return "EmptyConsumer";
        }

        @Override // fq.b
        public final void accept(Object obj) {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class f implements fq.c<Object, Object> {
        public final String toString() {
            return "IdentityFunction";
        }

        @Override // fq.c, ba.g
        public final Object apply(Object obj) {
            return obj;
        }
    }
}
