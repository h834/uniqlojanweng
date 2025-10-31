package io.objectbox.flatbuffers;

import ag.x;

/* loaded from: classes2.dex */
public final class FlexBuffers {

    /* renamed from: a, reason: collision with root package name */
    public static final up.a f17375a = new up.a(new byte[]{0}, 1);

    /* loaded from: classes2.dex */
    public static class FlexBufferException extends RuntimeException {
        public FlexBufferException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public static class a extends g {

        /* renamed from: e, reason: collision with root package name */
        public static final a f17376e = new a(FlexBuffers.f17375a, 1, 1);

        public a(up.c cVar, int i10, int i11) {
            super(cVar, i10, i11);
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public final StringBuilder a(StringBuilder sb2) {
            sb2.append('\"');
            sb2.append(((up.a) this.f17380a).c(this.f17381b, this.f17389d));
            sb2.append('\"');
            return sb2;
        }

        public final byte[] b() {
            int i10 = this.f17389d;
            byte[] bArr = new byte[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                bArr[i11] = ((up.a) this.f17380a).f32768a[this.f17381b + i11];
            }
            return bArr;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public final String toString() {
            return ((up.a) this.f17380a).c(this.f17381b, this.f17389d);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends e {

        /* renamed from: d, reason: collision with root package name */
        public static final b f17377d = new b(FlexBuffers.f17375a, 0, 0);

        public b(up.c cVar, int i10, int i11) {
            super(cVar, i10, i11);
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public final StringBuilder a(StringBuilder sb2) {
            sb2.append(toString());
            return sb2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar.f17381b != this.f17381b || bVar.f17382c != this.f17382c) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.f17381b ^ this.f17382c;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public final String toString() {
            int i10 = this.f17381b;
            int i11 = i10;
            while (true) {
                up.c cVar = this.f17380a;
                if (((up.a) cVar).f32768a[i11] == 0) {
                    return ((up.a) cVar).c(i10, i11 - i10);
                }
                i11++;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final h f17378a;

        public c(h hVar) {
            this.f17378a = hVar;
        }

        public final b a(int i10) {
            h hVar = this.f17378a;
            if (i10 >= hVar.f17389d) {
                return b.f17377d;
            }
            int i11 = (i10 * hVar.f17382c) + hVar.f17381b;
            up.c cVar = hVar.f17380a;
            return new b(cVar, FlexBuffers.a(cVar, i11, hVar.f17382c), 1);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            int i10 = 0;
            while (true) {
                h hVar = this.f17378a;
                if (i10 < hVar.f17389d) {
                    hVar.b(i10).k(sb2);
                    if (i10 != hVar.f17389d - 1) {
                        sb2.append(", ");
                    }
                    i10++;
                } else {
                    sb2.append("]");
                    return sb2.toString();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends i {

        /* renamed from: f, reason: collision with root package name */
        public static final d f17379f = new d(FlexBuffers.f17375a, 1, 1);

        public d(up.c cVar, int i10, int i11) {
            super(cVar, i10, i11);
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.i, io.objectbox.flatbuffers.FlexBuffers.e
        public final StringBuilder a(StringBuilder sb2) {
            sb2.append("{ ");
            c c10 = c();
            i iVar = new i(this.f17380a, this.f17381b, this.f17382c);
            int i10 = 0;
            while (true) {
                int i11 = this.f17389d;
                if (i10 < i11) {
                    sb2.append('\"');
                    sb2.append(c10.a(i10).toString());
                    sb2.append("\" : ");
                    sb2.append(iVar.b(i10).toString());
                    if (i10 != i11 - 1) {
                        sb2.append(", ");
                    }
                    i10++;
                } else {
                    sb2.append(" }");
                    return sb2;
                }
            }
        }

        public final c c() {
            int i10 = this.f17382c;
            int i11 = this.f17381b - (i10 * 3);
            up.c cVar = this.f17380a;
            return new c(new h(cVar, FlexBuffers.a(cVar, i11, i10), (int) FlexBuffers.c(cVar, i11 + i10, i10), 4));
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final up.c f17380a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17381b;

        /* renamed from: c, reason: collision with root package name */
        public final int f17382c;

        public e(up.c cVar, int i10, int i11) {
            this.f17380a = cVar;
            this.f17381b = i10;
            this.f17382c = i11;
        }

        public abstract StringBuilder a(StringBuilder sb2);

        public String toString() {
            return a(new StringBuilder(128)).toString();
        }
    }

    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: f, reason: collision with root package name */
        public static final f f17383f = new f(FlexBuffers.f17375a, 0, 1, 0);

        /* renamed from: a, reason: collision with root package name */
        public final up.c f17384a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17385b;

        /* renamed from: c, reason: collision with root package name */
        public final int f17386c;

        /* renamed from: d, reason: collision with root package name */
        public final int f17387d;

        /* renamed from: e, reason: collision with root package name */
        public final int f17388e;

        public f(up.c cVar, int i10, int i11, int i12) {
            this(cVar, i10, i11, 1 << (i12 & 3), i12 >> 2);
        }

        public final a a() {
            boolean z10;
            boolean z11 = true;
            int i10 = this.f17388e;
            if (i10 == 25) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (i10 != 5) {
                    z11 = false;
                }
                if (!z11) {
                    return a.f17376e;
                }
            }
            up.c cVar = this.f17384a;
            return new a(cVar, FlexBuffers.a(cVar, this.f17385b, this.f17386c), this.f17387d);
        }

        public final boolean b() {
            boolean z10;
            if (this.f17388e == 26) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (((up.a) this.f17384a).f32768a[this.f17385b] != 0) {
                    return true;
                }
                return false;
            }
            if (h() != 0) {
                return true;
            }
            return false;
        }

        public final double c() {
            int i10 = this.f17386c;
            int i11 = this.f17385b;
            up.c cVar = this.f17384a;
            int i12 = this.f17388e;
            if (i12 == 3) {
                return FlexBuffers.b(cVar, i11, i10);
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 5) {
                        int i13 = this.f17387d;
                        if (i12 != 6) {
                            if (i12 != 7) {
                                if (i12 != 8) {
                                    if (i12 != 10) {
                                        if (i12 != 26) {
                                            return 0.0d;
                                        }
                                    } else {
                                        return i().f17389d;
                                    }
                                } else {
                                    return FlexBuffers.b(cVar, FlexBuffers.a(cVar, i11, i10), i13);
                                }
                            } else {
                                return FlexBuffers.d(cVar, FlexBuffers.a(cVar, i11, i10), i13);
                            }
                        } else {
                            return (int) FlexBuffers.c(cVar, FlexBuffers.a(cVar, i11, i10), i13);
                        }
                    } else {
                        return Double.parseDouble(g());
                    }
                }
                return FlexBuffers.d(cVar, i11, i10);
            }
            return (int) FlexBuffers.c(cVar, i11, i10);
        }

        public final int d() {
            int i10 = this.f17385b;
            up.c cVar = this.f17384a;
            int i11 = this.f17386c;
            int i12 = this.f17388e;
            if (i12 == 1) {
                return (int) FlexBuffers.c(cVar, i10, i11);
            }
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 5) {
                        int i13 = this.f17387d;
                        if (i12 != 6) {
                            if (i12 != 7) {
                                if (i12 != 8) {
                                    if (i12 != 10) {
                                        if (i12 != 26) {
                                            return 0;
                                        }
                                        return (int) FlexBuffers.c(cVar, i10, i11);
                                    }
                                    return i().f17389d;
                                }
                                return (int) FlexBuffers.b(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                            }
                            return (int) FlexBuffers.d(cVar, FlexBuffers.a(cVar, i10, i11), i11);
                        }
                        return (int) FlexBuffers.c(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                    }
                    return Integer.parseInt(g());
                }
                return (int) FlexBuffers.b(cVar, i10, i11);
            }
            return (int) FlexBuffers.d(cVar, i10, i11);
        }

        public final long e() {
            double b9;
            int i10 = this.f17385b;
            up.c cVar = this.f17384a;
            int i11 = this.f17386c;
            int i12 = this.f17388e;
            if (i12 == 1) {
                return FlexBuffers.c(cVar, i10, i11);
            }
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 5) {
                        int i13 = this.f17387d;
                        if (i12 != 6) {
                            if (i12 != 7) {
                                if (i12 != 8) {
                                    if (i12 != 10) {
                                        if (i12 != 26) {
                                            return 0L;
                                        }
                                        return (int) FlexBuffers.c(cVar, i10, i11);
                                    }
                                    return i().f17389d;
                                }
                                b9 = FlexBuffers.b(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                            } else {
                                return FlexBuffers.d(cVar, FlexBuffers.a(cVar, i10, i11), i11);
                            }
                        } else {
                            return FlexBuffers.c(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                        }
                    } else {
                        try {
                            return Long.parseLong(g());
                        } catch (NumberFormatException unused) {
                            return 0L;
                        }
                    }
                } else {
                    b9 = FlexBuffers.b(cVar, i10, i11);
                }
                return (long) b9;
            }
            return FlexBuffers.d(cVar, i10, i11);
        }

        public final d f() {
            boolean z10;
            if (this.f17388e == 9) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                up.c cVar = this.f17384a;
                return new d(cVar, FlexBuffers.a(cVar, this.f17385b, this.f17386c), this.f17387d);
            }
            return d.f17379f;
        }

        public final String g() {
            boolean z10;
            boolean z11 = false;
            int i10 = this.f17388e;
            if (i10 == 5) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = this.f17387d;
            int i12 = this.f17385b;
            up.c cVar = this.f17384a;
            if (z10) {
                int a10 = FlexBuffers.a(cVar, i12, this.f17386c);
                return ((up.a) cVar).c(a10, (int) FlexBuffers.d(cVar, a10 - i11, i11));
            }
            if (i10 == 4) {
                z11 = true;
            }
            if (z11) {
                int a11 = FlexBuffers.a(cVar, i12, i11);
                int i13 = a11;
                while (true) {
                    up.a aVar = (up.a) cVar;
                    if (aVar.f32768a[i13] == 0) {
                        return aVar.c(a11, i13 - a11);
                    }
                    i13++;
                }
            } else {
                return "";
            }
        }

        public final long h() {
            int i10 = this.f17385b;
            up.c cVar = this.f17384a;
            int i11 = this.f17386c;
            int i12 = this.f17388e;
            if (i12 == 2) {
                return FlexBuffers.d(cVar, i10, i11);
            }
            if (i12 != 1) {
                if (i12 != 3) {
                    if (i12 != 10) {
                        if (i12 != 26) {
                            if (i12 != 5) {
                                int i13 = this.f17387d;
                                if (i12 != 6) {
                                    if (i12 != 7) {
                                        if (i12 != 8) {
                                            return 0L;
                                        }
                                        return (long) FlexBuffers.b(cVar, FlexBuffers.a(cVar, i10, i11), i11);
                                    }
                                    return FlexBuffers.d(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                                }
                                return FlexBuffers.c(cVar, FlexBuffers.a(cVar, i10, i11), i13);
                            }
                            return Long.parseLong(g());
                        }
                        return (int) FlexBuffers.c(cVar, i10, i11);
                    }
                    return i().f17389d;
                }
                return (long) FlexBuffers.b(cVar, i10, i11);
            }
            return FlexBuffers.c(cVar, i10, i11);
        }

        public final i i() {
            boolean z10;
            boolean j10 = j();
            int i10 = this.f17387d;
            int i11 = this.f17386c;
            int i12 = this.f17385b;
            up.c cVar = this.f17384a;
            if (j10) {
                return new i(cVar, FlexBuffers.a(cVar, i12, i11), i10);
            }
            int i13 = this.f17388e;
            if (i13 == 15) {
                return new h(cVar, FlexBuffers.a(cVar, i12, i11), i10, 4);
            }
            if ((i13 >= 11 && i13 <= 15) || i13 == 36) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new h(cVar, FlexBuffers.a(cVar, i12, i11), i10, (i13 - 11) + 1);
            }
            return i.f17391e;
        }

        public final boolean j() {
            int i10 = this.f17388e;
            if (i10 != 10 && i10 != 9) {
                return false;
            }
            return true;
        }

        public final StringBuilder k(StringBuilder sb2) {
            boolean z10;
            b bVar;
            int i10 = this.f17388e;
            if (i10 != 36) {
                switch (i10) {
                    case 0:
                        sb2.append("null");
                        return sb2;
                    case 1:
                    case 6:
                        sb2.append(e());
                        return sb2;
                    case 2:
                    case 7:
                        sb2.append(h());
                        return sb2;
                    case 3:
                    case 8:
                        sb2.append(c());
                        return sb2;
                    case 4:
                        if (i10 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            int i11 = this.f17385b;
                            int i12 = this.f17386c;
                            up.c cVar = this.f17384a;
                            bVar = new b(cVar, FlexBuffers.a(cVar, i11, i12), this.f17387d);
                        } else {
                            bVar = b.f17377d;
                        }
                        sb2.append('\"');
                        bVar.a(sb2);
                        sb2.append('\"');
                        return sb2;
                    case 5:
                        sb2.append('\"');
                        sb2.append(g());
                        sb2.append('\"');
                        return sb2;
                    case 9:
                        f().a(sb2);
                        return sb2;
                    case 10:
                        i().a(sb2);
                        return sb2;
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException(x.f("not_implemented:", i10));
                    case 25:
                        a().a(sb2);
                        return sb2;
                    case 26:
                        sb2.append(b());
                        return sb2;
                    default:
                        return sb2;
                }
            }
            sb2.append(i());
            return sb2;
        }

        public final String toString() {
            return k(new StringBuilder(128)).toString();
        }

        public f(up.c cVar, int i10, int i11, int i12, int i13) {
            this.f17384a = cVar;
            this.f17385b = i10;
            this.f17386c = i11;
            this.f17387d = i12;
            this.f17388e = i13;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class g extends e {

        /* renamed from: d, reason: collision with root package name */
        public final int f17389d;

        public g(up.c cVar, int i10, int i11) {
            super(cVar, i10, i11);
            this.f17389d = (int) FlexBuffers.d(cVar, i10 - i11, i11);
        }
    }

    /* loaded from: classes2.dex */
    public static class h extends i {

        /* renamed from: f, reason: collision with root package name */
        public final int f17390f;

        static {
            new h(FlexBuffers.f17375a, 1, 1, 1);
        }

        public h(up.c cVar, int i10, int i11, int i12) {
            super(cVar, i10, i11);
            this.f17390f = i12;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.i
        public final f b(int i10) {
            if (i10 >= this.f17389d) {
                return f.f17383f;
            }
            return new f(this.f17380a, (i10 * this.f17382c) + this.f17381b, this.f17382c, 1, this.f17390f);
        }
    }

    /* loaded from: classes2.dex */
    public static class i extends g {

        /* renamed from: e, reason: collision with root package name */
        public static final i f17391e = new i(FlexBuffers.f17375a, 1, 1);

        public i(up.c cVar, int i10, int i11) {
            super(cVar, i10, i11);
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public StringBuilder a(StringBuilder sb2) {
            sb2.append("[ ");
            int i10 = 0;
            while (true) {
                int i11 = this.f17389d;
                if (i10 < i11) {
                    b(i10).k(sb2);
                    if (i10 != i11 - 1) {
                        sb2.append(", ");
                    }
                    i10++;
                } else {
                    sb2.append(" ]");
                    return sb2;
                }
            }
        }

        public f b(int i10) {
            long j10 = this.f17389d;
            long j11 = i10;
            if (j11 >= j10) {
                return f.f17383f;
            }
            int i11 = this.f17381b;
            int i12 = this.f17382c;
            int i13 = (int) ((j10 * i12) + i11 + j11);
            up.c cVar = this.f17380a;
            return new f(cVar, (i10 * i12) + i11, i12, ((up.a) cVar).f32768a[i13] & 255);
        }
    }

    public static int a(up.c cVar, int i10, int i11) {
        return (int) (i10 - d(cVar, i10, i11));
    }

    public static double b(up.c cVar, int i10, int i11) {
        if (i11 != 4) {
            if (i11 != 8) {
                return -1.0d;
            }
            return Double.longBitsToDouble(((up.a) cVar).b(i10));
        }
        return Float.intBitsToFloat(((up.a) cVar).a(i10));
    }

    public static long c(up.c cVar, int i10, int i11) {
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 4) {
                    if (i11 != 8) {
                        return -1L;
                    }
                    return ((up.a) cVar).b(i10);
                }
                return ((up.a) cVar).a(i10);
            }
            byte[] bArr = ((up.a) cVar).f32768a;
            return (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
        }
        return ((up.a) cVar).f32768a[i10];
    }

    public static long d(up.c cVar, int i10, int i11) {
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 4) {
                    if (i11 != 8) {
                        return -1L;
                    }
                    return ((up.a) cVar).b(i10);
                }
                return ((up.a) cVar).a(i10) & 4294967295L;
            }
            byte[] bArr = ((up.a) cVar).f32768a;
            return ((short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8))) & 65535;
        }
        return ((up.a) cVar).f32768a[i10] & 255;
    }

    public static int e(int i10, int i11) {
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        return 0;
                    }
                    return (i10 - 1) + 22;
                }
                return (i10 - 1) + 19;
            }
            return (i10 - 1) + 16;
        }
        return (i10 - 1) + 11;
    }
}
