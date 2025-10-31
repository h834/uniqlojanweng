package com.google.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: ByteString.java */
/* loaded from: classes2.dex */
public abstract class g implements Iterable<Byte>, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final f f10379b = new f(w.f10491b);

    /* renamed from: c, reason: collision with root package name */
    public static final d f10380c;

    /* renamed from: a, reason: collision with root package name */
    public int f10381a = 0;

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            com.google.protobuf.f fVar = (com.google.protobuf.f) this;
            int i10 = fVar.f10350a;
            if (i10 < fVar.f10351b) {
                fVar.f10350a = i10 + 1;
                return Byte.valueOf(fVar.f10352c.j(i10));
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static final class b implements d {
        @Override // com.google.protobuf.g.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static final class c extends f {

        /* renamed from: e, reason: collision with root package name */
        public final int f10382e;

        /* renamed from: f, reason: collision with root package name */
        public final int f10383f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            g.h(i10, i10 + i11, bArr.length);
            this.f10382e = i10;
            this.f10383f = i11;
        }

        @Override // com.google.protobuf.g.f, com.google.protobuf.g
        public final byte a(int i10) {
            int i11 = this.f10383f;
            if (((i11 - (i10 + 1)) | i10) < 0) {
                if (i10 < 0) {
                    throw new ArrayIndexOutOfBoundsException(ag.x.f("Index < 0: ", i10));
                }
                throw new ArrayIndexOutOfBoundsException(a0.a.j("Index > length: ", i10, ", ", i11));
            }
            return this.f10384d[this.f10382e + i10];
        }

        @Override // com.google.protobuf.g.f, com.google.protobuf.g
        public final byte j(int i10) {
            return this.f10384d[this.f10382e + i10];
        }

        @Override // com.google.protobuf.g.f
        public final int r() {
            return this.f10382e;
        }

        @Override // com.google.protobuf.g.f, com.google.protobuf.g
        public final int size() {
            return this.f10383f;
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public interface d {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static abstract class e extends g {
        @Override // com.google.protobuf.g, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new com.google.protobuf.f(this);
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static class f extends e {

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f10384d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f10384d = bArr;
        }

        @Override // com.google.protobuf.g
        public byte a(int i10) {
            return this.f10384d[i10];
        }

        @Override // com.google.protobuf.g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof g) || size() != ((g) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (obj instanceof f) {
                f fVar = (f) obj;
                int i10 = this.f10381a;
                int i11 = fVar.f10381a;
                if (i10 != 0 && i11 != 0 && i10 != i11) {
                    return false;
                }
                int size = size();
                if (size <= fVar.size()) {
                    if (0 + size <= fVar.size()) {
                        int r10 = r() + size;
                        int r11 = r();
                        int r12 = fVar.r() + 0;
                        while (r11 < r10) {
                            if (this.f10384d[r11] != fVar.f10384d[r12]) {
                                return false;
                            }
                            r11++;
                            r12++;
                        }
                        return true;
                    }
                    StringBuilder l10 = a2.p.l("Ran off end of other: 0, ", size, ", ");
                    l10.append(fVar.size());
                    throw new IllegalArgumentException(l10.toString());
                }
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            return obj.equals(this);
        }

        @Override // com.google.protobuf.g
        public byte j(int i10) {
            return this.f10384d[i10];
        }

        @Override // com.google.protobuf.g
        public final boolean l() {
            int r10 = r();
            if (m1.f10444a.c(this.f10384d, r10, size() + r10) == 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.g
        public final int m(int i10, int i11) {
            int r10 = r() + 0;
            Charset charset = w.f10490a;
            for (int i12 = r10; i12 < r10 + i11; i12++) {
                i10 = (i10 * 31) + this.f10384d[i12];
            }
            return i10;
        }

        @Override // com.google.protobuf.g
        public final f n(int i10) {
            int h = g.h(0, i10, size());
            if (h == 0) {
                return g.f10379b;
            }
            return new c(this.f10384d, r() + 0, h);
        }

        @Override // com.google.protobuf.g
        public final String p(Charset charset) {
            return new String(this.f10384d, r(), size(), charset);
        }

        @Override // com.google.protobuf.g
        public final void q(androidx.datastore.preferences.protobuf.f fVar) {
            fVar.d0(this.f10384d, r(), size());
        }

        public int r() {
            return 0;
        }

        @Override // com.google.protobuf.g
        public int size() {
            return this.f10384d.length;
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.g$g, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0131g implements d {
        @Override // com.google.protobuf.g.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        d bVar;
        if (com.google.protobuf.d.a()) {
            bVar = new C0131g();
        } else {
            bVar = new b();
        }
        f10380c = bVar;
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

    public static f i(byte[] bArr, int i10, int i11) {
        h(i10, i10 + i11, bArr.length);
        return new f(f10380c.a(bArr, i10, i11));
    }

    public abstract byte a(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.f10381a;
        if (i10 == 0) {
            int size = size();
            i10 = m(size, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f10381a = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new com.google.protobuf.f(this);
    }

    public abstract byte j(int i10);

    public abstract boolean l();

    public abstract int m(int i10, int i11);

    public abstract f n(int i10);

    public abstract String p(Charset charset);

    public abstract void q(androidx.datastore.preferences.protobuf.f fVar);

    public abstract int size();

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(size());
        if (size() <= 50) {
            str = ac.g.n(this);
        } else {
            str = ac.g.n(n(47)) + "...";
        }
        objArr[2] = str;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
