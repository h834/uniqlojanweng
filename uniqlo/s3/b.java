package s3;

import a2.n;
import aj.t;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.a;
import b3.v;
import b3.w;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.p;
import d2.q;
import d2.y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import s3.a;
import xd.n0;

/* compiled from: AtomParsers.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f30290a = y.C("OpusHead");

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f30291a;

        /* renamed from: b, reason: collision with root package name */
        public int f30292b;

        /* renamed from: c, reason: collision with root package name */
        public int f30293c;

        /* renamed from: d, reason: collision with root package name */
        public long f30294d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f30295e;

        /* renamed from: f, reason: collision with root package name */
        public final q f30296f;

        /* renamed from: g, reason: collision with root package name */
        public final q f30297g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f30298i;

        public a(q qVar, q qVar2, boolean z10) {
            this.f30297g = qVar;
            this.f30296f = qVar2;
            this.f30295e = z10;
            qVar2.G(12);
            this.f30291a = qVar2.y();
            qVar.G(12);
            this.f30298i = qVar.y();
            t.r("first_chunk must be 1", qVar.f() == 1);
            this.f30292b = -1;
        }

        public final boolean a() {
            long w10;
            int i10;
            int i11 = this.f30292b + 1;
            this.f30292b = i11;
            if (i11 == this.f30291a) {
                return false;
            }
            boolean z10 = this.f30295e;
            q qVar = this.f30296f;
            if (z10) {
                w10 = qVar.z();
            } else {
                w10 = qVar.w();
            }
            this.f30294d = w10;
            if (this.f30292b == this.h) {
                q qVar2 = this.f30297g;
                this.f30293c = qVar2.y();
                qVar2.H(4);
                int i12 = this.f30298i - 1;
                this.f30298i = i12;
                if (i12 > 0) {
                    i10 = qVar2.y() - 1;
                } else {
                    i10 = -1;
                }
                this.h = i10;
            }
            return true;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s3.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0423b {

        /* renamed from: a, reason: collision with root package name */
        public final String f30299a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f30300b;

        /* renamed from: c, reason: collision with root package name */
        public final long f30301c;

        /* renamed from: d, reason: collision with root package name */
        public final long f30302d;

        public C0423b(String str, byte[] bArr, long j10, long j11) {
            this.f30299a = str;
            this.f30300b = bArr;
            this.f30301c = j10;
            this.f30302d = j11;
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public interface c {
        int a();

        int b();

        int c();
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final k[] f30303a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.media3.common.i f30304b;

        /* renamed from: c, reason: collision with root package name */
        public int f30305c;

        /* renamed from: d, reason: collision with root package name */
        public int f30306d = 0;

        public d(int i10) {
            this.f30303a = new k[i10];
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class e implements c {

        /* renamed from: a, reason: collision with root package name */
        public final int f30307a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30308b;

        /* renamed from: c, reason: collision with root package name */
        public final q f30309c;

        public e(a.b bVar, androidx.media3.common.i iVar) {
            q qVar = bVar.f30289b;
            this.f30309c = qVar;
            qVar.G(12);
            int y10 = qVar.y();
            if ("audio/raw".equals(iVar.f3973t)) {
                int w10 = y.w(iVar.I, iVar.G);
                if (y10 == 0 || y10 % w10 != 0) {
                    d2.k.f("AtomParsers", "Audio sample size mismatch. stsd sample size: " + w10 + ", stsz sample size: " + y10);
                    y10 = w10;
                }
            }
            this.f30307a = y10 == 0 ? -1 : y10;
            this.f30308b = qVar.y();
        }

        @Override // s3.b.c
        public final int a() {
            return this.f30307a;
        }

        @Override // s3.b.c
        public final int b() {
            return this.f30308b;
        }

        @Override // s3.b.c
        public final int c() {
            int i10 = this.f30307a;
            if (i10 == -1) {
                return this.f30309c.y();
            }
            return i10;
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class f implements c {

        /* renamed from: a, reason: collision with root package name */
        public final q f30310a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30311b;

        /* renamed from: c, reason: collision with root package name */
        public final int f30312c;

        /* renamed from: d, reason: collision with root package name */
        public int f30313d;

        /* renamed from: e, reason: collision with root package name */
        public int f30314e;

        public f(a.b bVar) {
            q qVar = bVar.f30289b;
            this.f30310a = qVar;
            qVar.G(12);
            this.f30312c = qVar.y() & 255;
            this.f30311b = qVar.y();
        }

        @Override // s3.b.c
        public final int a() {
            return -1;
        }

        @Override // s3.b.c
        public final int b() {
            return this.f30311b;
        }

        @Override // s3.b.c
        public final int c() {
            q qVar = this.f30310a;
            int i10 = this.f30312c;
            if (i10 == 8) {
                return qVar.v();
            }
            if (i10 == 16) {
                return qVar.A();
            }
            int i11 = this.f30313d;
            this.f30313d = i11 + 1;
            if (i11 % 2 == 0) {
                int v4 = qVar.v();
                this.f30314e = v4;
                return (v4 & 240) >> 4;
            }
            return this.f30314e & 15;
        }
    }

    public static C0423b a(int i10, q qVar) {
        long j10;
        long j11;
        qVar.G(i10 + 8 + 4);
        qVar.H(1);
        b(qVar);
        qVar.H(2);
        int v4 = qVar.v();
        if ((v4 & 128) != 0) {
            qVar.H(2);
        }
        if ((v4 & 64) != 0) {
            qVar.H(qVar.v());
        }
        if ((v4 & 32) != 0) {
            qVar.H(2);
        }
        qVar.H(1);
        b(qVar);
        String f10 = n.f(qVar.v());
        if (!"audio/mpeg".equals(f10) && !"audio/vnd.dts".equals(f10) && !"audio/vnd.dts.hd".equals(f10)) {
            qVar.H(4);
            long w10 = qVar.w();
            long w11 = qVar.w();
            qVar.H(1);
            int b9 = b(qVar);
            byte[] bArr = new byte[b9];
            qVar.d(bArr, 0, b9);
            if (w11 > 0) {
                j10 = w11;
            } else {
                j10 = -1;
            }
            if (w10 > 0) {
                j11 = w10;
            } else {
                j11 = -1;
            }
            return new C0423b(f10, bArr, j10, j11);
        }
        return new C0423b(f10, null, -1L, -1L);
    }

    public static int b(q qVar) {
        int v4 = qVar.v();
        int i10 = v4 & ModuleDescriptor.MODULE_VERSION;
        while ((v4 & 128) == 128) {
            v4 = qVar.v();
            i10 = (i10 << 7) | (v4 & ModuleDescriptor.MODULE_VERSION);
        }
        return i10;
    }

    public static Pair c(int i10, int i11, q qVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        Integer num;
        k kVar;
        Pair create;
        int i12;
        int i13;
        boolean z13;
        byte[] bArr;
        int i14 = qVar.f11344b;
        while (i14 - i10 < i11) {
            qVar.G(i14);
            int f10 = qVar.f();
            boolean z14 = true;
            if (f10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.r("childAtomSize must be positive", z10);
            if (qVar.f() == 1936289382) {
                int i15 = i14 + 8;
                int i16 = 0;
                int i17 = -1;
                String str = null;
                Integer num2 = null;
                while (i15 - i14 < f10) {
                    qVar.G(i15);
                    int f11 = qVar.f();
                    int f12 = qVar.f();
                    if (f12 == 1718775137) {
                        num2 = Integer.valueOf(qVar.f());
                    } else if (f12 == 1935894637) {
                        qVar.H(4);
                        str = qVar.s(4);
                    } else if (f12 == 1935894633) {
                        i17 = i15;
                        i16 = f11;
                    }
                    i15 += f11;
                }
                if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
                    create = null;
                } else {
                    if (num2 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    t.r("frma atom is mandatory", z11);
                    if (i17 != -1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    t.r("schi atom is mandatory", z12);
                    int i18 = i17 + 8;
                    while (true) {
                        if (i18 - i17 < i16) {
                            qVar.G(i18);
                            int f13 = qVar.f();
                            if (qVar.f() == 1952804451) {
                                int f14 = (qVar.f() >> 24) & 255;
                                qVar.H(1);
                                if (f14 == 0) {
                                    qVar.H(1);
                                    i12 = 0;
                                    i13 = 0;
                                } else {
                                    int v4 = qVar.v();
                                    int i19 = (v4 & 240) >> 4;
                                    i12 = v4 & 15;
                                    i13 = i19;
                                }
                                if (qVar.v() == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                int v10 = qVar.v();
                                byte[] bArr2 = new byte[16];
                                qVar.d(bArr2, 0, 16);
                                if (z13 && v10 == 0) {
                                    int v11 = qVar.v();
                                    byte[] bArr3 = new byte[v11];
                                    qVar.d(bArr3, 0, v11);
                                    bArr = bArr3;
                                } else {
                                    bArr = null;
                                }
                                num = num2;
                                kVar = new k(z13, str, v10, bArr2, i13, i12, bArr);
                            } else {
                                i18 += f13;
                            }
                        } else {
                            num = num2;
                            kVar = null;
                            break;
                        }
                    }
                    if (kVar == null) {
                        z14 = false;
                    }
                    t.r("tenc atom is mandatory", z14);
                    int i20 = y.f11361a;
                    create = Pair.create(num, kVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i14 += f10;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x070c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d d(q qVar, int i10, int i11, String str, androidx.media3.common.g gVar, boolean z10) {
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.media3.common.g gVar2;
        int i16;
        d dVar;
        String str2;
        int i17;
        int i18;
        int i19;
        int i20;
        d dVar2;
        d dVar3;
        String str3;
        int i21;
        int i22;
        int i23;
        int i24;
        byte[] bArr;
        String str4;
        List<byte[]> list;
        float f10;
        int i25;
        int A;
        int i26;
        int f11;
        androidx.media3.common.g gVar3;
        String str5;
        int i27;
        int i28;
        int i29;
        String str6;
        List list2;
        C0423b c0423b;
        int i30;
        int i31;
        String str7;
        int i32;
        C0423b c0423b2;
        String str8;
        String str9;
        int i33;
        int i34;
        String str10;
        int i35;
        int i36;
        String str11;
        int i37;
        int i38;
        int i39;
        int i40;
        String str12;
        String str13;
        int i41;
        int i42;
        String str14;
        String str15;
        n0 n0Var;
        String str16 = str;
        androidx.media3.common.g gVar4 = gVar;
        qVar.G(12);
        int f12 = qVar.f();
        d dVar4 = new d(f12);
        int i43 = i10;
        int i44 = 0;
        while (i44 < f12) {
            int i45 = qVar.f11344b;
            int f13 = qVar.f();
            String str17 = "childAtomSize must be positive";
            t.r("childAtomSize must be positive", f13 > 0);
            int f14 = qVar.f();
            k[] kVarArr = dVar4.f30303a;
            if (f14 == 1635148593 || f14 == 1635148595 || f14 == 1701733238 || f14 == 1831958048 || f14 == 1836070006 || f14 == 1752589105 || f14 == 1751479857 || f14 == 1932670515 || f14 == 1211250227 || f14 == 1987063864 || f14 == 1987063865 || f14 == 1635135537 || f14 == 1685479798 || f14 == 1685479729 || f14 == 1685481573 || f14 == 1685481521) {
                i12 = f12;
                i13 = i44;
                qVar.G(i45 + 8 + 8);
                qVar.H(16);
                int A2 = qVar.A();
                int A3 = qVar.A();
                qVar.H(50);
                int i46 = qVar.f11344b;
                if (f14 == 1701733238) {
                    i14 = f13;
                    i15 = i45;
                    Pair c10 = c(i15, i14, qVar);
                    if (c10 != null) {
                        f14 = ((Integer) c10.first).intValue();
                        gVar2 = gVar == null ? null : gVar.a(((k) c10.second).f30407b);
                        kVarArr[i13] = (k) c10.second;
                    } else {
                        gVar2 = gVar;
                    }
                    qVar.G(i46);
                } else {
                    i14 = f13;
                    i15 = i45;
                    gVar2 = gVar;
                }
                androidx.media3.common.g gVar5 = gVar2;
                int i47 = i46;
                float f15 = 1.0f;
                int i48 = -1;
                int i49 = -1;
                int i50 = -1;
                ByteBuffer byteBuffer = null;
                C0423b c0423b3 = null;
                List<byte[]> list3 = null;
                boolean z11 = false;
                byte[] bArr2 = null;
                int i51 = -1;
                String str18 = f14 == 1831958048 ? "video/mpeg" : f14 == 1211250227 ? "video/3gpp" : null;
                String str19 = null;
                while (true) {
                    if (i47 - i15 >= i14) {
                        i16 = A2;
                        dVar = dVar4;
                        str2 = str19;
                        i17 = A3;
                        break;
                    }
                    qVar.G(i47);
                    int i52 = qVar.f11344b;
                    i17 = A3;
                    int f16 = qVar.f();
                    i16 = A2;
                    if (f16 == 0 && qVar.f11344b - i15 == i14) {
                        dVar = dVar4;
                        str2 = str19;
                        break;
                    }
                    t.r(str17, f16 > 0);
                    int f17 = qVar.f();
                    String str20 = str17;
                    if (f17 == 1635148611) {
                        t.r(null, str18 == null);
                        qVar.G(i52 + 8);
                        b3.d a10 = b3.d.a(qVar);
                        dVar4.f30305c = a10.f6435b;
                        f10 = !z11 ? a10.f6438e : f15;
                        list = a10.f6434a;
                        str19 = a10.f6439f;
                        str4 = "video/avc";
                    } else {
                        if (f17 == 1752589123) {
                            t.r(null, str18 == null);
                            qVar.G(i52 + 8);
                            w a11 = w.a(qVar);
                            dVar4.f30305c = a11.f6545b;
                            f10 = !z11 ? a11.f6546c : f15;
                            List<byte[]> list4 = a11.f6544a;
                            str19 = a11.f6550g;
                            int i53 = a11.f6547d;
                            int i54 = a11.f6548e;
                            dVar3 = dVar4;
                            i21 = i15;
                            i22 = i14;
                            i23 = f14;
                            i24 = i47;
                            i50 = a11.f6549f;
                            i48 = i53;
                            i49 = i54;
                            str4 = "video/hevc";
                            list = list4;
                        } else {
                            if (f17 == 1685480259 || f17 == 1685485123) {
                                dVar3 = dVar4;
                                str3 = str19;
                                i21 = i15;
                                i22 = i14;
                                i23 = f14;
                                i24 = i47;
                                b3.k a12 = b3.k.a(qVar);
                                if (a12 != null) {
                                    str18 = "video/dolby-vision";
                                    str3 = a12.f6519a;
                                }
                            } else {
                                if (f17 == 1987076931) {
                                    t.r(null, str18 == null);
                                    str18 = f14 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    qVar.G(i52 + 12);
                                    qVar.H(2);
                                    boolean z12 = (qVar.v() & 1) != 0;
                                    int v4 = qVar.v();
                                    int v10 = qVar.v();
                                    int a13 = androidx.media3.common.e.a(v4);
                                    int i55 = z12 ? 1 : 2;
                                    i50 = androidx.media3.common.e.b(v10);
                                    i49 = i55;
                                    i48 = a13;
                                } else if (f17 == 1635135811) {
                                    t.r(null, str18 == null);
                                    str18 = "video/av01";
                                } else if (f17 == 1668050025) {
                                    if (byteBuffer == null) {
                                        byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                    }
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(qVar.r());
                                    byteBuffer.putShort(qVar.r());
                                } else if (f17 == 1835295606) {
                                    if (byteBuffer == null) {
                                        byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                    }
                                    short r10 = qVar.r();
                                    short r11 = qVar.r();
                                    short r12 = qVar.r();
                                    i23 = f14;
                                    short r13 = qVar.r();
                                    i21 = i15;
                                    short r14 = qVar.r();
                                    i22 = i14;
                                    short r15 = qVar.r();
                                    dVar3 = dVar4;
                                    short r16 = qVar.r();
                                    String str21 = str19;
                                    short r17 = qVar.r();
                                    long w10 = qVar.w();
                                    long w11 = qVar.w();
                                    i24 = i47;
                                    byteBuffer.position(1);
                                    byteBuffer.putShort(r14);
                                    byteBuffer.putShort(r15);
                                    byteBuffer.putShort(r10);
                                    byteBuffer.putShort(r11);
                                    byteBuffer.putShort(r12);
                                    byteBuffer.putShort(r13);
                                    byteBuffer.putShort(r16);
                                    byteBuffer.putShort(r17);
                                    byteBuffer.putShort((short) (w10 / 10000));
                                    byteBuffer.putShort((short) (w11 / 10000));
                                    str4 = str18;
                                    list = list3;
                                    f10 = f15;
                                    str19 = str21;
                                } else {
                                    dVar3 = dVar4;
                                    str3 = str19;
                                    i21 = i15;
                                    i22 = i14;
                                    i23 = f14;
                                    i24 = i47;
                                    if (f17 == 1681012275) {
                                        t.r(null, str18 == null);
                                        str18 = "video/3gpp";
                                    } else if (f17 == 1702061171) {
                                        t.r(null, str18 == null);
                                        C0423b a14 = a(i52, qVar);
                                        byte[] bArr3 = a14.f30300b;
                                        if (bArr3 != null) {
                                            list3 = xd.t.w(bArr3);
                                        }
                                        c0423b3 = a14;
                                        str18 = a14.f30299a;
                                    } else if (f17 == 1885434736) {
                                        qVar.G(i52 + 8);
                                        f15 = qVar.y() / qVar.y();
                                        z11 = true;
                                        i47 = i24 + f16;
                                        A3 = i17;
                                        A2 = i16;
                                        f14 = i23;
                                        i15 = i21;
                                        str17 = str20;
                                        i14 = i22;
                                        dVar4 = dVar3;
                                        str19 = str3;
                                    } else if (f17 == 1937126244) {
                                        int i56 = i52 + 8;
                                        while (true) {
                                            if (i56 - i52 >= f16) {
                                                bArr2 = null;
                                                break;
                                            }
                                            qVar.G(i56);
                                            int f18 = qVar.f();
                                            if (qVar.f() == 1886547818) {
                                                bArr2 = Arrays.copyOfRange(qVar.f11343a, i56, f18 + i56);
                                                break;
                                            }
                                            i56 += f18;
                                        }
                                    } else {
                                        if (f17 == 1936995172) {
                                            int v11 = qVar.v();
                                            qVar.H(3);
                                            if (v11 == 0) {
                                                int v12 = qVar.v();
                                                if (v12 == 0) {
                                                    bArr = bArr2;
                                                    i51 = 0;
                                                } else if (v12 == 1) {
                                                    i51 = 1;
                                                } else if (v12 == 2) {
                                                    bArr = bArr2;
                                                    i51 = 2;
                                                } else if (v12 == 3) {
                                                    i51 = 3;
                                                }
                                            }
                                            bArr = bArr2;
                                        } else if (f17 == 1668246642 && i48 == -1 && i49 == -1 && i50 == -1) {
                                            int f19 = qVar.f();
                                            if (f19 != 1852009592 && f19 != 1852009571) {
                                                d2.k.f("AtomParsers", "Unsupported color type: " + s3.a.a(f19));
                                            } else {
                                                int A4 = qVar.A();
                                                int A5 = qVar.A();
                                                qVar.H(2);
                                                boolean z13 = f16 == 19 && (qVar.v() & 128) != 0;
                                                i48 = androidx.media3.common.e.a(A4);
                                                bArr = bArr2;
                                                int i57 = z13 ? 1 : 2;
                                                i50 = androidx.media3.common.e.b(A5);
                                                i49 = i57;
                                            }
                                        }
                                        bArr2 = bArr;
                                        i47 = i24 + f16;
                                        A3 = i17;
                                        A2 = i16;
                                        f14 = i23;
                                        i15 = i21;
                                        str17 = str20;
                                        i14 = i22;
                                        dVar4 = dVar3;
                                        str19 = str3;
                                    }
                                    bArr = bArr2;
                                    bArr2 = bArr;
                                    i47 = i24 + f16;
                                    A3 = i17;
                                    A2 = i16;
                                    f14 = i23;
                                    i15 = i21;
                                    str17 = str20;
                                    i14 = i22;
                                    dVar4 = dVar3;
                                    str19 = str3;
                                }
                                str4 = str18;
                                list = list3;
                                f10 = f15;
                            }
                            bArr = bArr2;
                            bArr2 = bArr;
                            i47 = i24 + f16;
                            A3 = i17;
                            A2 = i16;
                            f14 = i23;
                            i15 = i21;
                            str17 = str20;
                            i14 = i22;
                            dVar4 = dVar3;
                            str19 = str3;
                        }
                        str3 = str19;
                        list3 = list;
                        f15 = f10;
                        str18 = str4;
                        i47 = i24 + f16;
                        A3 = i17;
                        A2 = i16;
                        f14 = i23;
                        i15 = i21;
                        str17 = str20;
                        i14 = i22;
                        dVar4 = dVar3;
                        str19 = str3;
                    }
                    dVar3 = dVar4;
                    i21 = i15;
                    i22 = i14;
                    i23 = f14;
                    i24 = i47;
                    str3 = str19;
                    list3 = list;
                    f15 = f10;
                    str18 = str4;
                    i47 = i24 + f16;
                    A3 = i17;
                    A2 = i16;
                    f14 = i23;
                    i15 = i21;
                    str17 = str20;
                    i14 = i22;
                    dVar4 = dVar3;
                    str19 = str3;
                }
                i18 = i15;
                i19 = i14;
                if (str18 == null) {
                    i20 = i10;
                    dVar2 = dVar;
                } else {
                    i.a aVar = new i.a();
                    i20 = i10;
                    aVar.b(i20);
                    aVar.f3988k = str18;
                    aVar.h = str2;
                    aVar.f3993p = i16;
                    aVar.f3994q = i17;
                    aVar.f3997t = f15;
                    aVar.f3996s = i11;
                    aVar.u = bArr2;
                    aVar.f3998v = i51;
                    aVar.f3990m = list3;
                    aVar.f3991n = gVar5;
                    if (i48 != -1 || i49 != -1 || i50 != -1 || byteBuffer != null) {
                        aVar.f3999w = new androidx.media3.common.e(i48, byteBuffer != null ? byteBuffer.array() : null, i49, i50);
                    }
                    if (c0423b3 != null) {
                        C0423b c0423b4 = c0423b3;
                        aVar.f3984f = ae.a.c(c0423b4.f30301c);
                        aVar.f3985g = ae.a.c(c0423b4.f30302d);
                    }
                    dVar2 = dVar;
                    dVar2.f30304b = new androidx.media3.common.i(aVar);
                }
                i43 = i20;
            } else {
                if (f14 == 1836069985 || f14 == 1701733217 || f14 == 1633889587 || f14 == 1700998451 || f14 == 1633889588 || f14 == 1835823201 || f14 == 1685353315 || f14 == 1685353317 || f14 == 1685353320 || f14 == 1685353324 || f14 == 1685353336 || f14 == 1935764850 || f14 == 1935767394 || f14 == 1819304813 || f14 == 1936684916 || f14 == 1953984371 || f14 == 778924082 || f14 == 778924083 || f14 == 1835557169 || f14 == 1835560241 || f14 == 1634492771 || f14 == 1634492791 || f14 == 1970037111 || f14 == 1332770163 || f14 == 1716281667) {
                    qVar.G(i45 + 8 + 8);
                    if (z10) {
                        int A6 = qVar.A();
                        qVar.H(6);
                        i25 = A6;
                    } else {
                        qVar.H(8);
                        i25 = 0;
                    }
                    if (i25 == 0 || i25 == 1) {
                        i13 = i44;
                        A = qVar.A();
                        qVar.H(6);
                        byte[] bArr4 = qVar.f11343a;
                        int i58 = qVar.f11344b;
                        int i59 = i58 + 1;
                        i26 = (bArr4[i59] & 255) | ((bArr4[i58] & 255) << 8);
                        int i60 = i59 + 1 + 2;
                        qVar.f11344b = i60;
                        qVar.G(i60 - 4);
                        f11 = qVar.f();
                        if (i25 == 1) {
                            qVar.H(16);
                        }
                    } else if (i25 == 2) {
                        qVar.H(16);
                        i13 = i44;
                        i26 = (int) Math.round(Double.longBitsToDouble(qVar.o()));
                        A = qVar.y();
                        qVar.H(20);
                        f11 = 0;
                    } else {
                        i13 = i44;
                        i12 = f12;
                    }
                    int i61 = qVar.f11344b;
                    if (f14 == 1701733217) {
                        Pair c11 = c(i45, f13, qVar);
                        if (c11 != null) {
                            f14 = ((Integer) c11.first).intValue();
                            if (gVar4 == null) {
                                i12 = f12;
                                gVar3 = null;
                            } else {
                                i12 = f12;
                                gVar3 = gVar4.a(((k) c11.second).f30407b);
                            }
                            kVarArr[i13] = (k) c11.second;
                        } else {
                            i12 = f12;
                            gVar3 = gVar4;
                        }
                        qVar.G(i61);
                    } else {
                        i12 = f12;
                        gVar3 = gVar4;
                    }
                    String str22 = "audio/ac4";
                    int i62 = i26;
                    String str23 = "audio/ac3";
                    int i63 = A;
                    if (f14 == 1633889587) {
                        str5 = "audio/ac3";
                    } else if (f14 == 1700998451) {
                        str5 = "audio/eac3";
                    } else if (f14 == 1633889588) {
                        str5 = "audio/ac4";
                    } else if (f14 == 1685353315) {
                        str5 = "audio/vnd.dts";
                    } else if (f14 == 1685353320 || f14 == 1685353324) {
                        str5 = "audio/vnd.dts.hd";
                    } else if (f14 == 1685353317) {
                        str5 = "audio/vnd.dts.hd;profile=lbr";
                    } else if (f14 == 1685353336) {
                        str5 = "audio/vnd.dts.uhd;profile=p2";
                    } else if (f14 == 1935764850) {
                        str5 = "audio/3gpp";
                    } else if (f14 == 1935767394) {
                        str5 = "audio/amr-wb";
                    } else {
                        if (f14 == 1819304813 || f14 == 1936684916) {
                            str5 = "audio/raw";
                            i27 = 2;
                        } else if (f14 == 1953984371) {
                            str5 = "audio/raw";
                            i27 = 268435456;
                        } else {
                            str5 = (f14 == 778924082 || f14 == 778924083) ? "audio/mpeg" : f14 == 1835557169 ? "audio/mha1" : f14 == 1835560241 ? "audio/mhm1" : f14 == 1634492771 ? "audio/alac" : f14 == 1634492791 ? "audio/g711-alaw" : f14 == 1970037111 ? "audio/g711-mlaw" : f14 == 1332770163 ? "audio/opus" : f14 == 1716281667 ? "audio/flac" : f14 == 1835823201 ? "audio/true-hd" : null;
                        }
                        i28 = i61;
                        i29 = i27;
                        int i64 = i63;
                        str6 = null;
                        list2 = null;
                        c0423b = null;
                        String str24 = str5;
                        int i65 = i62;
                        while (i28 - i45 < f13) {
                            qVar.G(i28);
                            int f20 = qVar.f();
                            int i66 = f13;
                            t.r(str17, f20 > 0);
                            int f21 = qVar.f();
                            int i67 = i45;
                            if (f21 == 1835557187) {
                                int i68 = f20 - 13;
                                byte[] bArr5 = new byte[i68];
                                str8 = str17;
                                qVar.G(i28 + 13);
                                qVar.d(bArr5, 0, i68);
                                list2 = xd.t.w(bArr5);
                                str9 = str23;
                                String str25 = str24;
                                i41 = i64;
                                str13 = str25;
                            } else {
                                str8 = str17;
                                if (f21 == 1702061171) {
                                    str9 = str23;
                                    i33 = i65;
                                    String str26 = str24;
                                    i34 = i64;
                                    str10 = str26;
                                    i35 = 1702061171;
                                } else if (z10 && f21 == 2002876005) {
                                    str9 = str23;
                                    i33 = i65;
                                    i35 = 1702061171;
                                    String str27 = str24;
                                    i34 = i64;
                                    str10 = str27;
                                } else {
                                    int[] iArr = b3.b.f6422d;
                                    int[] iArr2 = b3.b.f6420b;
                                    int i69 = i65;
                                    if (f21 == 1684103987) {
                                        qVar.G(i28 + 8);
                                        String num = Integer.toString(i10);
                                        p pVar = new p();
                                        i40 = i64;
                                        str12 = str24;
                                        pVar.j(qVar.f11343a, qVar.f11345c);
                                        pVar.k(qVar.f11344b * 8);
                                        int i70 = iArr2[pVar.g(2)];
                                        pVar.m(8);
                                        int i71 = iArr[pVar.g(3)];
                                        if (pVar.g(1) != 0) {
                                            i71++;
                                        }
                                        int i72 = b3.b.f6423e[pVar.g(5)] * CloseCodes.NORMAL_CLOSURE;
                                        pVar.c();
                                        qVar.G(pVar.d());
                                        i.a aVar2 = new i.a();
                                        aVar2.f3979a = num;
                                        aVar2.f3988k = str23;
                                        aVar2.f4000x = i71;
                                        aVar2.f4001y = i70;
                                        aVar2.f3991n = gVar3;
                                        aVar2.f3981c = str16;
                                        aVar2.f3984f = i72;
                                        aVar2.f3985g = i72;
                                        dVar4.f30304b = new androidx.media3.common.i(aVar2);
                                        str9 = str23;
                                    } else {
                                        i40 = i64;
                                        str12 = str24;
                                        if (f21 == 1684366131) {
                                            qVar.G(i28 + 8);
                                            String num2 = Integer.toString(i10);
                                            p pVar2 = new p();
                                            pVar2.j(qVar.f11343a, qVar.f11345c);
                                            pVar2.k(qVar.f11344b * 8);
                                            int g4 = pVar2.g(13) * CloseCodes.NORMAL_CLOSURE;
                                            pVar2.m(3);
                                            int i73 = iArr2[pVar2.g(2)];
                                            pVar2.m(10);
                                            int i74 = iArr[pVar2.g(3)];
                                            if (pVar2.g(1) != 0) {
                                                i74++;
                                            }
                                            pVar2.m(3);
                                            int g10 = pVar2.g(4);
                                            pVar2.m(1);
                                            if (g10 > 0) {
                                                str9 = str23;
                                                pVar2.n(6);
                                                if (pVar2.g(1) != 0) {
                                                    i74 += 2;
                                                }
                                                pVar2.m(1);
                                            } else {
                                                str9 = str23;
                                            }
                                            if (pVar2.b() > 7) {
                                                pVar2.m(7);
                                                if (pVar2.g(1) != 0) {
                                                    str14 = "audio/eac3-joc";
                                                    pVar2.c();
                                                    qVar.G(pVar2.d());
                                                    i.a aVar3 = new i.a();
                                                    aVar3.f3979a = num2;
                                                    aVar3.f3988k = str14;
                                                    aVar3.f4000x = i74;
                                                    aVar3.f4001y = i73;
                                                    aVar3.f3991n = gVar3;
                                                    aVar3.f3981c = str16;
                                                    aVar3.f3985g = g4;
                                                    dVar4.f30304b = new androidx.media3.common.i(aVar3);
                                                }
                                            }
                                            str14 = "audio/eac3";
                                            pVar2.c();
                                            qVar.G(pVar2.d());
                                            i.a aVar32 = new i.a();
                                            aVar32.f3979a = num2;
                                            aVar32.f3988k = str14;
                                            aVar32.f4000x = i74;
                                            aVar32.f4001y = i73;
                                            aVar32.f3991n = gVar3;
                                            aVar32.f3981c = str16;
                                            aVar32.f3985g = g4;
                                            dVar4.f30304b = new androidx.media3.common.i(aVar32);
                                        } else {
                                            str9 = str23;
                                            if (f21 == 1684103988) {
                                                qVar.G(i28 + 8);
                                                String num3 = Integer.toString(i10);
                                                qVar.H(1);
                                                int i75 = ((qVar.v() & 32) >> 5) == 1 ? 48000 : 44100;
                                                i.a aVar4 = new i.a();
                                                aVar4.f3979a = num3;
                                                aVar4.f3988k = str22;
                                                aVar4.f4000x = 2;
                                                aVar4.f4001y = i75;
                                                aVar4.f3991n = gVar3;
                                                aVar4.f3981c = str16;
                                                dVar4.f30304b = new androidx.media3.common.i(aVar4);
                                            } else if (f21 != 1684892784) {
                                                if (f21 == 1684305011 || f21 == 1969517683) {
                                                    i.a aVar5 = new i.a();
                                                    aVar5.b(i43);
                                                    str13 = str12;
                                                    aVar5.f3988k = str13;
                                                    i41 = i40;
                                                    aVar5.f4000x = i41;
                                                    i42 = i69;
                                                    aVar5.f4001y = i42;
                                                    aVar5.f3991n = gVar3;
                                                    aVar5.f3981c = str16;
                                                    dVar4.f30304b = new androidx.media3.common.i(aVar5);
                                                } else {
                                                    if (f21 == 1682927731) {
                                                        int i76 = f20 - 8;
                                                        byte[] bArr6 = f30290a;
                                                        byte[] copyOf = Arrays.copyOf(bArr6, bArr6.length + i76);
                                                        qVar.G(i28 + 8);
                                                        qVar.d(copyOf, bArr6.length, i76);
                                                        list2 = fe.b.i(copyOf);
                                                    } else if (f21 == 1684425825) {
                                                        int i77 = f20 - 12;
                                                        byte[] bArr7 = new byte[i77 + 4];
                                                        bArr7[0] = 102;
                                                        bArr7[1] = 76;
                                                        bArr7[2] = 97;
                                                        bArr7[3] = 67;
                                                        qVar.G(i28 + 12);
                                                        qVar.d(bArr7, 4, i77);
                                                        list2 = xd.t.w(bArr7);
                                                    } else if (f21 == 1634492771) {
                                                        int i78 = f20 - 12;
                                                        byte[] bArr8 = new byte[i78];
                                                        qVar.G(i28 + 12);
                                                        qVar.d(bArr8, 0, i78);
                                                        q qVar2 = new q(bArr8);
                                                        qVar2.G(9);
                                                        int v13 = qVar2.v();
                                                        qVar2.G(20);
                                                        Pair create = Pair.create(Integer.valueOf(qVar2.y()), Integer.valueOf(v13));
                                                        int intValue = ((Integer) create.first).intValue();
                                                        int intValue2 = ((Integer) create.second).intValue();
                                                        list2 = xd.t.w(bArr8);
                                                        i41 = intValue2;
                                                        i65 = intValue;
                                                        str13 = str12;
                                                    } else {
                                                        i42 = i69;
                                                        i41 = i40;
                                                        str13 = str12;
                                                    }
                                                    i65 = i69;
                                                    i41 = i40;
                                                    str13 = str12;
                                                }
                                                i65 = i42;
                                            } else {
                                                if (f11 <= 0) {
                                                    throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + f11, null);
                                                }
                                                i65 = f11;
                                                str17 = str8;
                                                str24 = str12;
                                                i64 = 2;
                                                str11 = str22;
                                                i28 += f20;
                                                f13 = i66;
                                                i45 = i67;
                                                str22 = str11;
                                                str23 = str9;
                                            }
                                        }
                                    }
                                    i42 = i69;
                                    i41 = i40;
                                    str13 = str12;
                                    i65 = i42;
                                }
                                if (f21 == i35) {
                                    i36 = i28;
                                    str17 = str8;
                                    i37 = -1;
                                    str11 = str22;
                                } else {
                                    i36 = qVar.f11344b;
                                    t.r(null, i36 >= i28);
                                    while (true) {
                                        if (i36 - i28 >= f20) {
                                            str17 = str8;
                                            str11 = str22;
                                            i36 = -1;
                                            break;
                                        }
                                        qVar.G(i36);
                                        int f22 = qVar.f();
                                        str17 = str8;
                                        t.r(str17, f22 > 0);
                                        str11 = str22;
                                        if (qVar.f() == 1702061171) {
                                            break;
                                        }
                                        i36 += f22;
                                        str22 = str11;
                                        str8 = str17;
                                    }
                                    i37 = -1;
                                }
                                if (i36 != i37) {
                                    C0423b a15 = a(i36, qVar);
                                    String str28 = a15.f30299a;
                                    byte[] bArr9 = a15.f30300b;
                                    if (bArr9 != null) {
                                        if ("audio/mp4a-latm".equals(str28)) {
                                            a.C0070a c12 = b3.a.c(new p(bArr9, bArr9.length), false);
                                            i39 = c12.f6387a;
                                            i34 = c12.f6388b;
                                            str6 = c12.f6389c;
                                        } else {
                                            i39 = i33;
                                        }
                                        list2 = xd.t.w(bArr9);
                                        c0423b = a15;
                                        i65 = i39;
                                    } else {
                                        c0423b = a15;
                                        i65 = i33;
                                    }
                                    i38 = i34;
                                    str24 = str28;
                                } else {
                                    i65 = i33;
                                    i38 = i34;
                                    str24 = str10;
                                }
                                i64 = i38;
                                i28 += f20;
                                f13 = i66;
                                i45 = i67;
                                str22 = str11;
                                str23 = str9;
                            }
                            str17 = str8;
                            str11 = str22;
                            int i79 = i41;
                            str24 = str13;
                            i64 = i79;
                            i28 += f20;
                            f13 = i66;
                            i45 = i67;
                            str22 = str11;
                            str23 = str9;
                        }
                        i30 = i65;
                        i18 = i45;
                        i31 = f13;
                        str7 = str24;
                        i32 = i64;
                        if (dVar4.f30304b == null && str7 != null) {
                            i.a aVar6 = new i.a();
                            aVar6.b(i43);
                            aVar6.f3988k = str7;
                            aVar6.h = str6;
                            aVar6.f4000x = i32;
                            aVar6.f4001y = i30;
                            aVar6.f4002z = i29;
                            aVar6.f3990m = list2;
                            aVar6.f3991n = gVar3;
                            aVar6.f3981c = str16;
                            c0423b2 = c0423b;
                            if (c0423b2 != null) {
                                aVar6.f3984f = ae.a.c(c0423b2.f30301c);
                                aVar6.f3985g = ae.a.c(c0423b2.f30302d);
                            }
                            dVar4.f30304b = new androidx.media3.common.i(aVar6);
                        }
                        dVar2 = dVar4;
                        i19 = i31;
                    }
                    i27 = -1;
                    i28 = i61;
                    i29 = i27;
                    int i642 = i63;
                    str6 = null;
                    list2 = null;
                    c0423b = null;
                    String str242 = str5;
                    int i652 = i62;
                    while (i28 - i45 < f13) {
                    }
                    i30 = i652;
                    i18 = i45;
                    i31 = f13;
                    str7 = str242;
                    i32 = i642;
                    if (dVar4.f30304b == null) {
                        i.a aVar62 = new i.a();
                        aVar62.b(i43);
                        aVar62.f3988k = str7;
                        aVar62.h = str6;
                        aVar62.f4000x = i32;
                        aVar62.f4001y = i30;
                        aVar62.f4002z = i29;
                        aVar62.f3990m = list2;
                        aVar62.f3991n = gVar3;
                        aVar62.f3981c = str16;
                        c0423b2 = c0423b;
                        if (c0423b2 != null) {
                        }
                        dVar4.f30304b = new androidx.media3.common.i(aVar62);
                    }
                    dVar2 = dVar4;
                    i19 = i31;
                } else {
                    if (f14 == 1414810956 || f14 == 1954034535 || f14 == 2004251764 || f14 == 1937010800 || f14 == 1664495672) {
                        qVar.G(i45 + 8 + 8);
                        String str29 = "application/ttml+xml";
                        long j10 = Long.MAX_VALUE;
                        if (f14 != 1414810956) {
                            if (f14 == 1954034535) {
                                int i80 = (f13 - 8) - 8;
                                byte[] bArr10 = new byte[i80];
                                qVar.d(bArr10, 0, i80);
                                n0Var = xd.t.w(bArr10);
                                str15 = "application/x-quicktime-tx3g";
                                i.a aVar7 = new i.a();
                                aVar7.b(i43);
                                aVar7.f3988k = str15;
                                aVar7.f3981c = str16;
                                aVar7.f3992o = j10;
                                aVar7.f3990m = n0Var;
                                dVar4.f30304b = new androidx.media3.common.i(aVar7);
                            } else if (f14 == 2004251764) {
                                str29 = "application/x-mp4-vtt";
                            } else if (f14 == 1937010800) {
                                j10 = 0;
                            } else if (f14 == 1664495672) {
                                dVar4.f30306d = 1;
                                str29 = "application/x-mp4-cea-608";
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                        str15 = str29;
                        n0Var = null;
                        i.a aVar72 = new i.a();
                        aVar72.b(i43);
                        aVar72.f3988k = str15;
                        aVar72.f3981c = str16;
                        aVar72.f3992o = j10;
                        aVar72.f3990m = n0Var;
                        dVar4.f30304b = new androidx.media3.common.i(aVar72);
                    } else if (f14 == 1835365492) {
                        qVar.G(i45 + 8 + 8);
                        if (f14 == 1835365492) {
                            qVar.p();
                            String p10 = qVar.p();
                            if (p10 != null) {
                                i.a aVar8 = new i.a();
                                aVar8.b(i43);
                                aVar8.f3988k = p10;
                                dVar4.f30304b = new androidx.media3.common.i(aVar8);
                            }
                        }
                    } else if (f14 == 1667329389) {
                        i.a aVar9 = new i.a();
                        aVar9.b(i43);
                        aVar9.f3988k = "application/x-camera-motion";
                        dVar4.f30304b = new androidx.media3.common.i(aVar9);
                    }
                    i12 = f12;
                    i13 = i44;
                }
                i18 = i45;
                i31 = f13;
                dVar2 = dVar4;
                i19 = i31;
            }
            qVar.G(i18 + i19);
            i44 = i13 + 1;
            dVar4 = dVar2;
            f12 = i12;
            str16 = str;
            gVar4 = gVar;
        }
        return dVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0865 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList e(a.C0422a c0422a, v vVar, long j10, androidx.media3.common.g gVar, boolean z10, boolean z11, wd.f fVar) {
        boolean z12;
        long w10;
        int i10;
        a.b c10;
        ArrayList arrayList;
        int i11;
        String str;
        long j11;
        long[] jArr;
        long[] jArr2;
        j jVar;
        int i12;
        wd.f fVar2;
        a.C0422a b9;
        Pair create;
        long j12;
        long f10;
        j jVar2;
        c fVar3;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        long[] jArr3;
        androidx.media3.common.i iVar;
        int i17;
        boolean z14;
        int i18;
        j jVar3;
        int[] iArr;
        int i19;
        long[] jArr4;
        int[] iArr2;
        long j13;
        int[] iArr3;
        int i20;
        int i21;
        long[] jArr5;
        long j14;
        int i22;
        int i23;
        int i24;
        m mVar;
        long[] jArr6;
        int[] iArr4;
        int[] iArr5;
        int[] iArr6;
        long[] jArr7;
        int i25;
        int i26;
        m mVar2;
        ArrayList arrayList2;
        a.C0422a c0422a2 = c0422a;
        ArrayList arrayList3 = new ArrayList();
        int i27 = 0;
        while (true) {
            ArrayList arrayList4 = c0422a2.f30288d;
            if (i27 >= arrayList4.size()) {
                return arrayList3;
            }
            a.C0422a c0422a3 = (a.C0422a) arrayList4.get(i27);
            if (c0422a3.f30285a != 1953653099) {
                arrayList2 = arrayList3;
                i11 = i27;
            } else {
                a.b c11 = c0422a2.c(1836476516);
                c11.getClass();
                a.C0422a b10 = c0422a3.b(1835297121);
                b10.getClass();
                a.b c12 = b10.c(1751411826);
                c12.getClass();
                q qVar = c12.f30289b;
                qVar.G(16);
                int f11 = qVar.f();
                int i28 = f11 == 1936684398 ? 1 : f11 == 1986618469 ? 2 : (f11 == 1952807028 || f11 == 1935832172 || f11 == 1937072756 || f11 == 1668047728) ? 3 : f11 == 1835365473 ? 5 : -1;
                if (i28 == -1) {
                    arrayList = arrayList3;
                    i11 = i27;
                    str = "";
                } else {
                    a.b c13 = c0422a3.c(1953196132);
                    c13.getClass();
                    q qVar2 = c13.f30289b;
                    qVar2.G(8);
                    int f12 = (qVar2.f() >> 24) & 255;
                    qVar2.H(f12 == 0 ? 8 : 16);
                    int f13 = qVar2.f();
                    qVar2.H(4);
                    int i29 = qVar2.f11344b;
                    int i30 = f12 == 0 ? 4 : 8;
                    int i31 = 0;
                    while (true) {
                        if (i31 >= i30) {
                            z12 = true;
                            break;
                        }
                        if (qVar2.f11343a[i29 + i31] != -1) {
                            z12 = false;
                            break;
                        }
                        i31++;
                    }
                    if (z12) {
                        qVar2.H(i30);
                    } else {
                        w10 = f12 == 0 ? qVar2.w() : qVar2.z();
                        if (w10 != 0) {
                            i10 = 16;
                            qVar2.H(i10);
                            int f14 = qVar2.f();
                            int f15 = qVar2.f();
                            qVar2.H(4);
                            int f16 = qVar2.f();
                            int f17 = qVar2.f();
                            int i32 = (f14 != 0 && f15 == 65536 && f16 == -65536 && f17 == 0) ? 90 : (f14 != 0 && f15 == -65536 && f16 == 65536 && f17 == 0) ? 270 : (f14 != -65536 && f15 == 0 && f16 == 0 && f17 == -65536) ? 180 : 0;
                            if (j10 != -9223372036854775807L) {
                                w10 = j10;
                            }
                            q qVar3 = c11.f30289b;
                            qVar3.G(8);
                            qVar3.H(((qVar3.f() >> 24) & 255) != 0 ? 8 : 16);
                            long w11 = qVar3.w();
                            long Q = w10 != -9223372036854775807L ? y.Q(w10, 1000000L, w11) : -9223372036854775807L;
                            a.C0422a b11 = b10.b(1835626086);
                            b11.getClass();
                            a.C0422a b12 = b11.b(1937007212);
                            b12.getClass();
                            a.b c14 = b10.c(1835296868);
                            c14.getClass();
                            q qVar4 = c14.f30289b;
                            qVar4.G(8);
                            int f18 = (qVar4.f() >> 24) & 255;
                            qVar4.H(f18 != 0 ? 8 : 16);
                            long w12 = qVar4.w();
                            qVar4.H(f18 != 0 ? 4 : 8);
                            int A = qVar4.A();
                            Pair create2 = Pair.create(Long.valueOf(w12), "" + ((char) (((A >> 10) & 31) + 96)) + ((char) (((A >> 5) & 31) + 96)) + ((char) ((A & 31) + 96)));
                            c10 = b12.c(1937011556);
                            if (c10 == null) {
                                d d5 = d(c10.f30289b, f13, i32, (String) create2.second, gVar, z11);
                                if (z10 || (b9 = c0422a3.b(1701082227)) == null) {
                                    arrayList = arrayList3;
                                    i11 = i27;
                                    str = "";
                                    j11 = Q;
                                } else {
                                    a.b c15 = b9.c(1701606260);
                                    if (c15 == null) {
                                        arrayList = arrayList3;
                                        i11 = i27;
                                        str = "";
                                        j11 = Q;
                                        create = null;
                                    } else {
                                        q qVar5 = c15.f30289b;
                                        qVar5.G(8);
                                        int f19 = (qVar5.f() >> 24) & 255;
                                        int y10 = qVar5.y();
                                        str = "";
                                        long[] jArr8 = new long[y10];
                                        i11 = i27;
                                        long[] jArr9 = new long[y10];
                                        arrayList = arrayList3;
                                        int i33 = 0;
                                        while (i33 < y10) {
                                            int i34 = y10;
                                            jArr8[i33] = f19 == 1 ? qVar5.z() : qVar5.w();
                                            if (f19 == 1) {
                                                f10 = qVar5.o();
                                                j12 = Q;
                                            } else {
                                                j12 = Q;
                                                f10 = qVar5.f();
                                            }
                                            jArr9[i33] = f10;
                                            if (qVar5.r() == 1) {
                                                qVar5.H(2);
                                                i33++;
                                                y10 = i34;
                                                Q = j12;
                                            } else {
                                                throw new IllegalArgumentException("Unsupported media rate.");
                                            }
                                        }
                                        j11 = Q;
                                        create = Pair.create(jArr8, jArr9);
                                    }
                                    if (create != null) {
                                        long[] jArr10 = (long[]) create.first;
                                        jArr2 = (long[]) create.second;
                                        jArr = jArr10;
                                        if (d5.f30304b != null) {
                                            i12 = 1835626086;
                                            jVar = new j(f13, i28, ((Long) create2.first).longValue(), w11, j11, d5.f30304b, d5.f30306d, d5.f30303a, d5.f30305c, jArr, jArr2);
                                            fVar2 = fVar;
                                            jVar2 = (j) fVar2.apply(jVar);
                                            if (jVar2 != null) {
                                                arrayList2 = arrayList;
                                            } else {
                                                a.C0422a b13 = c0422a3.b(1835297121);
                                                b13.getClass();
                                                a.C0422a b14 = b13.b(i12);
                                                b14.getClass();
                                                a.C0422a b15 = b14.b(1937007212);
                                                b15.getClass();
                                                a.b c16 = b15.c(1937011578);
                                                androidx.media3.common.i iVar2 = jVar2.f30401f;
                                                if (c16 != null) {
                                                    fVar3 = new e(c16, iVar2);
                                                } else {
                                                    a.b c17 = b15.c(1937013298);
                                                    if (c17 != null) {
                                                        fVar3 = new f(c17);
                                                    } else {
                                                        throw ParserException.a("Track has no sample table size information", null);
                                                    }
                                                }
                                                int b16 = fVar3.b();
                                                if (b16 == 0) {
                                                    mVar = new m(jVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                                                } else {
                                                    a.b c18 = b15.c(1937007471);
                                                    if (c18 == null) {
                                                        c18 = b15.c(1668232756);
                                                        c18.getClass();
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    a.b c19 = b15.c(1937011555);
                                                    c19.getClass();
                                                    a.b c20 = b15.c(1937011827);
                                                    c20.getClass();
                                                    a.b c21 = b15.c(1937011571);
                                                    q qVar6 = c21 != null ? c21.f30289b : null;
                                                    a.b c22 = b15.c(1668576371);
                                                    q qVar7 = c22 != null ? c22.f30289b : null;
                                                    a aVar = new a(c19.f30289b, c18.f30289b, z13);
                                                    q qVar8 = c20.f30289b;
                                                    qVar8.G(12);
                                                    int y11 = qVar8.y() - 1;
                                                    int y12 = qVar8.y();
                                                    int y13 = qVar8.y();
                                                    if (qVar7 != null) {
                                                        qVar7.G(12);
                                                        i13 = qVar7.y();
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                    if (qVar6 != null) {
                                                        qVar6.G(12);
                                                        int y14 = qVar6.y();
                                                        if (y14 > 0) {
                                                            i14 = -1;
                                                            i16 = y14;
                                                            i15 = qVar6.y() - 1;
                                                        } else {
                                                            i14 = -1;
                                                            i15 = -1;
                                                            i16 = y14;
                                                            qVar6 = null;
                                                        }
                                                    } else {
                                                        i14 = -1;
                                                        i15 = -1;
                                                        i16 = 0;
                                                    }
                                                    int a10 = fVar3.a();
                                                    String str2 = iVar2.f3973t;
                                                    if (a10 != i14 && ("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && y11 == 0 && i13 == 0 && i16 == 0) {
                                                        int i35 = aVar.f30291a;
                                                        long[] jArr11 = new long[i35];
                                                        int[] iArr7 = new int[i35];
                                                        while (aVar.a()) {
                                                            int i36 = aVar.f30292b;
                                                            jArr11[i36] = aVar.f30294d;
                                                            iArr7[i36] = aVar.f30293c;
                                                        }
                                                        long j15 = y13;
                                                        int i37 = 8192 / a10;
                                                        int i38 = 0;
                                                        for (int i39 = 0; i39 < i35; i39++) {
                                                            int i40 = iArr7[i39];
                                                            int i41 = y.f11361a;
                                                            i38 += ((i40 + i37) - 1) / i37;
                                                        }
                                                        long[] jArr12 = new long[i38];
                                                        iArr = new int[i38];
                                                        long[] jArr13 = new long[i38];
                                                        int[] iArr8 = new int[i38];
                                                        int i42 = 0;
                                                        int i43 = 0;
                                                        int i44 = 0;
                                                        int i45 = 0;
                                                        while (i43 < i35) {
                                                            int i46 = iArr7[i43];
                                                            long j16 = jArr11[i43];
                                                            int i47 = i45;
                                                            int i48 = i35;
                                                            int i49 = i44;
                                                            int i50 = i47;
                                                            long[] jArr14 = jArr11;
                                                            int i51 = i46;
                                                            while (i51 > 0) {
                                                                int min = Math.min(i37, i51);
                                                                jArr12[i50] = j16;
                                                                int[] iArr9 = iArr7;
                                                                int i52 = a10 * min;
                                                                iArr[i50] = i52;
                                                                i49 = Math.max(i49, i52);
                                                                jArr13[i50] = i42 * j15;
                                                                iArr8[i50] = 1;
                                                                j16 += iArr[i50];
                                                                i42 += min;
                                                                i51 -= min;
                                                                i50++;
                                                                iArr7 = iArr9;
                                                                i37 = i37;
                                                            }
                                                            i43++;
                                                            jArr11 = jArr14;
                                                            int i53 = i50;
                                                            i44 = i49;
                                                            i35 = i48;
                                                            i45 = i53;
                                                        }
                                                        j13 = j15 * i42;
                                                        iVar = iVar2;
                                                        jArr3 = jArr12;
                                                        iArr2 = iArr8;
                                                        jArr4 = jArr13;
                                                        i19 = i44;
                                                        jVar3 = jVar2;
                                                    } else {
                                                        jArr3 = new long[b16];
                                                        int[] iArr10 = new int[b16];
                                                        long[] jArr15 = new long[b16];
                                                        int[] iArr11 = new int[b16];
                                                        int i54 = y11;
                                                        int i55 = i15;
                                                        int i56 = 0;
                                                        int i57 = 0;
                                                        int i58 = 0;
                                                        long j17 = 0;
                                                        long j18 = 0;
                                                        int i59 = 0;
                                                        int i60 = 0;
                                                        int i61 = i13;
                                                        int i62 = y12;
                                                        iVar = iVar2;
                                                        int i63 = i16;
                                                        int i64 = y13;
                                                        while (true) {
                                                            if (i57 >= b16) {
                                                                i17 = i62;
                                                                break;
                                                            }
                                                            boolean z15 = true;
                                                            while (i58 == 0) {
                                                                z15 = aVar.a();
                                                                if (!z15) {
                                                                    break;
                                                                }
                                                                int i65 = i62;
                                                                long j19 = aVar.f30294d;
                                                                i58 = aVar.f30293c;
                                                                j18 = j19;
                                                                i62 = i65;
                                                                i64 = i64;
                                                                b16 = b16;
                                                            }
                                                            int i66 = b16;
                                                            i17 = i62;
                                                            int i67 = i64;
                                                            if (!z15) {
                                                                d2.k.f("AtomParsers", "Unexpected end of chunk data");
                                                                jArr3 = Arrays.copyOf(jArr3, i57);
                                                                iArr10 = Arrays.copyOf(iArr10, i57);
                                                                jArr15 = Arrays.copyOf(jArr15, i57);
                                                                iArr11 = Arrays.copyOf(iArr11, i57);
                                                                b16 = i57;
                                                                break;
                                                            }
                                                            if (qVar7 != null) {
                                                                while (i60 == 0 && i61 > 0) {
                                                                    i60 = qVar7.y();
                                                                    i59 = qVar7.f();
                                                                    i61--;
                                                                }
                                                                i60--;
                                                            }
                                                            int i68 = i59;
                                                            jArr3[i57] = j18;
                                                            int c23 = fVar3.c();
                                                            iArr10[i57] = c23;
                                                            if (c23 > i56) {
                                                                i56 = c23;
                                                            }
                                                            jArr15[i57] = j17 + i68;
                                                            iArr11[i57] = qVar6 == null ? 1 : 0;
                                                            if (i57 == i55) {
                                                                iArr11[i57] = 1;
                                                                i63--;
                                                                if (i63 > 0) {
                                                                    qVar6.getClass();
                                                                    i55 = qVar6.y() - 1;
                                                                }
                                                            }
                                                            j17 += i67;
                                                            i62 = i17 - 1;
                                                            if (i62 != 0 || i54 <= 0) {
                                                                i64 = i67;
                                                            } else {
                                                                int y15 = qVar8.y();
                                                                i54--;
                                                                i64 = qVar8.f();
                                                                i62 = y15;
                                                            }
                                                            j18 += iArr10[i57];
                                                            i58--;
                                                            i57++;
                                                            i59 = i68;
                                                            jArr3 = jArr3;
                                                            iArr10 = iArr10;
                                                            b16 = i66;
                                                        }
                                                        int i69 = i58;
                                                        long j20 = j17 + i59;
                                                        if (qVar7 != null) {
                                                            while (i61 > 0) {
                                                                if (qVar7.y() != 0) {
                                                                    z14 = false;
                                                                    break;
                                                                }
                                                                qVar7.f();
                                                                i61--;
                                                            }
                                                        }
                                                        z14 = true;
                                                        if (i63 == 0 && i17 == 0 && i69 == 0 && i54 == 0) {
                                                            i18 = i60;
                                                            if (i18 == 0 && z14) {
                                                                jVar3 = jVar2;
                                                                iArr = iArr10;
                                                                i19 = i56;
                                                                jArr4 = jArr15;
                                                                iArr2 = iArr11;
                                                                j13 = j20;
                                                            }
                                                        } else {
                                                            i18 = i60;
                                                        }
                                                        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                                        jVar3 = jVar2;
                                                        sb2.append(jVar3.f30396a);
                                                        sb2.append(": remainingSynchronizationSamples ");
                                                        sb2.append(i63);
                                                        sb2.append(", remainingSamplesAtTimestampDelta ");
                                                        sb2.append(i17);
                                                        sb2.append(", remainingSamplesInChunk ");
                                                        sb2.append(i69);
                                                        sb2.append(", remainingTimestampDeltaChanges ");
                                                        sb2.append(i54);
                                                        sb2.append(", remainingSamplesAtTimestampOffset ");
                                                        sb2.append(i18);
                                                        sb2.append(!z14 ? ", ctts invalid" : str);
                                                        d2.k.f("AtomParsers", sb2.toString());
                                                        iArr = iArr10;
                                                        i19 = i56;
                                                        jArr4 = jArr15;
                                                        iArr2 = iArr11;
                                                        j13 = j20;
                                                    }
                                                    long Q2 = y.Q(j13, 1000000L, jVar3.f30398c);
                                                    long j21 = jVar3.f30398c;
                                                    long[] jArr16 = jVar3.h;
                                                    if (jArr16 == null) {
                                                        y.R(jArr4, j21);
                                                        mVar2 = new m(jVar3, jArr3, iArr, i19, jArr4, iArr2, Q2);
                                                    } else {
                                                        int length = jArr16.length;
                                                        int i70 = jVar3.f30397b;
                                                        long[] jArr17 = jVar3.f30403i;
                                                        if (length == 1 && i70 == 1 && jArr4.length >= 2) {
                                                            jArr17.getClass();
                                                            long j22 = jArr17[0];
                                                            i21 = i70;
                                                            iArr3 = iArr2;
                                                            i20 = b16;
                                                            long Q3 = y.Q(jArr16[0], jVar3.f30398c, jVar3.f30399d) + j22;
                                                            int length2 = jArr4.length - 1;
                                                            jArr5 = jArr17;
                                                            int h = y.h(4, 0, length2);
                                                            i22 = i19;
                                                            int h10 = y.h(jArr4.length - 4, 0, length2);
                                                            long j23 = jArr4[0];
                                                            if (j23 <= j22 && j22 < jArr4[h] && jArr4[h10] < Q3 && Q3 <= j13) {
                                                                long j24 = j13 - Q3;
                                                                int i71 = iVar.H;
                                                                j14 = j13;
                                                                long Q4 = y.Q(j22 - j23, i71, jVar3.f30398c);
                                                                long Q5 = y.Q(j24, i71, jVar3.f30398c);
                                                                if ((Q4 != 0 || Q5 != 0) && Q4 <= 2147483647L && Q5 <= 2147483647L) {
                                                                    vVar.f6542a = (int) Q4;
                                                                    vVar.f6543b = (int) Q5;
                                                                    y.R(jArr4, j21);
                                                                    mVar2 = new m(jVar3, jArr3, iArr, i22, jArr4, iArr3, y.Q(jArr16[0], 1000000L, jVar3.f30399d));
                                                                }
                                                            } else {
                                                                j14 = j13;
                                                            }
                                                        } else {
                                                            iArr3 = iArr2;
                                                            i20 = b16;
                                                            i21 = i70;
                                                            jArr5 = jArr17;
                                                            j14 = j13;
                                                            i22 = i19;
                                                        }
                                                        int i72 = 1;
                                                        if (jArr16.length == 1) {
                                                            i23 = 0;
                                                            if (jArr16[0] == 0) {
                                                                jArr5.getClass();
                                                                long j25 = jArr5[0];
                                                                for (int i73 = 0; i73 < jArr4.length; i73++) {
                                                                    jArr4[i73] = y.Q(jArr4[i73] - j25, 1000000L, jVar3.f30398c);
                                                                }
                                                                mVar2 = new m(jVar3, jArr3, iArr, i22, jArr4, iArr3, y.Q(j14 - j25, 1000000L, jVar3.f30398c));
                                                                mVar = mVar2;
                                                            } else {
                                                                i24 = i21;
                                                                i72 = 1;
                                                            }
                                                        } else {
                                                            i23 = 0;
                                                            i24 = i21;
                                                        }
                                                        boolean z16 = i24 == i72 ? 1 : i23;
                                                        int[] iArr12 = new int[jArr16.length];
                                                        int[] iArr13 = new int[jArr16.length];
                                                        jArr5.getClass();
                                                        int i74 = i23;
                                                        int i75 = i74;
                                                        int i76 = i75;
                                                        int i77 = i76;
                                                        while (i74 < jArr16.length) {
                                                            long j26 = jArr5[i74];
                                                            if (j26 != -1) {
                                                                iArr6 = iArr12;
                                                                jArr7 = jArr16;
                                                                int i78 = i75;
                                                                long Q6 = y.Q(jArr16[i74], jVar3.f30398c, jVar3.f30399d);
                                                                iArr6[i74] = y.f(jArr4, j26, true);
                                                                iArr13[i74] = y.b(jArr4, j26 + Q6, z16);
                                                                while (true) {
                                                                    i25 = iArr6[i74];
                                                                    i26 = iArr13[i74];
                                                                    if (i25 >= i26 || (iArr3[i25] & 1) != 0) {
                                                                        break;
                                                                    }
                                                                    iArr6[i74] = i25 + 1;
                                                                }
                                                                int i79 = (i26 - i25) + i76;
                                                                int i80 = i77 != i25 ? 1 : 0;
                                                                i77 = i26;
                                                                i76 = i79;
                                                                i75 = i78 | i80;
                                                            } else {
                                                                iArr6 = iArr12;
                                                                jArr7 = jArr16;
                                                            }
                                                            i74++;
                                                            iArr12 = iArr6;
                                                            jArr16 = jArr7;
                                                        }
                                                        int[] iArr14 = iArr12;
                                                        long[] jArr18 = jArr16;
                                                        int i81 = i75 | (i76 == i20 ? 0 : 1);
                                                        long[] jArr19 = i81 != 0 ? new long[i76] : jArr3;
                                                        int[] iArr15 = i81 != 0 ? new int[i76] : iArr;
                                                        int i82 = i81 != 0 ? 0 : i22;
                                                        int[] iArr16 = i81 != 0 ? new int[i76] : iArr3;
                                                        long[] jArr20 = new long[i76];
                                                        int i83 = 0;
                                                        long j27 = 0;
                                                        int i84 = i82;
                                                        int i85 = 0;
                                                        while (i85 < jArr18.length) {
                                                            long j28 = jArr5[i85];
                                                            int i86 = iArr14[i85];
                                                            int[] iArr17 = iArr14;
                                                            int i87 = iArr13[i85];
                                                            if (i81 != 0) {
                                                                iArr4 = iArr13;
                                                                int i88 = i87 - i86;
                                                                System.arraycopy(jArr3, i86, jArr19, i83, i88);
                                                                System.arraycopy(iArr, i86, iArr15, i83, i88);
                                                                jArr6 = jArr3;
                                                                iArr5 = iArr3;
                                                                System.arraycopy(iArr5, i86, iArr16, i83, i88);
                                                            } else {
                                                                jArr6 = jArr3;
                                                                iArr4 = iArr13;
                                                                iArr5 = iArr3;
                                                            }
                                                            int i89 = i84;
                                                            while (i86 < i87) {
                                                                int i90 = i87;
                                                                int[] iArr18 = iArr;
                                                                int[] iArr19 = iArr5;
                                                                long[] jArr21 = jArr4;
                                                                long j29 = j27;
                                                                jArr20[i83] = y.Q(j27, 1000000L, jVar3.f30399d) + y.Q(Math.max(0L, jArr4[i86] - j28), 1000000L, jVar3.f30398c);
                                                                if (i81 != 0 && iArr15[i83] > i89) {
                                                                    i89 = iArr18[i86];
                                                                }
                                                                i83++;
                                                                i86++;
                                                                j27 = j29;
                                                                jArr4 = jArr21;
                                                                iArr5 = iArr19;
                                                                iArr = iArr18;
                                                                i87 = i90;
                                                            }
                                                            int[] iArr20 = iArr5;
                                                            long j30 = j27 + jArr18[i85];
                                                            i85++;
                                                            j27 = j30;
                                                            i84 = i89;
                                                            jArr4 = jArr4;
                                                            iArr14 = iArr17;
                                                            iArr13 = iArr4;
                                                            jArr3 = jArr6;
                                                            iArr3 = iArr20;
                                                        }
                                                        mVar = new m(jVar3, jArr19, iArr15, i84, jArr20, iArr16, y.Q(j27, 1000000L, jVar3.f30399d));
                                                    }
                                                    mVar = mVar2;
                                                }
                                                arrayList2 = arrayList;
                                                arrayList2.add(mVar);
                                            }
                                        }
                                    }
                                }
                                jArr = null;
                                jArr2 = null;
                                if (d5.f30304b != null) {
                                }
                            } else {
                                throw ParserException.a("Malformed sample table (stbl) missing sample description (stsd)", null);
                            }
                        }
                    }
                    i10 = 16;
                    w10 = -9223372036854775807L;
                    qVar2.H(i10);
                    int f142 = qVar2.f();
                    int f152 = qVar2.f();
                    qVar2.H(4);
                    int f162 = qVar2.f();
                    int f172 = qVar2.f();
                    if (f142 != 0) {
                    }
                    if (j10 != -9223372036854775807L) {
                    }
                    q qVar32 = c11.f30289b;
                    qVar32.G(8);
                    qVar32.H(((qVar32.f() >> 24) & 255) != 0 ? 8 : 16);
                    long w112 = qVar32.w();
                    if (w10 != -9223372036854775807L) {
                    }
                    a.C0422a b112 = b10.b(1835626086);
                    b112.getClass();
                    a.C0422a b122 = b112.b(1937007212);
                    b122.getClass();
                    a.b c142 = b10.c(1835296868);
                    c142.getClass();
                    q qVar42 = c142.f30289b;
                    qVar42.G(8);
                    int f182 = (qVar42.f() >> 24) & 255;
                    qVar42.H(f182 != 0 ? 8 : 16);
                    long w122 = qVar42.w();
                    qVar42.H(f182 != 0 ? 4 : 8);
                    int A2 = qVar42.A();
                    Pair create22 = Pair.create(Long.valueOf(w122), "" + ((char) (((A2 >> 10) & 31) + 96)) + ((char) (((A2 >> 5) & 31) + 96)) + ((char) ((A2 & 31) + 96)));
                    c10 = b122.c(1937011556);
                    if (c10 == null) {
                    }
                }
                fVar2 = fVar;
                jVar = null;
                i12 = 1835626086;
                jVar2 = (j) fVar2.apply(jVar);
                if (jVar2 != null) {
                }
            }
            i27 = i11 + 1;
            arrayList3 = arrayList2;
            c0422a2 = c0422a;
        }
    }
}
