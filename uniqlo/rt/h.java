package rt;

import h2.u0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.Request;
import rt.c;

/* compiled from: DefaultCallAdapterFactory.java */
/* loaded from: classes2.dex */
public final class h extends c.a {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f30089a;

    /* compiled from: DefaultCallAdapterFactory.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Executor f30090a;

        /* renamed from: b, reason: collision with root package name */
        public final b<T> f30091b;

        /* compiled from: DefaultCallAdapterFactory.java */
        /* renamed from: rt.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0419a implements d<T> {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f30092a;

            public C0419a(d dVar) {
                this.f30092a = dVar;
            }

            @Override // rt.d
            public final void a(b<T> bVar, z<T> zVar) {
                a.this.f30090a.execute(new u0(7, this, this.f30092a, zVar));
            }

            @Override // rt.d
            public final void b(b<T> bVar, Throwable th2) {
                a.this.f30090a.execute(new m2.b(4, this, this.f30092a, th2));
            }
        }

        public a(Executor executor, b<T> bVar) {
            this.f30090a = executor;
            this.f30091b = bVar;
        }

        @Override // rt.b
        public final void C(d<T> dVar) {
            this.f30091b.C(new C0419a(dVar));
        }

        @Override // rt.b
        public final Request a() {
            return this.f30091b.a();
        }

        @Override // rt.b
        public final void cancel() {
            this.f30091b.cancel();
        }

        @Override // rt.b
        public final z<T> execute() {
            return this.f30091b.execute();
        }

        @Override // rt.b
        public final boolean h() {
            return this.f30091b.h();
        }

        @Override // rt.b
        public final b<T> clone() {
            return new a(this.f30090a, this.f30091b.clone());
        }
    }

    public h(Executor executor) {
        this.f30089a = executor;
    }

    @Override // rt.c.a
    public final c a(Type type, Annotation[] annotationArr) {
        Executor executor = null;
        if (e0.e(type) != b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type d5 = e0.d(0, (ParameterizedType) type);
            if (!e0.h(annotationArr, c0.class)) {
                executor = this.f30089a;
            }
            return new g(d5, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
