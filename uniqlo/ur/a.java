package ur;

import bq.p;
import java.util.concurrent.Callable;
import qq.i;
import qq.j;

/* compiled from: Schedulers.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final p f32785a;

    /* renamed from: b, reason: collision with root package name */
    public static final p f32786b;

    /* compiled from: Schedulers.java */
    /* renamed from: ur.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0461a {

        /* renamed from: a, reason: collision with root package name */
        public static final qq.a f32787a = new qq.a();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class b implements Callable<p> {
        @Override // java.util.concurrent.Callable
        public final p call() {
            return C0461a.f32787a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class c implements Callable<p> {
        @Override // java.util.concurrent.Callable
        public final p call() {
            return d.f32788a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final qq.b f32788a = new qq.b();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public static final qq.c f32789a = new qq.c();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class f implements Callable<p> {
        @Override // java.util.concurrent.Callable
        public final p call() {
            return e.f32789a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public static final i f32790a = new i();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class h implements Callable<p> {
        @Override // java.util.concurrent.Callable
        public final p call() {
            return g.f32790a;
        }
    }

    static {
        uq.a.a(new h());
        f32785a = uq.a.a(new b());
        f32786b = uq.a.a(new c());
        int i10 = j.f28862a;
        uq.a.a(new f());
    }
}
