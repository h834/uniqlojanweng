package cq;

import android.os.Handler;
import android.os.Looper;
import tq.e;

/* compiled from: AndroidSchedulers.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f11238a;

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: cq.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0150a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f11239a = new b(new Handler(Looper.getMainLooper()));
    }

    static {
        try {
            b bVar = C0150a.f11239a;
            if (bVar != null) {
                f11238a = bVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw e.c(th2);
        }
    }
}
