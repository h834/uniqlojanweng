package np;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Locale;
import mp.a0;
import mp.f0;
import np.a;

/* compiled from: Http2ClientStreamTransportState.java */
/* loaded from: classes2.dex */
public abstract class y0 extends a.b {

    /* renamed from: v, reason: collision with root package name */
    public static final f0.f f25395v = mp.a0.a(":status", new a());

    /* renamed from: r, reason: collision with root package name */
    public mp.l0 f25396r;

    /* renamed from: s, reason: collision with root package name */
    public mp.f0 f25397s;

    /* renamed from: t, reason: collision with root package name */
    public Charset f25398t;
    public boolean u;

    /* compiled from: Http2ClientStreamTransportState.java */
    /* loaded from: classes2.dex */
    public class a implements a0.a<Integer> {
        @Override // mp.f0.g
        public final byte[] a(Serializable serializable) {
            throw new UnsupportedOperationException();
        }

        @Override // mp.f0.g
        public final Object b(byte[] bArr) {
            if (bArr.length >= 3) {
                return Integer.valueOf((bArr[2] - 48) + ((bArr[1] - 48) * 10) + ((bArr[0] - 48) * 100));
            }
            throw new NumberFormatException("Malformed status code ".concat(new String(bArr, mp.a0.f23469a)));
        }
    }

    public y0(int i10, a3 a3Var, g3 g3Var) {
        super(i10, a3Var, g3Var);
        this.f25398t = wd.d.f34170c;
    }

    public static Charset k(mp.f0 f0Var) {
        String str = (String) f0Var.c(v0.f25290i);
        if (str != null) {
            try {
                return Charset.forName(str.split("charset=", 2)[r2.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return wd.d.f34170c;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mp.l0 l(mp.f0 f0Var) {
        boolean z10;
        char charAt;
        Integer num = (Integer) f0Var.c(f25395v);
        if (num == null) {
            return mp.l0.f23507m.h("Missing HTTP status code");
        }
        String str = (String) f0Var.c(v0.f25290i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                z10 = true;
                if (z10) {
                    return v0.f(num.intValue()).b("invalid content-type: " + str);
                }
                return null;
            }
        }
        z10 = false;
        if (z10) {
        }
    }
}
