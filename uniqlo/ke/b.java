package ke;

import ac.g;
import android.os.Bundle;
import xd.n0;
import xd.t;
import xd.x;
import yb.d3;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final x<String> f20837a;

    /* renamed from: b, reason: collision with root package name */
    public static final n0 f20838b;

    /* renamed from: c, reason: collision with root package name */
    public static final n0 f20839c;

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f20840d;

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f20841e;

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f20842f;

    static {
        int i10 = x.f35528c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f20837a = x.q(15, objArr);
        t.b bVar = t.f35504b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        g.d(7, objArr2);
        f20838b = t.p(7, objArr2);
        Object[] objArr3 = {"auto", "app", "am"};
        g.d(3, objArr3);
        f20839c = t.p(3, objArr3);
        f20840d = t.x("_r", "_dbg");
        t.a aVar = new t.a();
        String[] strArr = d3.f36903a;
        g.d(15, strArr);
        aVar.c(aVar.f35496b + 15);
        System.arraycopy(strArr, 0, aVar.f35495a, aVar.f35496b, 15);
        aVar.f35496b += 15;
        String[] strArr2 = d3.f36904b;
        g.d(15, strArr2);
        aVar.c(aVar.f35496b + 15);
        System.arraycopy(strArr2, 0, aVar.f35495a, aVar.f35496b, 15);
        aVar.f35496b += 15;
        f20841e = aVar.e();
        f20842f = t.x("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(Bundle bundle, String str) {
        if (f20838b.contains(str)) {
            return false;
        }
        if (bundle != null) {
            n0 n0Var = f20840d;
            int i10 = n0Var.f35470d;
            int i11 = 0;
            while (i11 < i10) {
                Object obj = n0Var.get(i11);
                i11++;
                if (bundle.containsKey((String) obj)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean b(String str, String str2) {
        if (!"_ce1".equals(str2) && !"_ce2".equals(str2)) {
            if ("_ln".equals(str2)) {
                if (str.equals("fcm") || str.equals("fiam")) {
                    return true;
                }
                return false;
            }
            if (f20841e.contains(str2)) {
                return false;
            }
            n0 n0Var = f20842f;
            int i10 = n0Var.f35470d;
            int i11 = 0;
            while (i11 < i10) {
                Object obj = n0Var.get(i11);
                i11++;
                if (str2.matches((String) obj)) {
                    return false;
                }
            }
            return true;
        }
        if (str.equals("fcm") || str.equals("frc")) {
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2, Bundle bundle) {
        char c10;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!d(str) || bundle == null) {
            return false;
        }
        n0 n0Var = f20840d;
        int i10 = n0Var.f35470d;
        int i11 = 0;
        while (i11 < i10) {
            Object obj = n0Var.get(i11);
            i11++;
            if (bundle.containsKey((String) obj)) {
                return false;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode != 101200) {
            if (hashCode != 101230) {
                if (hashCode == 3142703 && str.equals("fiam")) {
                    c10 = 2;
                }
                c10 = 65535;
            } else {
                if (str.equals("fdl")) {
                    c10 = 1;
                }
                c10 = 65535;
            }
        } else {
            if (str.equals("fcm")) {
                c10 = 0;
            }
            c10 = 65535;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    return false;
                }
                bundle.putString("_cis", "fiam_integration");
                return true;
            }
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        bundle.putString("_cis", "fcm_integration");
        return true;
    }

    public static boolean d(String str) {
        if (!f20839c.contains(str)) {
            return true;
        }
        return false;
    }
}
