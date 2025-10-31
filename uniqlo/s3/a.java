package s3;

import d2.q;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: Atom.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f30285a;

    /* compiled from: Atom.java */
    /* renamed from: s3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0422a extends a {

        /* renamed from: b, reason: collision with root package name */
        public final long f30286b;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList f30287c;

        /* renamed from: d, reason: collision with root package name */
        public final ArrayList f30288d;

        public C0422a(int i10, long j10) {
            super(i10);
            this.f30286b = j10;
            this.f30287c = new ArrayList();
            this.f30288d = new ArrayList();
        }

        public final C0422a b(int i10) {
            ArrayList arrayList = this.f30288d;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0422a c0422a = (C0422a) arrayList.get(i11);
                if (c0422a.f30285a == i10) {
                    return c0422a;
                }
            }
            return null;
        }

        public final b c(int i10) {
            ArrayList arrayList = this.f30287c;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) arrayList.get(i11);
                if (bVar.f30285a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // s3.a
        public final String toString() {
            return a.a(this.f30285a) + " leaves: " + Arrays.toString(this.f30287c.toArray()) + " containers: " + Arrays.toString(this.f30288d.toArray());
        }
    }

    /* compiled from: Atom.java */
    /* loaded from: classes.dex */
    public static final class b extends a {

        /* renamed from: b, reason: collision with root package name */
        public final q f30289b;

        public b(int i10, q qVar) {
            super(i10);
            this.f30289b = qVar;
        }
    }

    public a(int i10) {
        this.f30285a = i10;
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return a(this.f30285a);
    }
}
