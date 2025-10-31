package xd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: Iterators.java */
/* loaded from: classes2.dex */
public final class b0 {

    /* compiled from: Iterators.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends xd.a<T> {

        /* renamed from: e, reason: collision with root package name */
        public static final a f35339e = new a(new Object[0]);

        /* renamed from: c, reason: collision with root package name */
        public final T[] f35340c;

        /* renamed from: d, reason: collision with root package name */
        public final int f35341d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object[] objArr) {
            super(0, 0);
            this.f35340c = objArr;
            this.f35341d = 0;
        }

        @Override // xd.a
        public final T b(int i10) {
            return this.f35340c[this.f35341d + i10];
        }
    }

    /* compiled from: Iterators.java */
    /* loaded from: classes2.dex */
    public enum b implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            aj.t.D("no calls to next() since the last call to remove()", false);
        }
    }

    public static Object a(Iterator it, String str) {
        if (it.hasNext()) {
            return it.next();
        }
        return str;
    }
}
