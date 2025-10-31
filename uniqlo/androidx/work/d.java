package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import g5.f;

/* compiled from: ListenableWorker.java */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f5993a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final WorkerParameters f5994b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f5995c = -256;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5996d;

    /* compiled from: ListenableWorker.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* compiled from: ListenableWorker.java */
        /* renamed from: androidx.work.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0058a extends a {

            /* renamed from: a, reason: collision with root package name */
            public final androidx.work.c f5997a = androidx.work.c.f5990c;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && C0058a.class == obj.getClass()) {
                    return this.f5997a.equals(((C0058a) obj).f5997a);
                }
                return false;
            }

            public final int hashCode() {
                return this.f5997a.hashCode() + (C0058a.class.getName().hashCode() * 31);
            }

            @NonNull
            public final String toString() {
                return "Failure {mOutputData=" + this.f5997a + '}';
            }
        }

        /* compiled from: ListenableWorker.java */
        /* loaded from: classes.dex */
        public static final class b extends a {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && b.class == obj.getClass()) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return b.class.getName().hashCode();
            }

            @NonNull
            public final String toString() {
                return "Retry";
            }
        }

        /* compiled from: ListenableWorker.java */
        /* loaded from: classes.dex */
        public static final class c extends a {

            /* renamed from: a, reason: collision with root package name */
            public final androidx.work.c f5998a;

            public c() {
                this(androidx.work.c.f5990c);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && c.class == obj.getClass()) {
                    return this.f5998a.equals(((c) obj).f5998a);
                }
                return false;
            }

            public final int hashCode() {
                return this.f5998a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            @NonNull
            public final String toString() {
                return "Success {mOutputData=" + this.f5998a + '}';
            }

            public c(@NonNull androidx.work.c cVar) {
                this.f5998a = cVar;
            }
        }
    }

    public d(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context != null) {
            if (workerParameters != null) {
                this.f5993a = context;
                this.f5994b = workerParameters;
                return;
            }
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        throw new IllegalArgumentException("Application Context is null");
    }

    @NonNull
    public ce.e<f> a() {
        r5.c cVar = new r5.c();
        cVar.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVar;
    }

    @NonNull
    public abstract r5.c d();

    public final void e(int i10) {
        this.f5995c = i10;
        c();
    }

    public void c() {
    }
}
