package mp;

import com.facebook.stetho.dumpapp.Framer;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import mp.f0;
import wd.h;

/* compiled from: Status.java */
/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final List<l0> f23499d;

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f23500e;

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f23501f;

    /* renamed from: g, reason: collision with root package name */
    public static final l0 f23502g;
    public static final l0 h;

    /* renamed from: i, reason: collision with root package name */
    public static final l0 f23503i;

    /* renamed from: j, reason: collision with root package name */
    public static final l0 f23504j;

    /* renamed from: k, reason: collision with root package name */
    public static final l0 f23505k;

    /* renamed from: l, reason: collision with root package name */
    public static final l0 f23506l;

    /* renamed from: m, reason: collision with root package name */
    public static final l0 f23507m;

    /* renamed from: n, reason: collision with root package name */
    public static final l0 f23508n;

    /* renamed from: o, reason: collision with root package name */
    public static final f0.f f23509o;

    /* renamed from: p, reason: collision with root package name */
    public static final f0.f f23510p;

    /* renamed from: a, reason: collision with root package name */
    public final a f23511a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23512b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f23513c;

    /* compiled from: Status.java */
    /* loaded from: classes2.dex */
    public enum a {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final int value;
        private final byte[] valueAscii;

        a(int i10) {
            this.value = i10;
            this.valueAscii = Integer.toString(i10).getBytes(wd.d.f34168a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] valueAscii() {
            return this.valueAscii;
        }

        public l0 toStatus() {
            return l0.f23499d.get(this.value);
        }

        public int value() {
            return this.value;
        }
    }

    /* compiled from: Status.java */
    /* loaded from: classes2.dex */
    public static final class b implements f0.g<l0> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.f0.g
        public final byte[] a(Serializable serializable) {
            return ((l0) serializable).f23511a.valueAscii();
        }

        @Override // mp.f0.g
        public final l0 b(byte[] bArr) {
            int i10;
            byte b9;
            char c10 = 0;
            if (bArr.length == 1 && bArr[0] == 48) {
                return l0.f23500e;
            }
            int length = bArr.length;
            if (length != 1) {
                if (length == 2 && (b9 = bArr[0]) >= 48 && b9 <= 57) {
                    i10 = 0 + ((b9 - 48) * 10);
                    c10 = 1;
                }
                return l0.f23502g.h("Unknown code ".concat(new String(bArr, wd.d.f34168a)));
            }
            i10 = 0;
            byte b10 = bArr[c10];
            if (b10 >= 48 && b10 <= 57) {
                int i11 = (b10 - 48) + i10;
                List<l0> list = l0.f23499d;
                if (i11 < list.size()) {
                    return list.get(i11);
                }
            }
            return l0.f23502g.h("Unknown code ".concat(new String(bArr, wd.d.f34168a)));
        }
    }

    /* compiled from: Status.java */
    /* loaded from: classes2.dex */
    public static final class c implements f0.g<String> {

        /* renamed from: a, reason: collision with root package name */
        public static final byte[] f23514a = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        @Override // mp.f0.g
        public final byte[] a(Serializable serializable) {
            boolean z10;
            boolean z11;
            byte[] bytes = ((String) serializable).getBytes(wd.d.f34170c);
            int i10 = 0;
            while (i10 < bytes.length) {
                byte b9 = bytes[i10];
                if (b9 >= 32 && b9 < 126 && b9 != 37) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    byte[] bArr = new byte[((bytes.length - i10) * 3) + i10];
                    if (i10 != 0) {
                        System.arraycopy(bytes, 0, bArr, 0, i10);
                    }
                    int i11 = i10;
                    while (i10 < bytes.length) {
                        byte b10 = bytes[i10];
                        if (b10 >= 32 && b10 < 126 && b10 != 37) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            bArr[i11] = 37;
                            byte[] bArr2 = f23514a;
                            bArr[i11 + 1] = bArr2[(b10 >> 4) & 15];
                            bArr[i11 + 2] = bArr2[b10 & 15];
                            i11 += 3;
                        } else {
                            bArr[i11] = b10;
                            i11++;
                        }
                        i10++;
                    }
                    return Arrays.copyOf(bArr, i11);
                }
                i10++;
            }
            return bytes;
        }

        @Override // mp.f0.g
        public final String b(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b9 = bArr[i10];
                if (b9 < 32 || b9 >= 126 || (b9 == 37 && i10 + 2 < bArr.length)) {
                    ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                    int i11 = 0;
                    while (i11 < bArr.length) {
                        if (bArr[i11] == 37 && i11 + 2 < bArr.length) {
                            try {
                                allocate.put((byte) Integer.parseInt(new String(bArr, i11 + 1, 2, wd.d.f34168a), 16));
                                i11 += 3;
                            } catch (NumberFormatException unused) {
                            }
                        }
                        allocate.put(bArr[i11]);
                        i11++;
                    }
                    return new String(allocate.array(), 0, allocate.position(), wd.d.f34170c);
                }
            }
            return new String(bArr, 0);
        }
    }

    static {
        TreeMap treeMap = new TreeMap();
        for (a aVar : a.values()) {
            l0 l0Var = (l0) treeMap.put(Integer.valueOf(aVar.value()), new l0(aVar, null, null));
            if (l0Var != null) {
                throw new IllegalStateException("Code value duplication between " + l0Var.f23511a.name() + " & " + aVar.name());
            }
        }
        f23499d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f23500e = a.OK.toStatus();
        f23501f = a.CANCELLED.toStatus();
        f23502g = a.UNKNOWN.toStatus();
        a.INVALID_ARGUMENT.toStatus();
        h = a.DEADLINE_EXCEEDED.toStatus();
        a.NOT_FOUND.toStatus();
        a.ALREADY_EXISTS.toStatus();
        f23503i = a.PERMISSION_DENIED.toStatus();
        f23504j = a.UNAUTHENTICATED.toStatus();
        f23505k = a.RESOURCE_EXHAUSTED.toStatus();
        f23506l = a.FAILED_PRECONDITION.toStatus();
        a.ABORTED.toStatus();
        a.OUT_OF_RANGE.toStatus();
        a.UNIMPLEMENTED.toStatus();
        f23507m = a.INTERNAL.toStatus();
        f23508n = a.UNAVAILABLE.toStatus();
        a.DATA_LOSS.toStatus();
        f23509o = new f0.f("grpc-status", false, new b());
        f23510p = new f0.f("grpc-message", false, new c());
    }

    public l0(a aVar, String str, Throwable th2) {
        aj.t.t(aVar, "code");
        this.f23511a = aVar;
        this.f23512b = str;
        this.f23513c = th2;
    }

    public static String c(l0 l0Var) {
        String str = l0Var.f23512b;
        a aVar = l0Var.f23511a;
        if (str == null) {
            return aVar.toString();
        }
        return aVar + ": " + l0Var.f23512b;
    }

    public static l0 d(int i10) {
        if (i10 >= 0) {
            List<l0> list = f23499d;
            if (i10 < list.size()) {
                return list.get(i10);
            }
        }
        return f23502g.h("Unknown code " + i10);
    }

    public static l0 e(Throwable th2) {
        aj.t.t(th2, "t");
        for (Throwable th3 = th2; th3 != null; th3 = th3.getCause()) {
            if (th3 instanceof StatusException) {
                return ((StatusException) th3).f17168a;
            }
            if (th3 instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) th3).f17171a;
            }
        }
        return f23502g.g(th2);
    }

    public final StatusRuntimeException a() {
        return new StatusRuntimeException(null, this);
    }

    public final l0 b(String str) {
        if (str == null) {
            return this;
        }
        Throwable th2 = this.f23513c;
        a aVar = this.f23511a;
        String str2 = this.f23512b;
        if (str2 == null) {
            return new l0(aVar, str, th2);
        }
        return new l0(aVar, str2 + "\n" + str, th2);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final boolean f() {
        if (a.OK == this.f23511a) {
            return true;
        }
        return false;
    }

    public final l0 g(Throwable th2) {
        if (a7.g.I(this.f23513c, th2)) {
            return this;
        }
        return new l0(this.f23511a, this.f23512b, th2);
    }

    public final l0 h(String str) {
        if (a7.g.I(this.f23512b, str)) {
            return this;
        }
        return new l0(this.f23511a, str, this.f23513c);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f23511a.name(), "code");
        c10.b(this.f23512b, "description");
        Throwable th2 = this.f23513c;
        Object obj = th2;
        if (th2 != null) {
            Object obj2 = wd.v.f34209a;
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            obj = stringWriter.toString();
        }
        c10.b(obj, "cause");
        return c10.toString();
    }
}
