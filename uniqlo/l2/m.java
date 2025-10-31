package l2;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import mp.t;
import org.json.JSONObject;
import yb.d2;
import yb.d6;
import yb.i3;
import yb.w0;

/* compiled from: SingleSegmentIndex.java */
/* loaded from: classes.dex */
public final class m implements k2.c, d6 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f22135a;

    public /* synthetic */ m(Object obj) {
        this.f22135a = obj;
    }

    public final void a(int[] iArr, int i10) {
        int[] iArr2;
        int i11;
        int[] iArr3;
        bi.a aVar = (bi.a) this.f22135a;
        bi.b bVar = new bi.b(aVar, iArr);
        int[] iArr4 = new int[i10];
        boolean z10 = true;
        for (int i12 = 0; i12 < i10; i12++) {
            int b9 = bVar.b(aVar.f6819a[aVar.f6825g + i12]);
            iArr4[(i10 - 1) - i12] = b9;
            if (b9 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        bi.b bVar2 = new bi.b(aVar, iArr4);
        bi.b a10 = aVar.a(i10, 1);
        if (a10.f6827b.length - 1 < bVar2.f6827b.length - 1) {
            a10 = bVar2;
            bVar2 = a10;
        }
        bi.b bVar3 = aVar.f6821c;
        bi.b bVar4 = aVar.f6822d;
        while (bVar2.f6827b.length - 1 >= i10 / 2) {
            if (!bVar2.d()) {
                int[] iArr5 = bVar2.f6827b;
                int b10 = aVar.b(bVar2.c(iArr5.length - 1));
                bi.b bVar5 = aVar.f6821c;
                while (true) {
                    iArr3 = a10.f6827b;
                    if (iArr3.length - 1 < iArr5.length - 1 || a10.d()) {
                        break;
                    }
                    int length = (iArr3.length - 1) - (iArr5.length - 1);
                    int c10 = aVar.c(a10.c(iArr3.length - 1), b10);
                    bVar5 = bVar5.a(aVar.a(length, c10));
                    a10 = a10.a(bVar2.g(length, c10));
                }
                bi.b a11 = bVar5.f(bVar4).a(bVar3);
                if (iArr3.length - 1 < iArr5.length - 1) {
                    bi.b bVar6 = a10;
                    a10 = bVar2;
                    bVar2 = bVar6;
                    bVar3 = bVar4;
                    bVar4 = a11;
                } else {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int c11 = bVar4.c(0);
        if (c11 != 0) {
            int b11 = aVar.b(c11);
            bi.b e10 = bVar4.e(b11);
            bi.b e11 = bVar2.e(b11);
            int length2 = e10.f6827b.length - 1;
            if (length2 == 1) {
                iArr2 = new int[]{e10.c(1)};
            } else {
                int[] iArr6 = new int[length2];
                int i13 = 0;
                for (int i14 = 1; i14 < aVar.f6823e && i13 < length2; i14++) {
                    if (e10.b(i14) == 0) {
                        iArr6[i13] = aVar.b(i14);
                        i13++;
                    }
                }
                if (i13 == length2) {
                    iArr2 = iArr6;
                } else {
                    throw new ReedSolomonException("Error locator degree does not match number of roots");
                }
            }
            int length3 = iArr2.length;
            int[] iArr7 = new int[length3];
            for (int i15 = 0; i15 < length3; i15++) {
                int b12 = aVar.b(iArr2[i15]);
                int i16 = 1;
                for (int i17 = 0; i17 < length3; i17++) {
                    if (i15 != i17) {
                        int c12 = aVar.c(iArr2[i17], b12);
                        if ((c12 & 1) == 0) {
                            i11 = c12 | 1;
                        } else {
                            i11 = c12 & (-2);
                        }
                        i16 = aVar.c(i16, i11);
                    }
                }
                int c13 = aVar.c(e11.b(b12), aVar.b(i16));
                iArr7[i15] = c13;
                if (aVar.f6825g != 0) {
                    iArr7[i15] = aVar.c(c13, b12);
                }
            }
            for (int i18 = 0; i18 < iArr2.length; i18++) {
                int length4 = iArr.length - 1;
                int i19 = iArr2[i18];
                if (i19 != 0) {
                    int i20 = length4 - aVar.f6820b[i19];
                    if (i20 >= 0) {
                        iArr[i20] = iArr[i20] ^ iArr7[i18];
                    } else {
                        throw new ReedSolomonException("Bad error location");
                    }
                } else {
                    aVar.getClass();
                    throw new IllegalArgumentException();
                }
            }
            return;
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    @Override // k2.c
    public final long b(long j10) {
        return 0L;
    }

    @Override // yb.d6
    public final void d(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        Object obj = this.f22135a;
        if (isEmpty) {
            i3 i3Var = (i3) obj;
            ((t) i3Var.zzb()).getClass();
            i3Var.y("auto", str2, bundle, true, true, System.currentTimeMillis());
            return;
        }
        ((d2) ((i3) obj).f15764b).getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Override // k2.c
    public final long e(long j10, long j11) {
        return 0L;
    }

    @Override // k2.c
    public final long f(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // k2.c
    public final i g(long j10) {
        return (i) this.f22135a;
    }

    @Override // k2.c
    public final long h(long j10, long j11) {
        return 0L;
    }

    @Override // k2.c
    public final boolean i() {
        return true;
    }

    @Override // k2.c
    public final long j() {
        return 0L;
    }

    @Override // k2.c
    public final long k(long j10) {
        return 1L;
    }

    @Override // k2.c
    public final long l(long j10, long j11) {
        return 1L;
    }

    public final void m(String str, wr.a aVar) {
        ((Map) this.f22135a).put(str, aVar);
    }

    public final JSONObject n() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.f22135a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(xe.g.j(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e10) {
                        e = e10;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        xe.g.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    xe.g.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            xe.g.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            xe.g.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public final boolean o() {
        d2 d2Var = (d2) this.f22135a;
        if (TextUtils.isEmpty(d2Var.f36887b)) {
            w0 w0Var = d2Var.f36894q;
            d2.d(w0Var);
            if (w0Var.q(3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public /* synthetic */ m(d2 d2Var) {
        this.f22135a = d2Var;
    }

    public m() {
        this.f22135a = new LinkedHashMap((int) ((8 / 0.75f) + 1.0f));
    }

    public m(df.d dVar) {
        this.f22135a = new File(dVar.f11951c, "com.crashlytics.settings.json");
    }

    @Override // k2.c
    public final long c(long j10, long j11) {
        return j11;
    }
}
