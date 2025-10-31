package io.objectbox;

import ac.g;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: ModelBuilder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final up.b f17334a = new up.b();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f17335b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public Integer f17336c;

    /* renamed from: d, reason: collision with root package name */
    public Long f17337d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f17338e;

    /* renamed from: f, reason: collision with root package name */
    public Long f17339f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f17340g;
    public Long h;

    /* compiled from: ModelBuilder.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f17341a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f17342b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList f17343c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        public Integer f17344d;

        /* renamed from: e, reason: collision with root package name */
        public Long f17345e;

        /* renamed from: f, reason: collision with root package name */
        public Integer f17346f;

        /* renamed from: g, reason: collision with root package name */
        public Integer f17347g;
        public Long h;

        /* renamed from: i, reason: collision with root package name */
        public b f17348i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f17349j;

        public a(String str) {
            this.f17341a = str;
        }

        public final void a() {
            b bVar = this.f17348i;
            if (bVar != null) {
                ArrayList arrayList = this.f17342b;
                bVar.a();
                bVar.f17355e = true;
                d dVar = d.this;
                dVar.f17334a.k(9);
                up.b bVar2 = dVar.f17334a;
                bVar2.b(1, bVar.f17353c);
                int i10 = bVar.f17354d;
                if (i10 != 0) {
                    bVar2.b(5, i10);
                }
                int i11 = bVar.f17352b;
                if (i11 != 0) {
                    bVar2.b(6, i11);
                }
                int i12 = bVar.f17357g;
                if (i12 != 0) {
                    bVar2.d(0, g.l(bVar2, i12, bVar.h));
                }
                int i13 = bVar.f17358i;
                if (i13 != 0) {
                    bVar2.d(4, g.l(bVar2, i13, bVar.f17359j));
                }
                short s10 = (short) bVar.f17351a;
                if (bVar2.f32780l || s10 != 0) {
                    bVar2.c(s10);
                    bVar2.j(2);
                }
                int i14 = bVar.f17356f;
                if (i14 != 0) {
                    bVar2.a(3, i14);
                }
                arrayList.add(Integer.valueOf(bVar2.f()));
                this.f17348i = null;
            }
        }

        public final void b() {
            if (!this.f17349j) {
            } else {
                throw new IllegalStateException("Already finished");
            }
        }

        public final void c() {
            int a10;
            b();
            a();
            this.f17349j = true;
            d dVar = d.this;
            int e10 = dVar.f17334a.e(this.f17341a);
            int a11 = dVar.a(this.f17342b);
            ArrayList arrayList = this.f17343c;
            if (arrayList.isEmpty()) {
                a10 = 0;
            } else {
                a10 = dVar.a(arrayList);
            }
            up.b bVar = dVar.f17334a;
            bVar.k(7);
            bVar.b(1, e10);
            bVar.b(2, a11);
            if (a10 != 0) {
                bVar.b(4, a10);
            }
            if (this.f17344d != null && this.f17345e != null) {
                bVar.d(0, g.l(bVar, r0.intValue(), this.f17345e.longValue()));
            }
            if (this.f17347g != null) {
                bVar.d(3, g.l(bVar, r0.intValue(), this.h.longValue()));
            }
            if (this.f17346f != null) {
                bVar.a(5, r0.intValue());
            }
            dVar.f17335b.add(Integer.valueOf(bVar.f()));
        }

        public final void d(int i10, long j10) {
            b();
            this.f17344d = Integer.valueOf(i10);
            this.f17345e = Long.valueOf(j10);
        }

        public final void e(int i10, long j10) {
            b();
            this.f17347g = Integer.valueOf(i10);
            this.h = Long.valueOf(j10);
        }

        public final b f(String str, int i10, String str2, String str3) {
            b();
            a();
            b bVar = new b(str, str2, str3, i10);
            this.f17348i = bVar;
            return bVar;
        }
    }

    /* compiled from: ModelBuilder.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f17351a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17352b;

        /* renamed from: c, reason: collision with root package name */
        public final int f17353c;

        /* renamed from: d, reason: collision with root package name */
        public final int f17354d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f17355e;

        /* renamed from: f, reason: collision with root package name */
        public int f17356f;

        /* renamed from: g, reason: collision with root package name */
        public int f17357g;
        public long h;

        /* renamed from: i, reason: collision with root package name */
        public int f17358i;

        /* renamed from: j, reason: collision with root package name */
        public long f17359j;

        public b(String str, String str2, String str3, int i10) {
            int i11;
            this.f17351a = i10;
            this.f17353c = d.this.f17334a.e(str);
            up.b bVar = d.this.f17334a;
            if (str2 != null) {
                i11 = bVar.e(str2);
            } else {
                i11 = 0;
            }
            this.f17354d = i11;
            this.f17352b = str3 != null ? bVar.e(str3) : 0;
        }

        public final void a() {
            if (!this.f17355e) {
            } else {
                throw new IllegalStateException("Already finished");
            }
        }

        public final void b(int i10) {
            a();
            this.f17356f = i10;
        }

        public final void c(int i10, long j10) {
            a();
            this.f17357g = i10;
            this.h = j10;
        }
    }

    public final int a(ArrayList arrayList) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        up.b bVar = this.f17334a;
        boolean z10 = bVar.f32775f;
        if (!z10) {
            if (!z10) {
                bVar.f32779k = size;
                int i11 = 4 * size;
                bVar.h(4, i11);
                bVar.h(4, i11);
                bVar.f32775f = true;
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    int i12 = iArr[size];
                    bVar.h(4, 0);
                    int g4 = (bVar.g() - i12) + 4;
                    ByteBuffer byteBuffer = bVar.f32770a;
                    int i13 = bVar.f32771b - 4;
                    bVar.f32771b = i13;
                    byteBuffer.putInt(i13, g4);
                }
                if (bVar.f32775f) {
                    bVar.f32775f = false;
                    int i14 = bVar.f32779k;
                    ByteBuffer byteBuffer2 = bVar.f32770a;
                    int i15 = bVar.f32771b - 4;
                    bVar.f32771b = i15;
                    byteBuffer2.putInt(i15, i14);
                    return bVar.g();
                }
                throw new AssertionError("FlatBuffers: endVector called without startVector");
            }
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }
}
