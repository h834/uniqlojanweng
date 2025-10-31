package v3;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import c2.a;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.k;
import d2.q;
import d2.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u3.g;
import v3.c;

/* compiled from: Cea608Decoder.java */
/* loaded from: classes.dex */
public final class a extends c {
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f32969i;

    /* renamed from: j, reason: collision with root package name */
    public final int f32970j;

    /* renamed from: n, reason: collision with root package name */
    public List<c2.a> f32974n;

    /* renamed from: o, reason: collision with root package name */
    public List<c2.a> f32975o;

    /* renamed from: p, reason: collision with root package name */
    public int f32976p;

    /* renamed from: q, reason: collision with root package name */
    public int f32977q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f32978r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f32979s;

    /* renamed from: t, reason: collision with root package name */
    public byte f32980t;
    public byte u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f32982w;

    /* renamed from: x, reason: collision with root package name */
    public long f32983x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f32966y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f32967z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] D = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, HttpStatus.HTTP_OK, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] E = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: g, reason: collision with root package name */
    public final q f32968g = new q();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList<C0467a> f32972l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public C0467a f32973m = new C0467a(0, 4);

    /* renamed from: v, reason: collision with root package name */
    public int f32981v = 0;

    /* renamed from: k, reason: collision with root package name */
    public final long f32971k = 16000000;

    /* compiled from: Cea608Decoder.java */
    /* renamed from: v3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0467a {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f32984a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f32985b;

        /* renamed from: c, reason: collision with root package name */
        public final StringBuilder f32986c;

        /* renamed from: d, reason: collision with root package name */
        public int f32987d;

        /* renamed from: e, reason: collision with root package name */
        public int f32988e;

        /* renamed from: f, reason: collision with root package name */
        public int f32989f;

        /* renamed from: g, reason: collision with root package name */
        public int f32990g;
        public int h;

        /* compiled from: Cea608Decoder.java */
        /* renamed from: v3.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0468a {

            /* renamed from: a, reason: collision with root package name */
            public final int f32991a;

            /* renamed from: b, reason: collision with root package name */
            public final boolean f32992b;

            /* renamed from: c, reason: collision with root package name */
            public int f32993c;

            public C0468a(int i10, int i11, boolean z10) {
                this.f32991a = i10;
                this.f32992b = z10;
                this.f32993c = i11;
            }
        }

        public C0467a(int i10, int i11) {
            ArrayList arrayList = new ArrayList();
            this.f32984a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f32985b = arrayList2;
            StringBuilder sb2 = new StringBuilder();
            this.f32986c = sb2;
            this.f32990g = i10;
            arrayList.clear();
            arrayList2.clear();
            sb2.setLength(0);
            this.f32987d = 15;
            this.f32988e = 0;
            this.f32989f = 0;
            this.h = i11;
        }

        public final void a(char c10) {
            StringBuilder sb2 = this.f32986c;
            if (sb2.length() < 32) {
                sb2.append(c10);
            }
        }

        public final void b() {
            C0468a c0468a;
            int i10;
            StringBuilder sb2 = this.f32986c;
            int length = sb2.length();
            if (length > 0) {
                sb2.delete(length - 1, length);
                ArrayList arrayList = this.f32984a;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size >= 0 && (i10 = (c0468a = (C0468a) arrayList.get(size)).f32993c) == length) {
                        c0468a.f32993c = i10 - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        public final c2.a c(int i10) {
            float f10;
            int i11 = this.f32988e + this.f32989f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i13 = 0;
            while (true) {
                ArrayList arrayList = this.f32985b;
                if (i13 >= arrayList.size()) {
                    break;
                }
                CharSequence charSequence = (CharSequence) arrayList.get(i13);
                int i14 = y.f11361a;
                if (charSequence.length() > i12) {
                    charSequence = charSequence.subSequence(0, i12);
                }
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append('\n');
                i13++;
            }
            SpannableString d5 = d();
            int i15 = y.f11361a;
            int length = d5.length();
            CharSequence charSequence2 = d5;
            if (length > i12) {
                charSequence2 = d5.subSequence(0, i12);
            }
            spannableStringBuilder.append(charSequence2);
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length2 = i12 - spannableStringBuilder.length();
            int i16 = i11 - length2;
            if (i10 == Integer.MIN_VALUE) {
                if (this.f32990g == 2 && (Math.abs(i16) < 3 || length2 < 0)) {
                    i10 = 1;
                } else if (this.f32990g == 2 && i16 > 0) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length2;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i17 = this.f32987d;
            if (i17 > 7) {
                i17 = (i17 - 15) - 2;
            } else if (this.f32990g == 1) {
                i17 -= this.h - 1;
            }
            a.C0081a c0081a = new a.C0081a();
            c0081a.f7043a = spannableStringBuilder;
            c0081a.f7045c = Layout.Alignment.ALIGN_NORMAL;
            c0081a.f7047e = i17;
            c0081a.f7048f = 1;
            c0081a.h = f10;
            c0081a.f7050i = i10;
            return c0081a.a();
        }

        public final SpannableString d() {
            int i10;
            boolean z10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f32986c);
            int length = spannableStringBuilder.length();
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = 0;
            int i16 = 0;
            boolean z11 = false;
            while (true) {
                ArrayList arrayList = this.f32984a;
                if (i15 >= arrayList.size()) {
                    break;
                }
                C0468a c0468a = (C0468a) arrayList.get(i15);
                boolean z12 = c0468a.f32992b;
                int i17 = c0468a.f32991a;
                if (i17 != 8) {
                    if (i17 == 7) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (i17 != 7) {
                        i14 = a.A[i17];
                    }
                    z11 = z10;
                }
                int i18 = c0468a.f32993c;
                i15++;
                if (i15 < arrayList.size()) {
                    i10 = ((C0468a) arrayList.get(i15)).f32993c;
                } else {
                    i10 = length;
                }
                if (i18 != i10) {
                    if (i11 != -1 && !z12) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i18, 33);
                        i11 = -1;
                    } else if (i11 == -1 && z12) {
                        i11 = i18;
                    }
                    if (i12 != -1 && !z11) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i12, i18, 33);
                        i12 = -1;
                    } else if (i12 == -1 && z11) {
                        i12 = i18;
                    }
                    if (i14 != i13) {
                        if (i13 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i13), i16, i18, 33);
                        }
                        i13 = i14;
                        i16 = i18;
                    }
                }
            }
            if (i11 != -1 && i11 != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
            }
            if (i12 != -1 && i12 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
            }
            if (i16 != length && i13 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i13), i16, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final boolean e() {
            if (this.f32984a.isEmpty() && this.f32985b.isEmpty() && this.f32986c.length() == 0) {
                return true;
            }
            return false;
        }
    }

    public a(String str, int i10) {
        int i11;
        if ("application/x-mp4-cea-608".equals(str)) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        this.h = i11;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        k.f("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                        this.f32970j = 0;
                        this.f32969i = 0;
                    } else {
                        this.f32970j = 1;
                        this.f32969i = 1;
                    }
                } else {
                    this.f32970j = 0;
                    this.f32969i = 1;
                }
            } else {
                this.f32970j = 1;
                this.f32969i = 0;
            }
        } else {
            this.f32970j = 0;
            this.f32969i = 0;
        }
        l(0);
        k();
        this.f32982w = true;
        this.f32983x = -9223372036854775807L;
    }

    @Override // v3.c
    public final d f() {
        List<c2.a> list = this.f32974n;
        this.f32975o = list;
        list.getClass();
        return new d(list);
    }

    @Override // v3.c, g2.d
    public final void flush() {
        super.flush();
        this.f32974n = null;
        this.f32975o = null;
        l(0);
        this.f32977q = 4;
        this.f32973m.h = 4;
        k();
        this.f32978r = false;
        this.f32979s = false;
        this.f32980t = (byte) 0;
        this.u = (byte) 0;
        this.f32981v = 0;
        this.f32982w = true;
        this.f32983x = -9223372036854775807L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:150:0x0230. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087 A[SYNTHETIC] */
    @Override // v3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(c.a aVar) {
        int v4;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        int i10;
        boolean z26;
        int i11;
        boolean z27;
        ByteBuffer byteBuffer = aVar.f4390c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        q qVar = this.f32968g;
        qVar.E(array, limit);
        boolean z28 = false;
        while (true) {
            int i12 = qVar.f11345c - qVar.f11344b;
            int i13 = this.h;
            if (i12 >= i13) {
                if (i13 == 2) {
                    v4 = -4;
                } else {
                    v4 = qVar.v();
                }
                int v10 = qVar.v();
                int v11 = qVar.v();
                if ((v4 & 2) == 0 && (v4 & 1) == this.f32969i) {
                    byte b9 = (byte) (v10 & ModuleDescriptor.MODULE_VERSION);
                    byte b10 = (byte) (v11 & ModuleDescriptor.MODULE_VERSION);
                    if (b9 != 0 || b10 != 0) {
                        boolean z29 = this.f32978r;
                        if ((v4 & 4) == 4) {
                            boolean[] zArr = F;
                            if (zArr[v10] && zArr[v11]) {
                                z10 = true;
                                this.f32978r = z10;
                                if (z10) {
                                    if ((b9 & 240) == 16) {
                                        z27 = true;
                                    } else {
                                        z27 = false;
                                    }
                                    if (z27) {
                                        if (this.f32979s && this.f32980t == b9 && this.u == b10) {
                                            this.f32979s = false;
                                            z11 = true;
                                            if (!z11) {
                                            }
                                        } else {
                                            this.f32979s = true;
                                            this.f32980t = b9;
                                            this.u = b10;
                                            z11 = false;
                                            if (!z11) {
                                                if (!z10) {
                                                    if (z29) {
                                                        k();
                                                        z28 = true;
                                                    }
                                                } else {
                                                    if (1 <= b9 && b9 <= 15) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    if (z12) {
                                                        this.f32982w = false;
                                                    } else {
                                                        if ((b9 & 246) == 20) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        if (z13) {
                                                            if (b10 != 32 && b10 != 47) {
                                                                switch (b10) {
                                                                    case 37:
                                                                    case 38:
                                                                    case 39:
                                                                        break;
                                                                    default:
                                                                        switch (b10) {
                                                                            case 42:
                                                                            case 43:
                                                                                this.f32982w = false;
                                                                                break;
                                                                        }
                                                                        z28 = true;
                                                                        break;
                                                                }
                                                            }
                                                            this.f32982w = true;
                                                        }
                                                    }
                                                    if (this.f32982w) {
                                                        int i14 = b9 & 224;
                                                        if (i14 == 0) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        if (z14) {
                                                            this.f32981v = (b9 >> 3) & 1;
                                                        }
                                                        if (this.f32981v == this.f32970j) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (z15) {
                                                            if (i14 == 0) {
                                                                z16 = true;
                                                            } else {
                                                                z16 = false;
                                                            }
                                                            if (z16) {
                                                                int i15 = b9 & 247;
                                                                if (i15 == 17 && (b10 & 240) == 48) {
                                                                    z17 = true;
                                                                } else {
                                                                    z17 = false;
                                                                }
                                                                if (z17) {
                                                                    this.f32973m.a((char) C[b10 & 15]);
                                                                } else {
                                                                    int i16 = b9 & 246;
                                                                    if (i16 == 18 && (b10 & 224) == 32) {
                                                                        z18 = true;
                                                                    } else {
                                                                        z18 = false;
                                                                    }
                                                                    if (z18) {
                                                                        this.f32973m.b();
                                                                        C0467a c0467a = this.f32973m;
                                                                        if ((b9 & 1) == 0) {
                                                                            i11 = D[b10 & 31];
                                                                        } else {
                                                                            i11 = E[b10 & 31];
                                                                        }
                                                                        c0467a.a((char) i11);
                                                                    } else {
                                                                        if (i15 == 17 && (b10 & 240) == 32) {
                                                                            z19 = true;
                                                                        } else {
                                                                            z19 = false;
                                                                        }
                                                                        if (z19) {
                                                                            this.f32973m.a(' ');
                                                                            if ((b10 & 1) == 1) {
                                                                                z26 = true;
                                                                            } else {
                                                                                z26 = false;
                                                                            }
                                                                            C0467a c0467a2 = this.f32973m;
                                                                            c0467a2.f32984a.add(new C0467a.C0468a((b10 >> 1) & 7, c0467a2.f32986c.length(), z26));
                                                                        } else {
                                                                            if ((b9 & 240) == 16 && (b10 & 192) == 64) {
                                                                                z20 = true;
                                                                            } else {
                                                                                z20 = false;
                                                                            }
                                                                            if (z20) {
                                                                                int i17 = f32966y[b9 & 7];
                                                                                if ((b10 & 32) != 0) {
                                                                                    z23 = true;
                                                                                } else {
                                                                                    z23 = false;
                                                                                }
                                                                                if (z23) {
                                                                                    i17++;
                                                                                }
                                                                                C0467a c0467a3 = this.f32973m;
                                                                                if (i17 != c0467a3.f32987d) {
                                                                                    if (this.f32976p != 1 && !c0467a3.e()) {
                                                                                        C0467a c0467a4 = new C0467a(this.f32976p, this.f32977q);
                                                                                        this.f32973m = c0467a4;
                                                                                        this.f32972l.add(c0467a4);
                                                                                    }
                                                                                    this.f32973m.f32987d = i17;
                                                                                }
                                                                                if ((b10 & 16) == 16) {
                                                                                    z24 = true;
                                                                                } else {
                                                                                    z24 = false;
                                                                                }
                                                                                if ((b10 & 1) == 1) {
                                                                                    z25 = true;
                                                                                } else {
                                                                                    z25 = false;
                                                                                }
                                                                                int i18 = (b10 >> 1) & 7;
                                                                                C0467a c0467a5 = this.f32973m;
                                                                                if (z24) {
                                                                                    i10 = 8;
                                                                                } else {
                                                                                    i10 = i18;
                                                                                }
                                                                                c0467a5.f32984a.add(new C0467a.C0468a(i10, c0467a5.f32986c.length(), z25));
                                                                                if (z24) {
                                                                                    this.f32973m.f32988e = f32967z[i18];
                                                                                }
                                                                            } else {
                                                                                if (i15 == 23 && b10 >= 33 && b10 <= 35) {
                                                                                    z21 = true;
                                                                                } else {
                                                                                    z21 = false;
                                                                                }
                                                                                if (z21) {
                                                                                    this.f32973m.f32989f = b10 - 32;
                                                                                } else {
                                                                                    if (i16 == 20 && (b10 & 240) == 32) {
                                                                                        z22 = true;
                                                                                    } else {
                                                                                        z22 = false;
                                                                                    }
                                                                                    if (z22) {
                                                                                        if (b10 != 32) {
                                                                                            if (b10 != 41) {
                                                                                                switch (b10) {
                                                                                                    case 37:
                                                                                                        l(1);
                                                                                                        this.f32977q = 2;
                                                                                                        this.f32973m.h = 2;
                                                                                                        break;
                                                                                                    case 38:
                                                                                                        l(1);
                                                                                                        this.f32977q = 3;
                                                                                                        this.f32973m.h = 3;
                                                                                                        break;
                                                                                                    case 39:
                                                                                                        l(1);
                                                                                                        this.f32977q = 4;
                                                                                                        this.f32973m.h = 4;
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i19 = this.f32976p;
                                                                                                        if (i19 != 0) {
                                                                                                            if (b10 != 33) {
                                                                                                                switch (b10) {
                                                                                                                    case 44:
                                                                                                                        this.f32974n = Collections.emptyList();
                                                                                                                        int i20 = this.f32976p;
                                                                                                                        if (i20 == 1 || i20 == 3) {
                                                                                                                            k();
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    case 45:
                                                                                                                        if (i19 == 1 && !this.f32973m.e()) {
                                                                                                                            C0467a c0467a6 = this.f32973m;
                                                                                                                            ArrayList arrayList = c0467a6.f32985b;
                                                                                                                            arrayList.add(c0467a6.d());
                                                                                                                            c0467a6.f32986c.setLength(0);
                                                                                                                            c0467a6.f32984a.clear();
                                                                                                                            int min = Math.min(c0467a6.h, c0467a6.f32987d);
                                                                                                                            while (arrayList.size() >= min) {
                                                                                                                                arrayList.remove(0);
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 46:
                                                                                                                        k();
                                                                                                                        break;
                                                                                                                    case 47:
                                                                                                                        this.f32974n = j();
                                                                                                                        k();
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                this.f32973m.b();
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                l(3);
                                                                                            }
                                                                                        } else {
                                                                                            l(2);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                C0467a c0467a7 = this.f32973m;
                                                                int[] iArr = B;
                                                                c0467a7.a((char) iArr[(b9 & Byte.MAX_VALUE) - 32]);
                                                                if ((b10 & 224) != 0) {
                                                                    this.f32973m.a((char) iArr[(b10 & Byte.MAX_VALUE) - 32]);
                                                                }
                                                            }
                                                            z28 = true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                this.f32979s = false;
                                z11 = false;
                                if (!z11) {
                                }
                            }
                        }
                        z10 = false;
                        this.f32978r = z10;
                        if (z10) {
                        }
                        this.f32979s = false;
                        z11 = false;
                        if (!z11) {
                        }
                    }
                }
            } else {
                if (z28) {
                    int i21 = this.f32976p;
                    if (i21 == 1 || i21 == 3) {
                        this.f32974n = j();
                        this.f32983x = this.f33038e;
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // v3.c, g2.d
    /* renamed from: h */
    public final g d() {
        boolean z10;
        g pollFirst;
        g d5 = super.d();
        if (d5 != null) {
            return d5;
        }
        long j10 = this.f32971k;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f32983x;
            if (j11 != -9223372036854775807L && this.f33038e - j11 >= j10) {
                z10 = true;
                if (!z10 && (pollFirst = this.f33035b.pollFirst()) != null) {
                    this.f32974n = Collections.emptyList();
                    this.f32983x = -9223372036854775807L;
                    pollFirst.o(this.f33038e, f(), Long.MAX_VALUE);
                    return pollFirst;
                }
            }
        }
        z10 = false;
        return !z10 ? null : null;
    }

    @Override // v3.c
    public final boolean i() {
        if (this.f32974n != this.f32975o) {
            return true;
        }
        return false;
    }

    public final List<c2.a> j() {
        ArrayList<C0467a> arrayList = this.f32972l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i10 = 2;
        for (int i11 = 0; i11 < size; i11++) {
            c2.a c10 = arrayList.get(i11).c(Integer.MIN_VALUE);
            arrayList2.add(c10);
            if (c10 != null) {
                i10 = Math.min(i10, c10.f7035q);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            c2.a aVar = (c2.a) arrayList2.get(i12);
            if (aVar != null) {
                if (aVar.f7035q != i10) {
                    aVar = arrayList.get(i12).c(i10);
                    aVar.getClass();
                }
                arrayList3.add(aVar);
            }
        }
        return arrayList3;
    }

    public final void k() {
        C0467a c0467a = this.f32973m;
        c0467a.f32990g = this.f32976p;
        c0467a.f32984a.clear();
        c0467a.f32985b.clear();
        c0467a.f32986c.setLength(0);
        c0467a.f32987d = 15;
        c0467a.f32988e = 0;
        c0467a.f32989f = 0;
        ArrayList<C0467a> arrayList = this.f32972l;
        arrayList.clear();
        arrayList.add(this.f32973m);
    }

    public final void l(int i10) {
        int i11 = this.f32976p;
        if (i11 == i10) {
            return;
        }
        this.f32976p = i10;
        if (i10 == 3) {
            int i12 = 0;
            while (true) {
                ArrayList<C0467a> arrayList = this.f32972l;
                if (i12 < arrayList.size()) {
                    arrayList.get(i12).f32990g = i10;
                    i12++;
                } else {
                    return;
                }
            }
        } else {
            k();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.f32974n = Collections.emptyList();
            }
        }
    }

    @Override // v3.c, g2.d
    public final void a() {
    }
}
