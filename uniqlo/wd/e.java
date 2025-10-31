package wd;

import java.io.Serializable;

/* compiled from: Equivalence.java */
/* loaded from: classes2.dex */
public abstract class e<T> {

    /* compiled from: Equivalence.java */
    /* loaded from: classes2.dex */
    public static final class a extends e<Object> implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public static final a f34174a = new a();

        @Override // wd.e
        public final boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // wd.e
        public final int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* compiled from: Equivalence.java */
    /* loaded from: classes2.dex */
    public static final class b extends e<Object> implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public static final b f34175a = new b();

        @Override // wd.e
        public final boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // wd.e
        public final int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public abstract boolean a(T t7, T t10);

    public abstract int b(T t7);

    public final boolean c(T t7, T t10) {
        if (t7 == t10) {
            return true;
        }
        if (t7 != null && t10 != null) {
            return a(t7, t10);
        }
        return false;
    }
}
