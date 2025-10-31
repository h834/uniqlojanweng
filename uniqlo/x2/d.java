package x2;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: BandwidthMeter.java */
/* loaded from: classes.dex */
public interface d {

    /* compiled from: BandwidthMeter.java */
    /* loaded from: classes.dex */
    public interface a {

        /* compiled from: BandwidthMeter.java */
        /* renamed from: x2.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0507a {

            /* renamed from: a, reason: collision with root package name */
            public final CopyOnWriteArrayList<C0508a> f35071a = new CopyOnWriteArrayList<>();

            /* compiled from: BandwidthMeter.java */
            /* renamed from: x2.d$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0508a {

                /* renamed from: a, reason: collision with root package name */
                public final Handler f35072a;

                /* renamed from: b, reason: collision with root package name */
                public final a f35073b;

                /* renamed from: c, reason: collision with root package name */
                public boolean f35074c;

                public C0508a(Handler handler, i2.a aVar) {
                    this.f35072a = handler;
                    this.f35073b = aVar;
                }
            }

            public final void a(i2.a aVar) {
                CopyOnWriteArrayList<C0508a> copyOnWriteArrayList = this.f35071a;
                Iterator<C0508a> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C0508a next = it.next();
                    if (next.f35073b == aVar) {
                        next.f35074c = true;
                        copyOnWriteArrayList.remove(next);
                    }
                }
            }
        }

        void g0(long j10, int i10, long j11);
    }

    void d(Handler handler, i2.a aVar);

    g f();

    long g();

    void h(i2.a aVar);
}
