package tq;

import bq.o;
import java.io.Serializable;

/* compiled from: NotificationLite.java */
/* loaded from: classes2.dex */
public enum f {
    COMPLETE;

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final dq.b f31914a;

        public a(dq.b bVar) {
            this.f31914a = bVar;
        }

        public final String toString() {
            return "NotificationLite.Disposable[" + this.f31914a + "]";
        }
    }

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class b implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f31915a;

        public b(Throwable th2) {
            this.f31915a = th2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            Object obj2 = ((b) obj).f31915a;
            Throwable th2 = this.f31915a;
            if (th2 != obj2 && (th2 == null || !th2.equals(obj2))) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.f31915a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f31915a + "]";
        }
    }

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class c implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final qt.c f31916a;

        public c(qt.c cVar) {
            this.f31916a = cVar;
        }

        public final String toString() {
            return "NotificationLite.Subscription[" + this.f31916a + "]";
        }
    }

    public static <T> boolean accept(Object obj, qt.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.a();
            return true;
        }
        if (obj instanceof b) {
            bVar.onError(((b) obj).f31915a);
            return true;
        }
        bVar.c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, qt.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.a();
            return true;
        }
        if (obj instanceof b) {
            bVar.onError(((b) obj).f31915a);
            return true;
        }
        if (obj instanceof c) {
            bVar.d(((c) obj).f31916a);
            return false;
        }
        bVar.c(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(dq.b bVar) {
        return new a(bVar);
    }

    public static Object error(Throwable th2) {
        return new b(th2);
    }

    public static dq.b getDisposable(Object obj) {
        return ((a) obj).f31914a;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f31915a;
    }

    public static qt.c getSubscription(Object obj) {
        return ((c) obj).f31916a;
    }

    public static boolean isComplete(Object obj) {
        if (obj == COMPLETE) {
            return true;
        }
        return false;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static Object subscription(qt.c cVar) {
        return new c(cVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, o<? super T> oVar) {
        if (obj == COMPLETE) {
            oVar.a();
            return true;
        }
        if (obj instanceof b) {
            oVar.onError(((b) obj).f31915a);
            return true;
        }
        oVar.c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, o<? super T> oVar) {
        if (obj == COMPLETE) {
            oVar.a();
            return true;
        }
        if (obj instanceof b) {
            oVar.onError(((b) obj).f31915a);
            return true;
        }
        if (obj instanceof a) {
            oVar.b(((a) obj).f31914a);
            return false;
        }
        oVar.c(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t7) {
        return t7;
    }
}
