package rt;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.HttpException;
import rt.c;

/* compiled from: CompletableFutureCallAdapterFactory.java */
/* loaded from: classes2.dex */
public final class e extends c.a {

    /* renamed from: a, reason: collision with root package name */
    public static final e f30074a = new e();

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes2.dex */
    public static final class a<R> implements rt.c<R, CompletableFuture<R>> {

        /* renamed from: a, reason: collision with root package name */
        public final Type f30075a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        /* renamed from: rt.e$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0418a implements d<R> {

            /* renamed from: a, reason: collision with root package name */
            public final CompletableFuture<R> f30076a;

            public C0418a(b bVar) {
                this.f30076a = bVar;
            }

            @Override // rt.d
            public final void a(rt.b<R> bVar, z<R> zVar) {
                boolean a10 = zVar.a();
                CompletableFuture<R> completableFuture = this.f30076a;
                if (a10) {
                    completableFuture.complete(zVar.f30224b);
                } else {
                    completableFuture.completeExceptionally(new HttpException(zVar));
                }
            }

            @Override // rt.d
            public final void b(rt.b<R> bVar, Throwable th2) {
                this.f30076a.completeExceptionally(th2);
            }
        }

        public a(Type type) {
            this.f30075a = type;
        }

        @Override // rt.c
        public final Type a() {
            return this.f30075a;
        }

        @Override // rt.c
        public final Object b(r rVar) {
            b bVar = new b(rVar);
            rVar.C(new C0418a(bVar));
            return bVar;
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a, reason: collision with root package name */
        public final rt.b<?> f30077a;

        public b(r rVar) {
            this.f30077a = rVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            if (z10) {
                this.f30077a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes2.dex */
    public static final class c<R> implements rt.c<R, CompletableFuture<z<R>>> {

        /* renamed from: a, reason: collision with root package name */
        public final Type f30078a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        /* loaded from: classes2.dex */
        public class a implements d<R> {

            /* renamed from: a, reason: collision with root package name */
            public final CompletableFuture<z<R>> f30079a;

            public a(b bVar) {
                this.f30079a = bVar;
            }

            @Override // rt.d
            public final void a(rt.b<R> bVar, z<R> zVar) {
                this.f30079a.complete(zVar);
            }

            @Override // rt.d
            public final void b(rt.b<R> bVar, Throwable th2) {
                this.f30079a.completeExceptionally(th2);
            }
        }

        public c(Type type) {
            this.f30078a = type;
        }

        @Override // rt.c
        public final Type a() {
            return this.f30078a;
        }

        @Override // rt.c
        public final Object b(r rVar) {
            b bVar = new b(rVar);
            rVar.C(new a(bVar));
            return bVar;
        }
    }

    @Override // rt.c.a
    public final rt.c a(Type type, Annotation[] annotationArr) {
        if (e0.e(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type d5 = e0.d(0, (ParameterizedType) type);
            if (e0.e(d5) != z.class) {
                return new a(d5);
            }
            if (d5 instanceof ParameterizedType) {
                return new c(e0.d(0, (ParameterizedType) d5));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
