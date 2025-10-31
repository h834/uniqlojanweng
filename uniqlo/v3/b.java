package v3;

import ac.g;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import c2.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.k;
import d2.p;
import d2.q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v3.c;
import w2.e;

/* compiled from: Cea708Decoder.java */
/* loaded from: classes.dex */
public final class b extends v3.c {

    /* renamed from: g, reason: collision with root package name */
    public final q f32994g = new q();
    public final p h = new p();

    /* renamed from: i, reason: collision with root package name */
    public int f32995i = -1;

    /* renamed from: j, reason: collision with root package name */
    public final int f32996j;

    /* renamed from: k, reason: collision with root package name */
    public final C0469b[] f32997k;

    /* renamed from: l, reason: collision with root package name */
    public C0469b f32998l;

    /* renamed from: m, reason: collision with root package name */
    public List<c2.a> f32999m;

    /* renamed from: n, reason: collision with root package name */
    public List<c2.a> f33000n;

    /* renamed from: o, reason: collision with root package name */
    public c f33001o;

    /* renamed from: p, reason: collision with root package name */
    public int f33002p;

    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        public static final e f33003c = new e(2);

        /* renamed from: a, reason: collision with root package name */
        public final c2.a f33004a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33005b;

        public a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f10, int i10, float f11, int i11, boolean z10, int i12, int i13) {
            a.C0081a c0081a = new a.C0081a();
            c0081a.f7043a = spannableStringBuilder;
            c0081a.f7045c = alignment;
            c0081a.f7047e = f10;
            c0081a.f7048f = 0;
            c0081a.f7049g = i10;
            c0081a.h = f11;
            c0081a.f7050i = i11;
            c0081a.f7053l = -3.4028235E38f;
            if (z10) {
                c0081a.f7056o = i12;
                c0081a.f7055n = true;
            }
            this.f33004a = c0081a.a();
            this.f33005b = i13;
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: v3.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0469b {
        public static final int[] A;
        public static final boolean[] B;
        public static final int[] C;
        public static final int[] D;
        public static final int[] E;
        public static final int[] F;

        /* renamed from: w, reason: collision with root package name */
        public static final int f33006w = c(2, 2, 2, 0);

        /* renamed from: x, reason: collision with root package name */
        public static final int f33007x;

        /* renamed from: y, reason: collision with root package name */
        public static final int[] f33008y;

        /* renamed from: z, reason: collision with root package name */
        public static final int[] f33009z;

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f33010a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final SpannableStringBuilder f33011b = new SpannableStringBuilder();

        /* renamed from: c, reason: collision with root package name */
        public boolean f33012c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f33013d;

        /* renamed from: e, reason: collision with root package name */
        public int f33014e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f33015f;

        /* renamed from: g, reason: collision with root package name */
        public int f33016g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f33017i;

        /* renamed from: j, reason: collision with root package name */
        public int f33018j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f33019k;

        /* renamed from: l, reason: collision with root package name */
        public int f33020l;

        /* renamed from: m, reason: collision with root package name */
        public int f33021m;

        /* renamed from: n, reason: collision with root package name */
        public int f33022n;

        /* renamed from: o, reason: collision with root package name */
        public int f33023o;

        /* renamed from: p, reason: collision with root package name */
        public int f33024p;

        /* renamed from: q, reason: collision with root package name */
        public int f33025q;

        /* renamed from: r, reason: collision with root package name */
        public int f33026r;

        /* renamed from: s, reason: collision with root package name */
        public int f33027s;

        /* renamed from: t, reason: collision with root package name */
        public int f33028t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public int f33029v;

        static {
            int c10 = c(0, 0, 0, 0);
            f33007x = c10;
            int c11 = c(0, 0, 0, 3);
            f33008y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f33009z = new int[]{0, 0, 0, 0, 0, 0, 2};
            A = new int[]{3, 3, 3, 3, 3, 3, 1};
            B = new boolean[]{false, false, false, true, true, true, false};
            C = new int[]{c10, c11, c10, c10, c11, c10, c10};
            D = new int[]{0, 1, 2, 3, 4, 3, 4};
            E = new int[]{0, 0, 0, 0, 0, 3, 3};
            F = new int[]{c10, c10, c10, c10, c10, c11, c11};
        }

        public C0469b() {
            d();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int c(int i10, int i11, int i12, int i13) {
            int i14;
            int i15;
            int i16;
            g.e(i10, 4);
            g.e(i11, 4);
            g.e(i12, 4);
            g.e(i13, 4);
            int i17 = 0;
            if (i13 != 0 && i13 != 1) {
                if (i13 != 2) {
                    if (i13 == 3) {
                        i14 = 0;
                    }
                } else {
                    i14 = ModuleDescriptor.MODULE_VERSION;
                }
                if (i10 <= 1) {
                    i15 = 255;
                } else {
                    i15 = 0;
                }
                if (i11 <= 1) {
                    i16 = 255;
                } else {
                    i16 = 0;
                }
                if (i12 > 1) {
                    i17 = 255;
                }
                return Color.argb(i14, i15, i16, i17);
            }
            i14 = 255;
            if (i10 <= 1) {
            }
            if (i11 <= 1) {
            }
            if (i12 > 1) {
            }
            return Color.argb(i14, i15, i16, i17);
        }

        public final void a(char c10) {
            SpannableStringBuilder spannableStringBuilder = this.f33011b;
            if (c10 == '\n') {
                ArrayList arrayList = this.f33010a;
                arrayList.add(b());
                spannableStringBuilder.clear();
                if (this.f33024p != -1) {
                    this.f33024p = 0;
                }
                if (this.f33025q != -1) {
                    this.f33025q = 0;
                }
                if (this.f33026r != -1) {
                    this.f33026r = 0;
                }
                if (this.f33028t != -1) {
                    this.f33028t = 0;
                }
                while (true) {
                    if ((this.f33019k && arrayList.size() >= this.f33018j) || arrayList.size() >= 15) {
                        arrayList.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                spannableStringBuilder.append(c10);
            }
        }

        public final SpannableString b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33011b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f33024p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f33024p, length, 33);
                }
                if (this.f33025q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f33025q, length, 33);
                }
                if (this.f33026r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f33027s), this.f33026r, length, 33);
                }
                if (this.f33028t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.f33028t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final void d() {
            this.f33010a.clear();
            this.f33011b.clear();
            this.f33024p = -1;
            this.f33025q = -1;
            this.f33026r = -1;
            this.f33028t = -1;
            this.f33029v = 0;
            this.f33012c = false;
            this.f33013d = false;
            this.f33014e = 4;
            this.f33015f = false;
            this.f33016g = 0;
            this.h = 0;
            this.f33017i = 0;
            this.f33018j = 15;
            this.f33019k = true;
            this.f33020l = 0;
            this.f33021m = 0;
            this.f33022n = 0;
            int i10 = f33007x;
            this.f33023o = i10;
            this.f33027s = f33006w;
            this.u = i10;
        }

        public final void e(boolean z10, boolean z11) {
            int i10 = this.f33024p;
            SpannableStringBuilder spannableStringBuilder = this.f33011b;
            if (i10 != -1) {
                if (!z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f33024p, spannableStringBuilder.length(), 33);
                    this.f33024p = -1;
                }
            } else if (z10) {
                this.f33024p = spannableStringBuilder.length();
            }
            if (this.f33025q != -1) {
                if (!z11) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f33025q, spannableStringBuilder.length(), 33);
                    this.f33025q = -1;
                    return;
                }
                return;
            }
            if (z11) {
                this.f33025q = spannableStringBuilder.length();
            }
        }

        public final void f(int i10, int i11) {
            int i12 = this.f33026r;
            SpannableStringBuilder spannableStringBuilder = this.f33011b;
            if (i12 != -1 && this.f33027s != i10) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f33027s), this.f33026r, spannableStringBuilder.length(), 33);
            }
            if (i10 != f33006w) {
                this.f33026r = spannableStringBuilder.length();
                this.f33027s = i10;
            }
            if (this.f33028t != -1 && this.u != i11) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.f33028t, spannableStringBuilder.length(), 33);
            }
            if (i11 != f33007x) {
                this.f33028t = spannableStringBuilder.length();
                this.u = i11;
            }
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f33030a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33031b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f33032c;

        /* renamed from: d, reason: collision with root package name */
        public int f33033d = 0;

        public c(int i10, int i11) {
            this.f33030a = i10;
            this.f33031b = i11;
            this.f33032c = new byte[(i11 * 2) - 1];
        }
    }

    public b(int i10, List<byte[]> list) {
        this.f32996j = i10 == -1 ? 1 : i10;
        if (list != null && (list.size() != 1 || list.get(0).length != 1 || list.get(0)[0] != 1)) {
        }
        this.f32997k = new C0469b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f32997k[i11] = new C0469b();
        }
        this.f32998l = this.f32997k[0];
    }

    @Override // v3.c
    public final d f() {
        List<c2.a> list = this.f32999m;
        this.f33000n = list;
        list.getClass();
        return new d(list);
    }

    @Override // v3.c, g2.d
    public final void flush() {
        super.flush();
        this.f32999m = null;
        this.f33000n = null;
        this.f33002p = 0;
        this.f32998l = this.f32997k[0];
        l();
        this.f33001o = null;
    }

    @Override // v3.c
    public final void g(c.a aVar) {
        boolean z10;
        ByteBuffer byteBuffer = aVar.f4390c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        q qVar = this.f32994g;
        qVar.E(array, limit);
        while (qVar.f11345c - qVar.f11344b >= 3) {
            int v4 = qVar.v() & 7;
            int i10 = v4 & 3;
            boolean z11 = false;
            if ((v4 & 4) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            byte v10 = (byte) qVar.v();
            byte v11 = (byte) qVar.v();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        j();
                        int i11 = (v10 & 192) >> 6;
                        int i12 = this.f32995i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            l();
                            k.f("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f32995i + " current=" + i11);
                        }
                        this.f32995i = i11;
                        int i13 = v10 & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        c cVar = new c(i11, i13);
                        this.f33001o = cVar;
                        int i14 = cVar.f33033d;
                        cVar.f33033d = i14 + 1;
                        cVar.f33032c[i14] = v11;
                    } else {
                        if (i10 == 2) {
                            z11 = true;
                        }
                        g.c(z11);
                        c cVar2 = this.f33001o;
                        if (cVar2 == null) {
                            k.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            int i15 = cVar2.f33033d;
                            int i16 = i15 + 1;
                            byte[] bArr = cVar2.f33032c;
                            bArr[i15] = v10;
                            cVar2.f33033d = i16 + 1;
                            bArr[i16] = v11;
                        }
                    }
                    c cVar3 = this.f33001o;
                    if (cVar3.f33033d == (cVar3.f33031b * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // v3.c
    public final boolean i() {
        if (this.f32999m != this.f33000n) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x0141. Please report as an issue. */
    public final void j() {
        int i10;
        String str;
        c cVar = this.f33001o;
        if (cVar == null) {
            return;
        }
        int i11 = 2;
        String str2 = "Cea708Decoder";
        if (cVar.f33033d != (cVar.f33031b * 2) - 1) {
            StringBuilder sb2 = new StringBuilder("DtvCcPacket ended prematurely; size is ");
            sb2.append((this.f33001o.f33031b * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(this.f33001o.f33033d);
            sb2.append(" (sequence number ");
            sb2.append(this.f33001o.f33030a);
            sb2.append(");");
            k.b("Cea708Decoder", sb2.toString());
        }
        c cVar2 = this.f33001o;
        byte[] bArr = cVar2.f33032c;
        int i12 = cVar2.f33033d;
        p pVar = this.h;
        pVar.j(bArr, i12);
        boolean z10 = false;
        while (true) {
            if (pVar.b() > 0) {
                int i13 = 3;
                int g4 = pVar.g(3);
                int g10 = pVar.g(5);
                if (g4 == 7) {
                    pVar.m(i11);
                    g4 = pVar.g(6);
                    if (g4 < 7) {
                        androidx.activity.b.n("Invalid extended service number: ", g4, str2);
                    }
                }
                if (g10 == 0) {
                    if (g4 != 0) {
                        k.f(str2, "serviceNumber is non-zero (" + g4 + ") when blockSize is 0");
                    }
                } else if (g4 != this.f32996j) {
                    pVar.n(g10);
                } else {
                    int e10 = (g10 * 8) + pVar.e();
                    while (pVar.e() < e10) {
                        int g11 = pVar.g(8);
                        if (g11 != 16) {
                            if (g11 <= 31) {
                                if (g11 != 0) {
                                    if (g11 != i13) {
                                        if (g11 != 8) {
                                            switch (g11) {
                                                case 12:
                                                    l();
                                                    break;
                                                case 13:
                                                    this.f32998l.a('\n');
                                                    break;
                                                case 14:
                                                    break;
                                                default:
                                                    if (g11 >= 17 && g11 <= 23) {
                                                        k.f(str2, "Currently unsupported COMMAND_EXT1 Command: " + g11);
                                                        pVar.m(8);
                                                        break;
                                                    } else if (g11 >= 24 && g11 <= 31) {
                                                        k.f(str2, "Currently unsupported COMMAND_P16 Command: " + g11);
                                                        pVar.m(16);
                                                        break;
                                                    } else {
                                                        androidx.activity.b.n("Invalid C0 command: ", g11, str2);
                                                        break;
                                                    }
                                            }
                                        } else {
                                            SpannableStringBuilder spannableStringBuilder = this.f32998l.f33011b;
                                            int length = spannableStringBuilder.length();
                                            if (length > 0) {
                                                spannableStringBuilder.delete(length - 1, length);
                                            }
                                        }
                                    } else {
                                        this.f32999m = k();
                                    }
                                }
                            } else if (g11 <= 127) {
                                if (g11 == 127) {
                                    this.f32998l.a((char) 9835);
                                } else {
                                    this.f32998l.a((char) (g11 & 255));
                                }
                                z10 = true;
                            } else {
                                if (g11 <= 159) {
                                    C0469b[] c0469bArr = this.f32997k;
                                    switch (g11) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            str = str2;
                                            i10 = e10;
                                            z10 = true;
                                            int i14 = g11 - 128;
                                            if (this.f33002p != i14) {
                                                this.f33002p = i14;
                                                this.f32998l = c0469bArr[i14];
                                            }
                                            str2 = str;
                                            break;
                                        case 136:
                                            str = str2;
                                            i10 = e10;
                                            z10 = true;
                                            for (int i15 = 1; i15 <= 8; i15++) {
                                                if (pVar.f()) {
                                                    C0469b c0469b = c0469bArr[8 - i15];
                                                    c0469b.f33010a.clear();
                                                    c0469b.f33011b.clear();
                                                    c0469b.f33024p = -1;
                                                    c0469b.f33025q = -1;
                                                    c0469b.f33026r = -1;
                                                    c0469b.f33028t = -1;
                                                    c0469b.f33029v = 0;
                                                }
                                            }
                                            str2 = str;
                                            break;
                                        case 137:
                                            str = str2;
                                            i10 = e10;
                                            for (int i16 = 1; i16 <= 8; i16++) {
                                                if (pVar.f()) {
                                                    c0469bArr[8 - i16].f33013d = true;
                                                }
                                            }
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 138:
                                            str = str2;
                                            i10 = e10;
                                            for (int i17 = 1; i17 <= 8; i17++) {
                                                if (pVar.f()) {
                                                    c0469bArr[8 - i17].f33013d = false;
                                                }
                                            }
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 139:
                                            str = str2;
                                            i10 = e10;
                                            for (int i18 = 1; i18 <= 8; i18++) {
                                                if (pVar.f()) {
                                                    c0469bArr[8 - i18].f33013d = !r3.f33013d;
                                                }
                                            }
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 140:
                                            str = str2;
                                            i10 = e10;
                                            for (int i19 = 1; i19 <= 8; i19++) {
                                                if (pVar.f()) {
                                                    c0469bArr[8 - i19].d();
                                                }
                                            }
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 141:
                                            str = str2;
                                            i10 = e10;
                                            pVar.m(8);
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 142:
                                            str = str2;
                                            i10 = e10;
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 143:
                                            str = str2;
                                            i10 = e10;
                                            l();
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 144:
                                            str = str2;
                                            i10 = e10;
                                            if (!this.f32998l.f33012c) {
                                                pVar.m(16);
                                                i13 = 3;
                                                z10 = true;
                                                str2 = str;
                                                break;
                                            } else {
                                                pVar.g(4);
                                                pVar.g(2);
                                                pVar.g(2);
                                                boolean f10 = pVar.f();
                                                boolean f11 = pVar.f();
                                                pVar.g(3);
                                                pVar.g(3);
                                                this.f32998l.e(f10, f11);
                                                i13 = 3;
                                                z10 = true;
                                                str2 = str;
                                            }
                                        case 145:
                                            str = str2;
                                            i10 = e10;
                                            if (!this.f32998l.f33012c) {
                                                pVar.m(24);
                                            } else {
                                                int c10 = C0469b.c(pVar.g(2), pVar.g(2), pVar.g(2), pVar.g(2));
                                                int c11 = C0469b.c(pVar.g(2), pVar.g(2), pVar.g(2), pVar.g(2));
                                                pVar.m(2);
                                                C0469b.c(pVar.g(2), pVar.g(2), pVar.g(2), 0);
                                                this.f32998l.f(c10, c11);
                                            }
                                            i13 = 3;
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 146:
                                            str = str2;
                                            i10 = e10;
                                            if (!this.f32998l.f33012c) {
                                                pVar.m(16);
                                            } else {
                                                pVar.m(4);
                                                int g12 = pVar.g(4);
                                                pVar.m(2);
                                                pVar.g(6);
                                                C0469b c0469b2 = this.f32998l;
                                                if (c0469b2.f33029v != g12) {
                                                    c0469b2.a('\n');
                                                }
                                                c0469b2.f33029v = g12;
                                            }
                                            i13 = 3;
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            i10 = e10;
                                            z10 = true;
                                            androidx.activity.b.n("Invalid C1 command: ", g11, str2);
                                            break;
                                        case 151:
                                            str = str2;
                                            i10 = e10;
                                            if (!this.f32998l.f33012c) {
                                                pVar.m(32);
                                            } else {
                                                int c12 = C0469b.c(pVar.g(2), pVar.g(2), pVar.g(2), pVar.g(2));
                                                pVar.g(2);
                                                C0469b.c(pVar.g(2), pVar.g(2), pVar.g(2), 0);
                                                pVar.f();
                                                pVar.f();
                                                pVar.g(2);
                                                pVar.g(2);
                                                int g13 = pVar.g(2);
                                                pVar.m(8);
                                                C0469b c0469b3 = this.f32998l;
                                                c0469b3.f33023o = c12;
                                                c0469b3.f33020l = g13;
                                            }
                                            i13 = 3;
                                            z10 = true;
                                            str2 = str;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i20 = g11 - 152;
                                            C0469b c0469b4 = c0469bArr[i20];
                                            pVar.m(i11);
                                            boolean f12 = pVar.f();
                                            boolean f13 = pVar.f();
                                            pVar.f();
                                            int g14 = pVar.g(i13);
                                            boolean f14 = pVar.f();
                                            int g15 = pVar.g(7);
                                            int g16 = pVar.g(8);
                                            int g17 = pVar.g(4);
                                            int g18 = pVar.g(4);
                                            pVar.m(i11);
                                            i10 = e10;
                                            pVar.g(6);
                                            pVar.m(i11);
                                            int g19 = pVar.g(3);
                                            int g20 = pVar.g(3);
                                            str = str2;
                                            c0469b4.f33012c = true;
                                            c0469b4.f33013d = f12;
                                            c0469b4.f33019k = f13;
                                            c0469b4.f33014e = g14;
                                            c0469b4.f33015f = f14;
                                            c0469b4.f33016g = g15;
                                            c0469b4.h = g16;
                                            c0469b4.f33017i = g17;
                                            int i21 = g18 + 1;
                                            if (c0469b4.f33018j != i21) {
                                                c0469b4.f33018j = i21;
                                                while (true) {
                                                    ArrayList arrayList = c0469b4.f33010a;
                                                    if ((f13 && arrayList.size() >= c0469b4.f33018j) || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (g19 != 0 && c0469b4.f33021m != g19) {
                                                c0469b4.f33021m = g19;
                                                int i22 = g19 - 1;
                                                int i23 = C0469b.C[i22];
                                                boolean z11 = C0469b.B[i22];
                                                int i24 = C0469b.f33009z[i22];
                                                int i25 = C0469b.A[i22];
                                                int i26 = C0469b.f33008y[i22];
                                                c0469b4.f33023o = i23;
                                                c0469b4.f33020l = i26;
                                            }
                                            if (g20 != 0 && c0469b4.f33022n != g20) {
                                                c0469b4.f33022n = g20;
                                                int i27 = g20 - 1;
                                                int i28 = C0469b.E[i27];
                                                int i29 = C0469b.D[i27];
                                                c0469b4.e(false, false);
                                                c0469b4.f(C0469b.f33006w, C0469b.F[i27]);
                                            }
                                            if (this.f33002p != i20) {
                                                this.f33002p = i20;
                                                this.f32998l = c0469bArr[i20];
                                            }
                                            i13 = 3;
                                            z10 = true;
                                            str2 = str;
                                            break;
                                    }
                                } else {
                                    i10 = e10;
                                    if (g11 <= 255) {
                                        this.f32998l.a((char) (g11 & 255));
                                        z10 = true;
                                    } else {
                                        androidx.activity.b.n("Invalid base command: ", g11, str2);
                                    }
                                }
                                i11 = 2;
                            }
                            i10 = e10;
                        } else {
                            i10 = e10;
                            int g21 = pVar.g(8);
                            if (g21 <= 31) {
                                if (g21 > 7) {
                                    if (g21 <= 15) {
                                        pVar.m(8);
                                    } else if (g21 <= 23) {
                                        pVar.m(16);
                                    } else if (g21 <= 31) {
                                        pVar.m(24);
                                    }
                                }
                            } else if (g21 <= 127) {
                                if (g21 != 32) {
                                    if (g21 != 33) {
                                        if (g21 != 37) {
                                            if (g21 != 42) {
                                                if (g21 != 44) {
                                                    if (g21 != 63) {
                                                        if (g21 != 57) {
                                                            if (g21 != 58) {
                                                                if (g21 != 60) {
                                                                    if (g21 != 61) {
                                                                        switch (g21) {
                                                                            case 48:
                                                                                this.f32998l.a((char) 9608);
                                                                                break;
                                                                            case 49:
                                                                                this.f32998l.a((char) 8216);
                                                                                break;
                                                                            case 50:
                                                                                this.f32998l.a((char) 8217);
                                                                                break;
                                                                            case 51:
                                                                                this.f32998l.a((char) 8220);
                                                                                break;
                                                                            case 52:
                                                                                this.f32998l.a((char) 8221);
                                                                                break;
                                                                            case 53:
                                                                                this.f32998l.a((char) 8226);
                                                                                break;
                                                                            default:
                                                                                switch (g21) {
                                                                                    case 118:
                                                                                        this.f32998l.a((char) 8539);
                                                                                        break;
                                                                                    case 119:
                                                                                        this.f32998l.a((char) 8540);
                                                                                        break;
                                                                                    case 120:
                                                                                        this.f32998l.a((char) 8541);
                                                                                        break;
                                                                                    case 121:
                                                                                        this.f32998l.a((char) 8542);
                                                                                        break;
                                                                                    case 122:
                                                                                        this.f32998l.a((char) 9474);
                                                                                        break;
                                                                                    case 123:
                                                                                        this.f32998l.a((char) 9488);
                                                                                        break;
                                                                                    case 124:
                                                                                        this.f32998l.a((char) 9492);
                                                                                        break;
                                                                                    case 125:
                                                                                        this.f32998l.a((char) 9472);
                                                                                        break;
                                                                                    case 126:
                                                                                        this.f32998l.a((char) 9496);
                                                                                        break;
                                                                                    case ModuleDescriptor.MODULE_VERSION /* 127 */:
                                                                                        this.f32998l.a((char) 9484);
                                                                                        break;
                                                                                    default:
                                                                                        androidx.activity.b.n("Invalid G2 character: ", g21, str2);
                                                                                        break;
                                                                                }
                                                                        }
                                                                    } else {
                                                                        this.f32998l.a((char) 8480);
                                                                    }
                                                                } else {
                                                                    this.f32998l.a((char) 339);
                                                                }
                                                            } else {
                                                                this.f32998l.a((char) 353);
                                                            }
                                                        } else {
                                                            this.f32998l.a((char) 8482);
                                                        }
                                                    } else {
                                                        this.f32998l.a((char) 376);
                                                    }
                                                } else {
                                                    this.f32998l.a((char) 338);
                                                }
                                            } else {
                                                this.f32998l.a((char) 352);
                                            }
                                        } else {
                                            this.f32998l.a((char) 8230);
                                        }
                                    } else {
                                        this.f32998l.a((char) 160);
                                    }
                                } else {
                                    this.f32998l.a(' ');
                                }
                                z10 = true;
                            } else if (g21 <= 159) {
                                if (g21 <= 135) {
                                    pVar.m(32);
                                } else if (g21 <= 143) {
                                    pVar.m(40);
                                } else if (g21 <= 159) {
                                    i11 = 2;
                                    pVar.m(2);
                                    pVar.m(pVar.g(6) * 8);
                                }
                            } else {
                                if (g21 <= 255) {
                                    if (g21 == 160) {
                                        this.f32998l.a((char) 13252);
                                    } else {
                                        androidx.activity.b.n("Invalid G3 character: ", g21, str2);
                                        this.f32998l.a('_');
                                    }
                                    z10 = true;
                                } else {
                                    androidx.activity.b.n("Invalid extended command: ", g21, str2);
                                }
                                i11 = 2;
                            }
                            i11 = 2;
                        }
                        e10 = i10;
                    }
                }
            }
        }
        if (z10) {
            this.f32999m = k();
        }
        this.f33001o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<c2.a> k() {
        boolean z10;
        boolean z11;
        Layout.Alignment alignment;
        float f10;
        float f11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z12;
        a aVar;
        ArrayList arrayList = new ArrayList();
        for (int i15 = 0; i15 < 8; i15++) {
            C0469b[] c0469bArr = this.f32997k;
            C0469b c0469b = c0469bArr[i15];
            if (c0469b.f33012c && (!c0469b.f33010a.isEmpty() || c0469b.f33011b.length() != 0)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                C0469b c0469b2 = c0469bArr[i15];
                if (c0469b2.f33013d) {
                    boolean z13 = c0469b2.f33012c;
                    ArrayList arrayList2 = c0469b2.f33010a;
                    if (z13 && (!arrayList2.isEmpty() || c0469b2.f33011b.length() != 0)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        aVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i16));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) c0469b2.b());
                        int i17 = c0469b2.f33020l;
                        if (i17 != 0) {
                            if (i17 != 1) {
                                if (i17 != 2) {
                                    if (i17 != 3) {
                                        throw new IllegalArgumentException("Unexpected justification value: " + c0469b2.f33020l);
                                    }
                                } else {
                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                }
                            } else {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            }
                            Layout.Alignment alignment2 = alignment;
                            if (!c0469b2.f33015f) {
                                f10 = c0469b2.h / 99.0f;
                                f11 = c0469b2.f33016g / 99.0f;
                            } else {
                                f10 = c0469b2.h / 209.0f;
                                f11 = c0469b2.f33016g / 74.0f;
                            }
                            float f12 = (f10 * 0.9f) + 0.05f;
                            float f13 = (f11 * 0.9f) + 0.05f;
                            int i18 = c0469b2.f33017i;
                            i10 = i18 / 3;
                            if (i10 != 0) {
                                i11 = 0;
                            } else if (i10 == 1) {
                                i11 = 1;
                            } else {
                                i11 = 2;
                            }
                            i12 = i18 % 3;
                            if (i12 != 0) {
                                i13 = 0;
                            } else if (i12 == 1) {
                                i13 = 1;
                            } else {
                                i13 = 2;
                            }
                            i14 = c0469b2.f33023o;
                            if (i14 == C0469b.f33007x) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            aVar = new a(spannableStringBuilder, alignment2, f13, i11, f12, i13, z12, i14, c0469b2.f33014e);
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        Layout.Alignment alignment22 = alignment;
                        if (!c0469b2.f33015f) {
                        }
                        float f122 = (f10 * 0.9f) + 0.05f;
                        float f132 = (f11 * 0.9f) + 0.05f;
                        int i182 = c0469b2.f33017i;
                        i10 = i182 / 3;
                        if (i10 != 0) {
                        }
                        i12 = i182 % 3;
                        if (i12 != 0) {
                        }
                        i14 = c0469b2.f33023o;
                        if (i14 == C0469b.f33007x) {
                        }
                        aVar = new a(spannableStringBuilder, alignment22, f132, i11, f122, i13, z12, i14, c0469b2.f33014e);
                    }
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, a.f33003c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            arrayList3.add(((a) arrayList.get(i19)).f33004a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f32997k[i10].d();
        }
    }
}
