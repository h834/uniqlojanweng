package yb;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class z2 {

    /* renamed from: c, reason: collision with root package name */
    public static final z2 f37463c = new z2(100);

    /* renamed from: a, reason: collision with root package name */
    public final EnumMap<a, c3> f37464a;

    /* renamed from: b, reason: collision with root package name */
    public final int f37465b;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
    /* loaded from: classes.dex */
    public enum a {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        a(String str) {
            this.zze = str;
        }
    }

    public z2(EnumMap<a, c3> enumMap, int i10) {
        EnumMap<a, c3> enumMap2 = new EnumMap<>((Class<a>) a.class);
        this.f37464a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f37465b = i10;
    }

    public static char a(c3 c3Var) {
        if (c3Var != null) {
            int ordinal = c3Var.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return '1';
                    }
                    return '-';
                }
                return '0';
            }
            return '+';
        }
        return '-';
    }

    public static String b(int i10) {
        if (i10 != -30) {
            if (i10 != -20) {
                if (i10 != -10) {
                    if (i10 != 0) {
                        if (i10 != 30) {
                            if (i10 != 90) {
                                if (i10 != 100) {
                                    return "OTHER";
                                }
                                return "UNKNOWN";
                            }
                            return "REMOTE_CONFIG";
                        }
                        return "1P_INIT";
                    }
                    return "1P_API";
                }
                return "MANIFEST";
            }
            return "API";
        }
        return "TCF";
    }

    public static z2 c(int i10, Bundle bundle) {
        a[] aVarArr;
        if (bundle == null) {
            return new z2(i10);
        }
        EnumMap enumMap = new EnumMap(a.class);
        aVarArr = b3.STORAGE.zzd;
        for (a aVar : aVarArr) {
            enumMap.put((EnumMap) aVar, (a) h(bundle.getString(aVar.zze)));
        }
        return new z2(enumMap, i10);
    }

    public static z2 d(int i10, String str) {
        EnumMap enumMap = new EnumMap(a.class);
        if (str == null) {
            str = "";
        }
        a[] zza = b3.STORAGE.zza();
        for (int i11 = 0; i11 < zza.length; i11++) {
            a aVar = zza[i11];
            int i12 = i11 + 2;
            if (i12 < str.length()) {
                enumMap.put((EnumMap) aVar, (a) f(str.charAt(i12)));
            } else {
                enumMap.put((EnumMap) aVar, (a) c3.UNINITIALIZED);
            }
        }
        return new z2(enumMap, i10);
    }

    public static c3 f(char c10) {
        if (c10 != '+') {
            if (c10 != '0') {
                if (c10 != '1') {
                    return c3.UNINITIALIZED;
                }
                return c3.GRANTED;
            }
            return c3.DENIED;
        }
        return c3.POLICY;
    }

    public static c3 g(Boolean bool) {
        if (bool == null) {
            return c3.UNINITIALIZED;
        }
        if (bool.booleanValue()) {
            return c3.GRANTED;
        }
        return c3.DENIED;
    }

    public static c3 h(String str) {
        if (str == null) {
            return c3.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return c3.GRANTED;
        }
        if (str.equals("denied")) {
            return c3.DENIED;
        }
        return c3.UNINITIALIZED;
    }

    public static boolean i(int i10, int i11) {
        boolean z10;
        if ((i10 == -20 && i11 == -30) || ((i10 == -30 && i11 == -20) || i10 == i11)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && i10 >= i11) {
            return false;
        }
        return true;
    }

    public static z2 k(String str) {
        return d(100, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z2 e(z2 z2Var) {
        a[] aVarArr;
        EnumMap enumMap = new EnumMap(a.class);
        aVarArr = b3.STORAGE.zzd;
        for (a aVar : aVarArr) {
            c3 c3Var = this.f37464a.get(aVar);
            c3 c3Var2 = z2Var.f37464a.get(aVar);
            if (c3Var != null) {
                if (c3Var2 != null) {
                    c3 c3Var3 = c3.UNINITIALIZED;
                    if (c3Var != c3Var3) {
                        if (c3Var2 != c3Var3) {
                            c3 c3Var4 = c3.POLICY;
                            if (c3Var != c3Var4) {
                                if (c3Var2 != c3Var4) {
                                    c3 c3Var5 = c3.DENIED;
                                    c3Var = (c3Var == c3Var5 || c3Var2 == c3Var5) ? c3Var5 : c3.GRANTED;
                                }
                            }
                        }
                    }
                }
                if (c3Var == null) {
                    enumMap.put((EnumMap) aVar, (a) c3Var);
                }
            }
            c3Var = c3Var2;
            if (c3Var == null) {
            }
        }
        return new z2(enumMap, 100);
    }

    public final boolean equals(Object obj) {
        a[] aVarArr;
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        aVarArr = b3.STORAGE.zzd;
        for (a aVar : aVarArr) {
            if (this.f37464a.get(aVar) != z2Var.f37464a.get(aVar)) {
                return false;
            }
        }
        if (this.f37465b != z2Var.f37465b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = this.f37465b * 17;
        Iterator<c3> it = this.f37464a.values().iterator();
        while (it.hasNext()) {
            i10 = (i10 * 31) + it.next().hashCode();
        }
        return i10;
    }

    public final boolean j(a aVar) {
        if (this.f37464a.get(aVar) == c3.DENIED) {
            return false;
        }
        return true;
    }

    public final z2 l(z2 z2Var) {
        a[] aVarArr;
        EnumMap enumMap = new EnumMap(a.class);
        aVarArr = b3.STORAGE.zzd;
        for (a aVar : aVarArr) {
            c3 c3Var = this.f37464a.get(aVar);
            if (c3Var == c3.UNINITIALIZED) {
                c3Var = z2Var.f37464a.get(aVar);
            }
            if (c3Var != null) {
                enumMap.put((EnumMap) aVar, (a) c3Var);
            }
        }
        return new z2(enumMap, this.f37465b);
    }

    public final boolean m(z2 z2Var, a... aVarArr) {
        for (a aVar : aVarArr) {
            c3 c3Var = this.f37464a.get(aVar);
            c3 c3Var2 = z2Var.f37464a.get(aVar);
            c3 c3Var3 = c3.DENIED;
            if (c3Var == c3Var3 && c3Var2 != c3Var3) {
                return true;
            }
        }
        return false;
    }

    public final String n() {
        int ordinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : b3.STORAGE.zza()) {
            c3 c3Var = this.f37464a.get(aVar);
            char c10 = '-';
            if (c3Var != null && (ordinal = c3Var.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                        }
                    } else {
                        c10 = '0';
                    }
                }
                c10 = '1';
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final String o() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : b3.STORAGE.zza()) {
            sb2.append(a(this.f37464a.get(aVar)));
        }
        return sb2.toString();
    }

    public final boolean p() {
        return j(a.AD_STORAGE);
    }

    public final boolean q() {
        return j(a.ANALYTICS_STORAGE);
    }

    public final boolean r() {
        Iterator<c3> it = this.f37464a.values().iterator();
        while (it.hasNext()) {
            if (it.next() != c3.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        a[] aVarArr;
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(b(this.f37465b));
        aVarArr = b3.STORAGE.zzd;
        for (a aVar : aVarArr) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            c3 c3Var = this.f37464a.get(aVar);
            if (c3Var == null) {
                c3Var = c3.UNINITIALIZED;
            }
            sb2.append(c3Var);
        }
        return sb2.toString();
    }

    public z2(int i10) {
        EnumMap<a, c3> enumMap = new EnumMap<>((Class<a>) a.class);
        this.f37464a = enumMap;
        enumMap.put((EnumMap<a, c3>) a.AD_STORAGE, (a) g(null));
        enumMap.put((EnumMap<a, c3>) a.ANALYTICS_STORAGE, (a) g(null));
        this.f37465b = i10;
    }
}
