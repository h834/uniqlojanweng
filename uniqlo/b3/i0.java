package b3;

import android.util.Base64;
import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VorbisUtil.java */
/* loaded from: classes.dex */
public final class i0 {

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String[] f6504a;

        public a(String[] strArr) {
            this.f6504a = strArr;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f6505a;

        public b(boolean z10) {
            this.f6505a = z10;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f6506a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6507b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6508c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6509d;

        /* renamed from: e, reason: collision with root package name */
        public final int f6510e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6511f;

        /* renamed from: g, reason: collision with root package name */
        public final byte[] f6512g;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, byte[] bArr) {
            this.f6506a = i10;
            this.f6507b = i11;
            this.f6508c = i12;
            this.f6509d = i13;
            this.f6510e = i14;
            this.f6511f = i15;
            this.f6512g = bArr;
        }
    }

    public static androidx.media3.common.m a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            int i11 = d2.y.f11361a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                d2.k.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(k3.a.a(new d2.q(Base64.decode(split[1], 0))));
                } catch (RuntimeException e10) {
                    d2.k.g("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new p3.a(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new androidx.media3.common.m(arrayList);
    }

    public static a b(d2.q qVar, boolean z10, boolean z11) {
        if (z10) {
            c(3, qVar, false);
        }
        qVar.s((int) qVar.l());
        long l10 = qVar.l();
        String[] strArr = new String[(int) l10];
        for (int i10 = 0; i10 < l10; i10++) {
            strArr[i10] = qVar.s((int) qVar.l());
        }
        if (z11 && (qVar.v() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new a(strArr);
    }

    public static boolean c(int i10, d2.q qVar, boolean z10) {
        if (qVar.f11345c - qVar.f11344b < 7) {
            if (z10) {
                return false;
            }
            throw ParserException.a("too short header: " + (qVar.f11345c - qVar.f11344b), null);
        }
        if (qVar.v() != i10) {
            if (z10) {
                return false;
            }
            throw ParserException.a("expected header type " + Integer.toHexString(i10), null);
        }
        if (qVar.v() == 118 && qVar.v() == 111 && qVar.v() == 114 && qVar.v() == 98 && qVar.v() == 105 && qVar.v() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }
}
