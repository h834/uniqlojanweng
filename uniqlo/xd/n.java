package xd;

import java.util.Comparator;

/* compiled from: ComparisonChain.java */
/* loaded from: classes2.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final a f35464a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f35465b = new b(-1);

    /* renamed from: c, reason: collision with root package name */
    public static final b f35466c = new b(1);

    /* compiled from: ComparisonChain.java */
    /* loaded from: classes2.dex */
    public class a extends n {
        public static n f(int i10) {
            if (i10 < 0) {
                return n.f35465b;
            }
            if (i10 > 0) {
                return n.f35466c;
            }
            return n.f35464a;
        }

        @Override // xd.n
        public final n a(int i10, int i11) {
            int i12;
            if (i10 < i11) {
                i12 = -1;
            } else if (i10 > i11) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            return f(i12);
        }

        @Override // xd.n
        public final <T> n b(T t7, T t10, Comparator<T> comparator) {
            return f(comparator.compare(t7, t10));
        }

        @Override // xd.n
        public final n c(boolean z10, boolean z11) {
            int i10;
            if (z10 == z11) {
                i10 = 0;
            } else if (z10) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            return f(i10);
        }

        @Override // xd.n
        public final n d(boolean z10, boolean z11) {
            int i10;
            if (z11 == z10) {
                i10 = 0;
            } else if (z11) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            return f(i10);
        }

        @Override // xd.n
        public final int e() {
            return 0;
        }
    }

    public abstract n a(int i10, int i11);

    public abstract <T> n b(T t7, T t10, Comparator<T> comparator);

    public abstract n c(boolean z10, boolean z11);

    public abstract n d(boolean z10, boolean z11);

    public abstract int e();

    /* compiled from: ComparisonChain.java */
    /* loaded from: classes2.dex */
    public static final class b extends n {

        /* renamed from: d, reason: collision with root package name */
        public final int f35467d;

        public b(int i10) {
            this.f35467d = i10;
        }

        @Override // xd.n
        public final int e() {
            return this.f35467d;
        }

        @Override // xd.n
        public final n a(int i10, int i11) {
            return this;
        }

        @Override // xd.n
        public final n c(boolean z10, boolean z11) {
            return this;
        }

        @Override // xd.n
        public final n d(boolean z10, boolean z11) {
            return this;
        }

        @Override // xd.n
        public final <T> n b(T t7, T t10, Comparator<T> comparator) {
            return this;
        }
    }
}
