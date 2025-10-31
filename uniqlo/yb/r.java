package yb;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Objects;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: f, reason: collision with root package name */
    public static final r f37232f = new r((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a, reason: collision with root package name */
    public final int f37233a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37234b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f37235c;

    /* renamed from: d, reason: collision with root package name */
    public final String f37236d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumMap<z2.a, c3> f37237e;

    public r() {
        throw null;
    }

    public r(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap<z2.a, c3> enumMap = new EnumMap<>((Class<z2.a>) z2.a.class);
        this.f37237e = enumMap;
        enumMap.put((EnumMap<z2.a, c3>) z2.a.AD_USER_DATA, (z2.a) z2.g(bool));
        this.f37233a = i10;
        this.f37234b = f();
        this.f37235c = bool2;
        this.f37236d = str;
    }

    public static Boolean a(Bundle bundle) {
        c3 h;
        if (bundle == null || (h = z2.h(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i10 = u.f37319a[h.ordinal()];
        if (i10 != 3) {
            if (i10 != 4) {
                return null;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static r b(int i10, Bundle bundle) {
        Boolean bool = null;
        if (bundle == null) {
            return new r((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(z2.a.class);
        for (z2.a aVar : b3.DMA.zza()) {
            enumMap.put((EnumMap) aVar, (z2.a) z2.h(bundle.getString(aVar.zze)));
        }
        if (bundle.containsKey("is_dma_region")) {
            bool = Boolean.valueOf(bundle.getString("is_dma_region"));
        }
        return new r((EnumMap<z2.a, c3>) enumMap, i10, bool, bundle.getString("cps_display_str"));
    }

    public static r c(String str) {
        if (str != null && str.length() > 0) {
            String[] split = str.split(":");
            int parseInt = Integer.parseInt(split[0]);
            EnumMap enumMap = new EnumMap(z2.a.class);
            z2.a[] zza = b3.DMA.zza();
            int length = zza.length;
            int i10 = 1;
            int i11 = 0;
            while (i11 < length) {
                enumMap.put((EnumMap) zza[i11], (z2.a) z2.f(split[i10].charAt(0)));
                i11++;
                i10++;
            }
            return new r((EnumMap<z2.a, c3>) enumMap, parseInt, (Boolean) null, (String) null);
        }
        return f37232f;
    }

    public final c3 d() {
        c3 c3Var = this.f37237e.get(z2.a.AD_USER_DATA);
        if (c3Var == null) {
            return c3.UNINITIALIZED;
        }
        return c3Var;
    }

    public final boolean e() {
        Iterator<c3> it = this.f37237e.values().iterator();
        while (it.hasNext()) {
            if (it.next() != c3.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (!this.f37234b.equalsIgnoreCase(rVar.f37234b) || !Objects.equals(this.f37235c, rVar.f37235c)) {
            return false;
        }
        return Objects.equals(this.f37236d, rVar.f37236d);
    }

    public final String f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37233a);
        for (z2.a aVar : b3.DMA.zza()) {
            sb2.append(":");
            sb2.append(z2.a(this.f37237e.get(aVar)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int i10;
        int hashCode;
        Boolean bool = this.f37235c;
        if (bool == null) {
            i10 = 3;
        } else if (bool == Boolean.TRUE) {
            i10 = 7;
        } else {
            i10 = 13;
        }
        String str = this.f37236d;
        if (str == null) {
            hashCode = 17;
        } else {
            hashCode = str.hashCode();
        }
        return (hashCode * 137) + (i10 * 29) + this.f37234b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(z2.b(this.f37233a));
        for (z2.a aVar : b3.DMA.zza()) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            c3 c3Var = this.f37237e.get(aVar);
            if (c3Var == null) {
                sb2.append("uninitialized");
            } else {
                int i10 = u.f37319a[c3Var.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                sb2.append("granted");
                            }
                        } else {
                            sb2.append("denied");
                        }
                    } else {
                        sb2.append("eu_consent_policy");
                    }
                } else {
                    sb2.append("uninitialized");
                }
            }
        }
        Boolean bool = this.f37235c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f37236d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public r(EnumMap<z2.a, c3> enumMap, int i10, Boolean bool, String str) {
        EnumMap<z2.a, c3> enumMap2 = new EnumMap<>((Class<z2.a>) z2.a.class);
        this.f37237e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f37233a = i10;
        this.f37234b = f();
        this.f37235c = bool;
        this.f37236d = str;
    }
}
