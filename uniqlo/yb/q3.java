package yb;

import android.util.SparseArray;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.gson.JsonIOException;
import com.google.zxing.NotFoundException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import okhttp3.ResponseBody;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public class q3 implements rt.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37224a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f37225b;

    /* renamed from: c, reason: collision with root package name */
    public Object f37226c;

    public /* synthetic */ q3(int i10, Object obj, Object obj2) {
        this.f37224a = i10;
        this.f37225b = obj;
        this.f37226c = obj2;
    }

    @Override // rt.f
    public final Object a(Object obj) {
        ResponseBody responseBody = (ResponseBody) obj;
        jh.h hVar = (jh.h) this.f37225b;
        Reader charStream = responseBody.charStream();
        hVar.getClass();
        ph.a aVar = new ph.a(charStream);
        aVar.f27494b = hVar.f18050k;
        try {
            Object a10 = ((jh.w) this.f37226c).a(aVar);
            if (aVar.O0() == ph.b.END_DOCUMENT) {
                return a10;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }

    public final float b(si.c cVar, si.c cVar2) {
        int i10 = (int) cVar.f30824a;
        int i11 = (int) cVar.f30825b;
        int i12 = (int) cVar2.f30824a;
        int i13 = (int) cVar2.f30825b;
        float j10 = j(i10, i11, i12, i13);
        float j11 = j((int) cVar2.f30824a, i13, (int) cVar.f30824a, i11);
        if (Float.isNaN(j10)) {
            return j11 / 7.0f;
        }
        if (Float.isNaN(j11)) {
            return j10 / 7.0f;
        }
        return (j10 + j11) / 14.0f;
    }

    public final void c(int[] iArr, int i10) {
        int[] iArr2;
        if (i10 != 0) {
            int length = iArr.length - i10;
            if (length > 0) {
                int size = ((List) this.f37226c).size();
                Object obj = this.f37225b;
                if (i10 >= size) {
                    List list = (List) this.f37226c;
                    bi.b bVar = (bi.b) list.get(list.size() - 1);
                    for (int size2 = ((List) this.f37226c).size(); size2 <= i10; size2++) {
                        bi.a aVar = (bi.a) obj;
                        bVar = bVar.f(new bi.b(aVar, new int[]{1, aVar.f6819a[(size2 - 1) + aVar.f6825g]}));
                        ((List) this.f37226c).add(bVar);
                    }
                }
                bi.b bVar2 = (bi.b) ((List) this.f37226c).get(i10);
                int[] iArr3 = new int[length];
                System.arraycopy(iArr, 0, iArr3, 0, length);
                bi.b g4 = new bi.b((bi.a) obj, iArr3).g(i10, 1);
                g4.getClass();
                bi.a aVar2 = bVar2.f6826a;
                bi.a aVar3 = g4.f6826a;
                if (aVar3.equals(aVar2)) {
                    if (!bVar2.d()) {
                        int[] iArr4 = bVar2.f6827b;
                        int b9 = aVar3.b(bVar2.c(iArr4.length - 1));
                        bi.b bVar3 = aVar3.f6821c;
                        while (true) {
                            iArr2 = g4.f6827b;
                            if (iArr2.length - 1 < iArr4.length - 1 || g4.d()) {
                                break;
                            }
                            int length2 = (iArr2.length - 1) - (iArr4.length - 1);
                            int c10 = aVar3.c(g4.c(iArr2.length - 1), b9);
                            bi.b g10 = bVar2.g(length2, c10);
                            bVar3 = bVar3.a(aVar3.a(length2, c10));
                            g4 = g4.a(g10);
                        }
                        int length3 = i10 - iArr2.length;
                        for (int i11 = 0; i11 < length3; i11++) {
                            iArr[length + i11] = 0;
                        }
                        System.arraycopy(iArr2, 0, iArr, length + length3, iArr2.length);
                        return;
                    }
                    throw new IllegalArgumentException("Divide by 0");
                }
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }

    public final si.a d(float f10, float f11, int i10, int i11) {
        int i12;
        zh.b bVar;
        si.a b9;
        si.a b10;
        int i13 = (int) (f11 * f10);
        int max = Math.max(0, i10 - i13);
        zh.b bVar2 = (zh.b) this.f37225b;
        int min = Math.min(bVar2.f38384a - 1, i10 + i13) - max;
        float f12 = 3.0f * f10;
        if (min >= f12) {
            int max2 = Math.max(0, i11 - i13);
            int min2 = Math.min(bVar2.f38385b - 1, i11 + i13) - max2;
            if (min2 >= f12) {
                si.b bVar3 = new si.b(bVar2, max, max2, min, min2, f10, (sh.n) this.f37226c);
                int i14 = bVar3.f30831e;
                int i15 = bVar3.f30829c;
                int i16 = i14 + i15;
                int i17 = bVar3.f30832f;
                int i18 = (i17 / 2) + bVar3.f30830d;
                int[] iArr = new int[3];
                for (int i19 = 0; i19 < i17; i19++) {
                    if ((i19 & 1) == 0) {
                        i12 = (i19 + 1) / 2;
                    } else {
                        i12 = -((i19 + 1) / 2);
                    }
                    int i20 = i12 + i18;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i21 = i15;
                    while (true) {
                        bVar = bVar3.f30827a;
                        if (i21 >= i16 || bVar.c(i21, i20)) {
                            break;
                        }
                        i21++;
                    }
                    int i22 = 0;
                    while (i21 < i16) {
                        if (bVar.c(i21, i20)) {
                            if (i22 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i22 == 2) {
                                if (!bVar3.a(iArr) || (b10 = bVar3.b(i20, i21, iArr)) == null) {
                                    iArr[0] = iArr[2];
                                    iArr[1] = 1;
                                    iArr[2] = 0;
                                    i22 = 1;
                                } else {
                                    return b10;
                                }
                            } else {
                                i22++;
                                iArr[i22] = iArr[i22] + 1;
                            }
                        } else {
                            if (i22 == 1) {
                                i22++;
                            }
                            iArr[i22] = iArr[i22] + 1;
                        }
                        i21++;
                    }
                    if (bVar3.a(iArr) && (b9 = bVar3.b(i20, i16, iArr)) != null) {
                        return b9;
                    }
                }
                ArrayList arrayList = bVar3.f30828b;
                if (!arrayList.isEmpty()) {
                    return (si.a) arrayList.get(0);
                }
                throw NotFoundException.f10502c;
            }
            throw NotFoundException.f10502c;
        }
        throw NotFoundException.f10502c;
    }

    public final zh.b e() {
        if (((zh.b) this.f37226c) == null) {
            this.f37226c = ((o6.c) this.f37225b).d();
        }
        return (zh.b) this.f37226c;
    }

    public final mi.d f(int i10) {
        mi.d dVar;
        mi.d dVar2;
        mi.d dVar3 = ((mi.d[]) this.f37226c)[g(i10)];
        if (dVar3 != null) {
            return dVar3;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int g4 = g(i10) - i11;
            if (g4 >= 0 && (dVar2 = ((mi.d[]) this.f37226c)[g4]) != null) {
                return dVar2;
            }
            int g10 = g(i10) + i11;
            mi.d[] dVarArr = (mi.d[]) this.f37226c;
            if (g10 < dVarArr.length && (dVar = dVarArr[g10]) != null) {
                return dVar;
            }
        }
        return null;
    }

    public final int g(int i10) {
        return i10 - ((mi.c) this.f37225b).h;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Throwable th2) {
        int i10;
        int i11;
        ((i3) this.f37226c).i();
        i3 i3Var = (i3) this.f37226c;
        int i12 = 0;
        i3Var.f37011r = false;
        if (!i3Var.e().v(null, b0.M0)) {
            ((i3) this.f37226c).M();
            ((i3) this.f37226c).zzj().f37404i.b("registerTriggerAsync failed with throwable", th2);
            return;
        }
        if (((i3) this.f37226c).e().v(null, b0.K0)) {
            i3 i3Var2 = (i3) this.f37226c;
            String message = th2.getMessage();
            i3Var2.f37014v = false;
            if (message != null) {
                if (!(th2 instanceof IllegalStateException) && !message.contains("garbage collected") && !th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                    if ((th2 instanceof SecurityException) && !message.endsWith("READ_DEVICE_CONFIG")) {
                        i10 = 3;
                    }
                } else {
                    if (message.contains("Background")) {
                        i3Var2.f37014v = true;
                    }
                    i10 = 1;
                }
                i11 = i10 - 1;
                Object obj = this.f37225b;
                if (i11 == 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            ((i3) this.f37226c).zzj().f37404i.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", w0.o(((i3) this.f37226c).j().s()), th2);
                            k();
                            i3 i3Var3 = (i3) this.f37226c;
                            i3Var3.f37012s = 1;
                            i3Var3.M();
                            return;
                        }
                        return;
                    }
                    ((i3) this.f37226c).H().add((m5) obj);
                    i3 i3Var4 = (i3) this.f37226c;
                    if (i3Var4.f37012s > 32) {
                        i3Var4.f37012s = 1;
                        i3Var4.zzj().f37407r.c("registerTriggerAsync failed. May try later. App ID, throwable", w0.o(((i3) this.f37226c).j().s()), w0.o(th2.toString()));
                        return;
                    }
                    i3Var4.zzj().f37407r.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", w0.o(((i3) this.f37226c).j().s()), w0.o(String.valueOf(((i3) this.f37226c).f37012s)), w0.o(th2.toString()));
                    i3 i3Var5 = (i3) this.f37226c;
                    int i13 = i3Var5.f37012s;
                    if (i3Var5.f37013t == null) {
                        i3Var5.f37013t = new p3(i3Var5, (d2) i3Var5.f15764b, i12);
                    }
                    i3Var5.f37013t.b(i13 * CloseCodes.NORMAL_CLOSURE);
                    ((i3) this.f37226c).f37012s <<= 1;
                    return;
                }
                ((i3) this.f37226c).zzj().f37407r.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", w0.o(((i3) this.f37226c).j().s()), w0.o(th2.toString()));
                i3 i3Var6 = (i3) this.f37226c;
                i3Var6.f37012s = 1;
                i3Var6.H().add((m5) obj);
                return;
            }
        }
        i10 = 2;
        i11 = i10 - 1;
        Object obj2 = this.f37225b;
        if (i11 == 0) {
        }
    }

    public final float i(int i10, int i11, int i12, int i13) {
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        q3 q3Var;
        int i24;
        int i25 = 1;
        if (Math.abs(i13 - i11) > Math.abs(i12 - i10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int abs = Math.abs(i16 - i14);
        int i26 = i17 - i15;
        int abs2 = Math.abs(i26);
        int i27 = 2;
        int i28 = (-abs) / 2;
        int i29 = -1;
        if (i14 < i16) {
            i18 = 1;
        } else {
            i18 = -1;
        }
        if (i15 < i17) {
            i29 = 1;
        }
        int i30 = i16 + i18;
        int i31 = i14;
        int i32 = i15;
        int i33 = 0;
        while (true) {
            if (i31 != i30) {
                if (z10) {
                    i22 = i32;
                } else {
                    i22 = i31;
                }
                boolean z11 = z10;
                if (z10) {
                    i23 = i31;
                } else {
                    i23 = i32;
                }
                if (i33 == i25) {
                    i19 = i30;
                    i20 = i26;
                    i24 = i25;
                    q3Var = this;
                } else {
                    q3Var = this;
                    i19 = i30;
                    i20 = i26;
                    i24 = 0;
                }
                if (i24 == ((zh.b) q3Var.f37225b).c(i22, i23)) {
                    if (i33 == 2) {
                        double d5 = i31 - i14;
                        double d10 = i32 - i15;
                        return (float) Math.sqrt((d10 * d10) + (d5 * d5));
                    }
                    i33++;
                }
                i28 += abs2;
                if (i28 > 0) {
                    if (i32 != i17) {
                        i32 += i29;
                        i28 -= abs;
                    } else {
                        i21 = 2;
                        break;
                    }
                }
                i31 += i18;
                i26 = i20;
                i30 = i19;
                z10 = z11;
                i25 = 1;
                i27 = 2;
            } else {
                i19 = i30;
                i20 = i26;
                i21 = i27;
                break;
            }
        }
        if (i33 == i21) {
            double d11 = i19 - i14;
            double d12 = i20;
            return (float) Math.sqrt((d12 * d12) + (d11 * d11));
        }
        return Float.NaN;
    }

    public final float j(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float i14 = i(i10, i11, i12, i13);
        int i15 = i10 - (i12 - i10);
        int i16 = 0;
        Object obj = this.f37225b;
        if (i15 < 0) {
            f10 = i10 / (i10 - i15);
            i15 = 0;
        } else if (i15 >= ((zh.b) obj).f38384a) {
            f10 = ((((zh.b) obj).f38384a - 1) - i10) / (i15 - i10);
            i15 = ((zh.b) obj).f38384a - 1;
        } else {
            f10 = 1.0f;
        }
        float f12 = i11;
        int i17 = (int) (f12 - ((i13 - i11) * f10));
        if (i17 < 0) {
            f11 = f12 / (i11 - i17);
        } else if (i17 >= ((zh.b) obj).f38385b) {
            f11 = ((((zh.b) obj).f38385b - 1) - i11) / (i17 - i11);
            i16 = ((zh.b) obj).f38385b - 1;
        } else {
            i16 = i17;
            f11 = 1.0f;
        }
        return (i(i10, i11, (int) (((i15 - i10) * f11) + i10), i16) + i14) - 1.0f;
    }

    public final void k() {
        SparseArray<Long> u = ((i3) this.f37226c).g().u();
        Object obj = this.f37225b;
        u.put(((m5) obj).f37153c, Long.valueOf(((m5) obj).f37152b));
        ((i3) this.f37226c).g().m(u);
    }

    public String toString() {
        switch (this.f37224a) {
            case 1:
                try {
                    return e().toString();
                } catch (NotFoundException unused) {
                    return "";
                }
            case 4:
                Formatter formatter = new Formatter();
                try {
                    int i10 = 0;
                    for (mi.d dVar : (mi.d[]) this.f37226c) {
                        if (dVar == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                            i10++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(dVar.f23216e), Integer.valueOf(dVar.f23215d));
                            i10++;
                        }
                    }
                    String formatter2 = formatter.toString();
                    formatter.close();
                    return formatter2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            formatter.close();
                        } catch (Throwable th4) {
                            th2.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            default:
                return super.toString();
        }
    }

    public q3(i3 i3Var, m5 m5Var) {
        this.f37224a = 0;
        this.f37225b = m5Var;
        this.f37226c = i3Var;
    }

    public q3(mi.c cVar) {
        this.f37224a = 4;
        this.f37225b = new mi.c(cVar);
        this.f37226c = new mi.d[(cVar.f23211i - cVar.h) + 1];
    }

    public q3(bi.a aVar) {
        this.f37224a = 3;
        this.f37225b = aVar;
        ArrayList arrayList = new ArrayList();
        this.f37226c = arrayList;
        arrayList.add(new bi.b(aVar, new int[]{1}));
    }

    public q3(o6.c cVar) {
        this.f37224a = 1;
        if (cVar != null) {
            this.f37225b = cVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public q3(zh.b bVar) {
        this.f37224a = 5;
        this.f37225b = bVar;
    }
}
