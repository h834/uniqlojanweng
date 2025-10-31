package yb;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference<String[]> f37238b = new AtomicReference<>();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference<String[]> f37239c = new AtomicReference<>();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference<String[]> f37240d = new AtomicReference<>();

    /* renamed from: a, reason: collision with root package name */
    public final l2.m f37241a;

    public r0(l2.m mVar) {
        this.f37241a = mVar;
    }

    public static String c(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        boolean z10;
        String str2;
        com.google.android.gms.common.internal.r.j(atomicReference);
        if (strArr.length == strArr2.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i10] == null) {
                        strArr3[i10] = strArr2[i10] + "(" + strArr[i10] + ")";
                    }
                    str2 = strArr3[i10];
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Bundle bundle) {
        String valueOf;
        if (bundle == null) {
            return null;
        }
        if (!this.f37241a.o()) {
            return bundle.toString();
        }
        StringBuilder o10 = a0.a.o("Bundle[{");
        for (String str : bundle.keySet()) {
            if (o10.length() != 8) {
                o10.append(", ");
            }
            o10.append(f(str));
            o10.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                valueOf = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                valueOf = e((Object[]) obj);
            } else if (obj instanceof ArrayList) {
                valueOf = e(((ArrayList) obj).toArray());
            } else {
                valueOf = String.valueOf(obj);
            }
            o10.append(valueOf);
        }
        o10.append("}]");
        return o10.toString();
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f37241a.o()) {
            return str;
        }
        return c(str, mp.t.A0, mp.t.f23589y0, f37238b);
    }

    public final String d(z zVar) {
        String a10;
        l2.m mVar = this.f37241a;
        if (!mVar.o()) {
            return zVar.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(zVar.f37458c);
        sb2.append(",name=");
        sb2.append(b(zVar.f37456a));
        sb2.append(",params=");
        y yVar = zVar.f37457b;
        if (yVar == null) {
            a10 = null;
        } else if (!mVar.o()) {
            a10 = yVar.toString();
        } else {
            a10 = a(yVar.Y());
        }
        sb2.append(a10);
        return sb2.toString();
    }

    public final String e(Object[] objArr) {
        String valueOf;
        if (objArr == null) {
            return "[]";
        }
        StringBuilder o10 = a0.a.o("[");
        for (Object obj : objArr) {
            if (obj instanceof Bundle) {
                valueOf = a((Bundle) obj);
            } else {
                valueOf = String.valueOf(obj);
            }
            if (valueOf != null) {
                if (o10.length() != 1) {
                    o10.append(", ");
                }
                o10.append(valueOf);
            }
        }
        o10.append("]");
        return o10.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f37241a.o()) {
            return str;
        }
        return c(str, aj.t.f1130y, aj.t.f1129x, f37239c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f37241a.o()) {
            return str;
        }
        if (str.startsWith("_exp_")) {
            return a0.f.i("experiment_id(", str, ")");
        }
        return c(str, d3.f36904b, d3.f36903a, f37240d);
    }
}
