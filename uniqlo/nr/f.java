package nr;

import java.io.Serializable;
import java.util.Objects;
import wq.n;

/* compiled from: NotificationLite.java */
/* loaded from: classes2.dex */
public enum f {
    COMPLETE;

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final xq.b f25513a;

        public a(xq.b bVar) {
            this.f25513a = bVar;
        }

        public final String toString() {
            return "NotificationLite.Disposable[" + this.f25513a + "]";
        }
    }

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class b implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f25514a;

        public b(Throwable th2) {
            this.f25514a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f25514a, ((b) obj).f25514a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f25514a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f25514a + "]";
        }
    }

    /* compiled from: NotificationLite.java */
    /* loaded from: classes2.dex */
    public static final class c implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final qt.c f25515a;

        public c(qt.c cVar) {
            this.f25515a = cVar;
        }

        public final String toString() {
            return "NotificationLite.Subscription[" + this.f25515a + "]";
        }
    }

    public static <T> boolean accept(Object obj, qt.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.a();
            return true;
        }
        if (obj instanceof b) {
            bVar.onError(((b) obj).f25514a);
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
            bVar.onError(((b) obj).f25514a);
            return true;
        }
        if (obj instanceof c) {
            bVar.d(((c) obj).f25515a);
            return false;
        }
        bVar.c(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(xq.b bVar) {
        return new a(bVar);
    }

    public static Object error(Throwable th2) {
        return new b(th2);
    }

    public static xq.b getDisposable(Object obj) {
        return ((a) obj).f25513a;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f25514a;
    }

    public static qt.c getSubscription(Object obj) {
        return ((c) obj).f25515a;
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

    public static <T> boolean accept(Object obj, n<? super T> nVar) {
        if (obj == COMPLETE) {
            nVar.a();
            return true;
        }
        if (obj instanceof b) {
            nVar.onError(((b) obj).f25514a);
            return true;
        }
        nVar.c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, n<? super T> nVar) {
        if (obj == COMPLETE) {
            nVar.a();
            return true;
        }
        if (obj instanceof b) {
            nVar.onError(((b) obj).f25514a);
            return true;
        }
        if (obj instanceof a) {
            nVar.b(((a) obj).f25513a);
            return false;
        }
        nVar.c(obj);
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
