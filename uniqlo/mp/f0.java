package mp;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.io.BaseEncoding;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: Metadata.java */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f23476c = Logger.getLogger(f0.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public static final a f23477d = new a();

    /* renamed from: e, reason: collision with root package name */
    public static final BaseEncoding f23478e;

    /* renamed from: a, reason: collision with root package name */
    public Object[] f23479a;

    /* renamed from: b, reason: collision with root package name */
    public int f23480b;

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public static class b<T> extends d<T> {

        /* renamed from: e, reason: collision with root package name */
        public final c<T> f23481e;

        public b(String str, c cVar) {
            super(str, false, cVar);
            aj.t.p(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            aj.t.t(cVar, "marshaller");
            this.f23481e = cVar;
        }

        @Override // mp.f0.d
        public final T a(byte[] bArr) {
            return this.f23481e.b(new String(bArr, wd.d.f34168a));
        }

        @Override // mp.f0.d
        public final byte[] b(Serializable serializable) {
            String a10 = this.f23481e.a(serializable);
            aj.t.t(a10, "null marshaller.toAsciiString()");
            return a10.getBytes(wd.d.f34168a);
        }
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public interface c<T> {
        String a(Serializable serializable);

        T b(String str);
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public static abstract class d<T> {

        /* renamed from: d, reason: collision with root package name */
        public static final BitSet f23482d;

        /* renamed from: a, reason: collision with root package name */
        public final String f23483a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f23484b;

        /* renamed from: c, reason: collision with root package name */
        public final Object f23485c;

        static {
            BitSet bitSet = new BitSet(ModuleDescriptor.MODULE_VERSION);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c10 = '0'; c10 <= '9'; c10 = (char) (c10 + 1)) {
                bitSet.set(c10);
            }
            for (char c11 = 'a'; c11 <= 'z'; c11 = (char) (c11 + 1)) {
                bitSet.set(c11);
            }
            f23482d = bitSet;
        }

        public d(String str, boolean z10, Object obj) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            aj.t.t(lowerCase, "name");
            aj.t.n("token must have at least 1 tchar", !lowerCase.isEmpty());
            if (lowerCase.equals("connection")) {
                f0.f23476c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i10 = 0; i10 < lowerCase.length(); i10++) {
                char charAt = lowerCase.charAt(i10);
                if ((!z10 || charAt != ':' || i10 != 0) && !f23482d.get(charAt)) {
                    throw new IllegalArgumentException(ac.g.u("Invalid character '%s' in key name '%s'", Character.valueOf(charAt), lowerCase));
                }
            }
            this.f23483a = lowerCase;
            this.f23484b = lowerCase.getBytes(wd.d.f34168a);
            this.f23485c = obj;
        }

        public abstract T a(byte[] bArr);

        public abstract byte[] b(Serializable serializable);

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return this.f23483a.equals(((d) obj).f23483a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f23483a.hashCode();
        }

        public final String toString() {
            return a0.a.n(new StringBuilder("Key{name='"), this.f23483a, "'}");
        }
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public static final class e<T> {
        public e() {
            throw null;
        }

        public final byte[] a() {
            synchronized (this) {
                throw null;
            }
        }
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public static final class f<T> extends d<T> {

        /* renamed from: e, reason: collision with root package name */
        public final g<T> f23486e;

        public f(String str, boolean z10, g gVar) {
            super(str, z10, gVar);
            aj.t.p(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f23486e = gVar;
        }

        @Override // mp.f0.d
        public final T a(byte[] bArr) {
            return this.f23486e.b(bArr);
        }

        @Override // mp.f0.d
        public final byte[] b(Serializable serializable) {
            byte[] a10 = this.f23486e.a(serializable);
            aj.t.t(a10, "null marshaller.toAsciiString()");
            return a10;
        }
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public interface g<T> {
        byte[] a(Serializable serializable);

        T b(byte[] bArr);
    }

    static {
        BaseEncoding.c cVar = BaseEncoding.f9810a;
        Character ch2 = cVar.f9822d;
        BaseEncoding baseEncoding = cVar;
        if (ch2 != null) {
            baseEncoding = cVar.g(cVar.f9821c, null);
        }
        f23478e = baseEncoding;
    }

    public f0() {
    }

    public f0(byte[]... bArr) {
        this.f23480b = bArr.length / 2;
        this.f23479a = bArr;
    }

    public final <T> void a(d<T> dVar) {
        boolean z10;
        int i10;
        if (this.f23480b == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f23480b;
            if (i11 < i13) {
                int i14 = i11 * 2;
                if (!Arrays.equals(dVar.f23484b, (byte[]) this.f23479a[i14])) {
                    Object[] objArr = this.f23479a;
                    int i15 = i12 * 2;
                    objArr[i15] = (byte[]) objArr[i14];
                    Object obj = objArr[i14 + 1];
                    if (objArr instanceof byte[][]) {
                        if (objArr != null) {
                            i10 = objArr.length;
                        } else {
                            i10 = 0;
                        }
                        b(i10);
                    }
                    this.f23479a[i15 + 1] = obj;
                    i12++;
                }
                i11++;
            } else {
                Arrays.fill(this.f23479a, i12 * 2, i13 * 2, (Object) null);
                this.f23480b = i12;
                return;
            }
        }
    }

    public final void b(int i10) {
        boolean z10;
        Object[] objArr = new Object[i10];
        int i11 = this.f23480b;
        if (i11 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            System.arraycopy(this.f23479a, 0, objArr, 0, i11 * 2);
        }
        this.f23479a = objArr;
    }

    public final <T> T c(d<T> dVar) {
        int i10;
        int i11 = this.f23480b;
        do {
            i11--;
            if (i11 >= 0) {
                i10 = i11 * 2;
            } else {
                return null;
            }
        } while (!Arrays.equals(dVar.f23484b, (byte[]) this.f23479a[i10]));
        Object obj = this.f23479a[i10 + 1];
        if (obj instanceof byte[]) {
            return dVar.a((byte[]) obj);
        }
        e eVar = (e) obj;
        eVar.getClass();
        return dVar.a(eVar.a());
    }

    public final void d(f0 f0Var) {
        boolean z10;
        int i10;
        int i11 = f0Var.f23480b;
        boolean z11 = true;
        if (i11 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        Object[] objArr = this.f23479a;
        if (objArr != null) {
            i10 = objArr.length;
        } else {
            i10 = 0;
        }
        int i12 = this.f23480b;
        int i13 = i10 - (i12 * 2);
        if (i12 != 0) {
            z11 = false;
        }
        if (z11 || i13 < i11 * 2) {
            b((i11 * 2) + (i12 * 2));
        }
        System.arraycopy(f0Var.f23479a, 0, this.f23479a, this.f23480b * 2, f0Var.f23480b * 2);
        this.f23480b += f0Var.f23480b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r1 == r2) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(d dVar, Serializable serializable) {
        int i10;
        aj.t.t(dVar, "key");
        aj.t.t(serializable, "value");
        int i11 = this.f23480b;
        int i12 = i11 * 2;
        if (i12 != 0) {
            Object[] objArr = this.f23479a;
            if (objArr != null) {
                i10 = objArr.length;
            } else {
                i10 = 0;
            }
        }
        b(Math.max(i11 * 2 * 2, 8));
        int i13 = this.f23480b;
        this.f23479a[i13 * 2] = dVar.f23484b;
        this.f23479a[(i13 * 2) + 1] = dVar.b(serializable);
        this.f23480b++;
    }

    public final byte[] f(int i10) {
        Object obj = this.f23479a[(i10 * 2) + 1];
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return ((e) obj).a();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i10 = 0; i10 < this.f23480b; i10++) {
            if (i10 != 0) {
                sb2.append(',');
            }
            byte[] bArr = (byte[]) this.f23479a[i10 * 2];
            Charset charset = wd.d.f34168a;
            String str = new String(bArr, charset);
            sb2.append(str);
            sb2.append('=');
            if (str.endsWith("-bin")) {
                sb2.append(f23478e.c(f(i10)));
            } else {
                sb2.append(new String(f(i10), charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public class a implements c<String> {
        @Override // mp.f0.c
        public final String a(Serializable serializable) {
            return (String) serializable;
        }

        @Override // mp.f0.c
        public final String b(String str) {
            return str;
        }
    }
}
