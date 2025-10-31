package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: ByteString.java */
/* loaded from: classes.dex */
public abstract class h implements Iterable<Byte>, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final e f3133b = new e(y.f3242b);

    /* renamed from: c, reason: collision with root package name */
    public static final c f3134c;

    /* renamed from: a, reason: collision with root package name */
    public int f3135a = 0;

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            g gVar = (g) this;
            int i10 = gVar.f3105a;
            if (i10 < gVar.f3106b) {
                gVar.f3105a = i10 + 1;
                return Byte.valueOf(gVar.f3107c.j(i10));
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public static final class b implements c {
        @Override // androidx.datastore.preferences.protobuf.h.c
        public final byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public interface c {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public static abstract class d extends h {
        @Override // androidx.datastore.preferences.protobuf.h, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new g(this);
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public static class e extends d {

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f3136d;

        public e(byte[] bArr) {
            bArr.getClass();
            this.f3136d = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public byte a(int i10) {
            return this.f3136d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (obj instanceof e) {
                e eVar = (e) obj;
                int i10 = this.f3135a;
                int i11 = eVar.f3135a;
                if (i10 != 0 && i11 != 0 && i10 != i11) {
                    return false;
                }
                int size = size();
                if (size <= eVar.size()) {
                    if (0 + size <= eVar.size()) {
                        int q10 = q() + size;
                        int q11 = q();
                        int q12 = eVar.q() + 0;
                        while (q11 < q10) {
                            if (this.f3136d[q11] != eVar.f3136d[q12]) {
                                return false;
                            }
                            q11++;
                            q12++;
                        }
                        return true;
                    }
                    StringBuilder l10 = a2.p.l("Ran off end of other: 0, ", size, ", ");
                    l10.append(eVar.size());
                    throw new IllegalArgumentException(l10.toString());
                }
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            return obj.equals(this);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public byte j(int i10) {
            return this.f3136d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final boolean l() {
            int q10 = q();
            if (n1.f3191a.c(this.f3136d, q10, size() + q10) == 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final int m(int i10, int i11) {
            int q10 = q() + 0;
            Charset charset = y.f3241a;
            for (int i12 = q10; i12 < q10 + i11; i12++) {
                i10 = (i10 * 31) + this.f3136d[i12];
            }
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final String n(Charset charset) {
            return new String(this.f3136d, q(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final void p(androidx.datastore.preferences.protobuf.f fVar) {
            fVar.d0(this.f3136d, q(), size());
        }

        public int q() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int size() {
            return this.f3136d.length;
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes.dex */
    public static final class f implements c {
        @Override // androidx.datastore.preferences.protobuf.h.c
        public final byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        c bVar;
        if (androidx.datastore.preferences.protobuf.d.a()) {
            bVar = new f();
        } else {
            bVar = new b();
        }
        f3134c = bVar;
    }

    public static int h(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) < 0) {
            if (i10 >= 0) {
                if (i11 < i10) {
                    throw new IndexOutOfBoundsException(a0.a.j("Beginning index larger than ending index: ", i10, ", ", i11));
                }
                throw new IndexOutOfBoundsException(a0.a.j("End index: ", i11, " >= ", i12));
            }
            throw new IndexOutOfBoundsException(androidx.activity.b.c("Beginning index: ", i10, " < 0"));
        }
        return i13;
    }

    public static e i(byte[] bArr, int i10, int i11) {
        h(i10, i10 + i11, bArr.length);
        return new e(f3134c.a(bArr, i10, i11));
    }

    public abstract byte a(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.f3135a;
        if (i10 == 0) {
            int size = size();
            i10 = m(size, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f3135a = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new g(this);
    }

    public abstract byte j(int i10);

    public abstract boolean l();

    public abstract int m(int i10, int i11);

    public abstract String n(Charset charset);

    public abstract void p(androidx.datastore.preferences.protobuf.f fVar);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
