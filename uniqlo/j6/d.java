package j6;

import android.util.Log;
import androidx.annotation.NonNull;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* compiled from: GifHeaderParser.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f17815b;

    /* renamed from: c, reason: collision with root package name */
    public c f17816c;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17814a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    public int f17817d = 0;

    public final boolean a() {
        if (this.f17816c.f17805b != 0) {
            return true;
        }
        return false;
    }

    @NonNull
    public final c b() {
        boolean z10;
        boolean z11;
        boolean z12;
        byte[] bArr;
        boolean z13;
        if (this.f17815b != null) {
            if (a()) {
                return this.f17816c;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 6; i10++) {
                sb2.append((char) c());
            }
            if (!sb2.toString().startsWith("GIF")) {
                this.f17816c.f17805b = 1;
            } else {
                this.f17816c.f17809f = f();
                this.f17816c.f17810g = f();
                int c10 = c();
                c cVar = this.f17816c;
                if ((c10 & 128) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                cVar.h = z10;
                cVar.f17811i = (int) Math.pow(2.0d, (c10 & 7) + 1);
                this.f17816c.f17812j = c();
                c cVar2 = this.f17816c;
                c();
                cVar2.getClass();
                if (this.f17816c.h && !a()) {
                    c cVar3 = this.f17816c;
                    cVar3.f17804a = e(cVar3.f17811i);
                    c cVar4 = this.f17816c;
                    cVar4.f17813k = cVar4.f17804a[cVar4.f17812j];
                }
            }
            if (!a()) {
                boolean z14 = false;
                while (!z14 && !a() && this.f17816c.f17806c <= Integer.MAX_VALUE) {
                    int c11 = c();
                    if (c11 != 33) {
                        if (c11 != 44) {
                            if (c11 != 59) {
                                this.f17816c.f17805b = 1;
                            } else {
                                z14 = true;
                            }
                        } else {
                            c cVar5 = this.f17816c;
                            if (cVar5.f17807d == null) {
                                cVar5.f17807d = new b();
                            }
                            this.f17816c.f17807d.f17794a = f();
                            this.f17816c.f17807d.f17795b = f();
                            this.f17816c.f17807d.f17796c = f();
                            this.f17816c.f17807d.f17797d = f();
                            int c12 = c();
                            if ((c12 & 128) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            int pow = (int) Math.pow(2.0d, (c12 & 7) + 1);
                            b bVar = this.f17816c.f17807d;
                            if ((c12 & 64) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            bVar.f17798e = z12;
                            if (z11) {
                                bVar.f17803k = e(pow);
                            } else {
                                bVar.f17803k = null;
                            }
                            this.f17816c.f17807d.f17802j = this.f17815b.position();
                            c();
                            g();
                            if (!a()) {
                                c cVar6 = this.f17816c;
                                cVar6.f17806c++;
                                cVar6.f17808e.add(cVar6.f17807d);
                            }
                        }
                    } else {
                        int c13 = c();
                        if (c13 != 1) {
                            if (c13 != 249) {
                                if (c13 != 254) {
                                    if (c13 != 255) {
                                        g();
                                    } else {
                                        d();
                                        StringBuilder sb3 = new StringBuilder();
                                        int i11 = 0;
                                        while (true) {
                                            bArr = this.f17814a;
                                            if (i11 >= 11) {
                                                break;
                                            }
                                            sb3.append((char) bArr[i11]);
                                            i11++;
                                        }
                                        if (sb3.toString().equals("NETSCAPE2.0")) {
                                            do {
                                                d();
                                                if (bArr[0] == 1) {
                                                    byte b9 = bArr[1];
                                                    byte b10 = bArr[2];
                                                    this.f17816c.getClass();
                                                }
                                                if (this.f17817d > 0) {
                                                }
                                            } while (!a());
                                        } else {
                                            g();
                                        }
                                    }
                                } else {
                                    g();
                                }
                            } else {
                                this.f17816c.f17807d = new b();
                                c();
                                int c14 = c();
                                b bVar2 = this.f17816c.f17807d;
                                int i12 = (c14 & 28) >> 2;
                                bVar2.f17800g = i12;
                                if (i12 == 0) {
                                    bVar2.f17800g = 1;
                                }
                                if ((c14 & 1) != 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                bVar2.f17799f = z13;
                                int f10 = f();
                                if (f10 < 2) {
                                    f10 = 10;
                                }
                                b bVar3 = this.f17816c.f17807d;
                                bVar3.f17801i = f10 * 10;
                                bVar3.h = c();
                                c();
                            }
                        } else {
                            g();
                        }
                    }
                }
                c cVar7 = this.f17816c;
                if (cVar7.f17806c < 0) {
                    cVar7.f17805b = 1;
                }
            }
            return this.f17816c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public final int c() {
        try {
            return this.f17815b.get() & 255;
        } catch (Exception unused) {
            this.f17816c.f17805b = 1;
            return 0;
        }
    }

    public final void d() {
        int c10 = c();
        this.f17817d = c10;
        if (c10 > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                try {
                    i11 = this.f17817d;
                    if (i10 < i11) {
                        i11 -= i10;
                        this.f17815b.get(this.f17814a, i10, i11);
                        i10 += i11;
                    } else {
                        return;
                    }
                } catch (Exception e10) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        StringBuilder j10 = androidx.activity.b.j("Error Reading Block n: ", i10, " count: ", i11, " blockSize: ");
                        j10.append(this.f17817d);
                        Log.d("GifHeaderParser", j10.toString(), e10);
                    }
                    this.f17816c.f17805b = 1;
                    return;
                }
            }
        }
    }

    public final int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f17815b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i11 + 1;
                iArr[i11] = ((bArr[i12] & 255) << 16) | (-16777216) | ((bArr[i13] & 255) << 8) | (bArr[i14] & 255);
                i12 = i15;
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f17816c.f17805b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.f17815b.getShort();
    }

    public final void g() {
        int c10;
        do {
            c10 = c();
            this.f17815b.position(Math.min(this.f17815b.position() + c10, this.f17815b.limit()));
        } while (c10 > 0);
    }
}
