package r6;

import java.util.ArrayDeque;

/* compiled from: ModelCache.java */
/* loaded from: classes.dex */
public final class n<A, B> {

    /* renamed from: a, reason: collision with root package name */
    public final m f29074a = new m();

    /* compiled from: ModelCache.java */
    /* loaded from: classes.dex */
    public static final class a<A> {

        /* renamed from: d, reason: collision with root package name */
        public static final ArrayDeque f29075d;

        /* renamed from: a, reason: collision with root package name */
        public int f29076a;

        /* renamed from: b, reason: collision with root package name */
        public int f29077b;

        /* renamed from: c, reason: collision with root package name */
        public A f29078c;

        static {
            char[] cArr = h7.k.f15616a;
            f29075d = new ArrayDeque(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a a(Object obj) {
            a aVar;
            ArrayDeque arrayDeque = f29075d;
            synchronized (arrayDeque) {
                aVar = (a) arrayDeque.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f29078c = obj;
            aVar.f29077b = 0;
            aVar.f29076a = 0;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f29077b != aVar.f29077b || this.f29076a != aVar.f29076a || !this.f29078c.equals(aVar.f29078c)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.f29078c.hashCode() + (((this.f29076a * 31) + this.f29077b) * 31);
        }
    }
}
