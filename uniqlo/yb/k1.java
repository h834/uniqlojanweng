package yb;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzpn;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f37068a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f37069b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f37070c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f37071d;

    public k1(i1 i1Var, String str) {
        this.f37071d = i1Var;
        com.google.android.gms.common.internal.r.f(str);
        this.f37068a = str;
        if (i1Var.e().v(null, b0.f36804j1)) {
            this.f37069b = new Bundle();
        } else {
            this.f37069b = new Bundle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118 A[Catch: NumberFormatException | JSONException -> 0x0120, NumberFormatException | JSONException -> 0x0120, TRY_LEAVE, TryCatch #1 {NumberFormatException | JSONException -> 0x0120, blocks: (B:13:0x0025, B:31:0x0091, B:31:0x0091, B:34:0x009e, B:34:0x009e, B:36:0x00a4, B:36:0x00a4, B:38:0x00b0, B:38:0x00b0, B:40:0x00c2, B:40:0x00c2, B:42:0x00cb, B:42:0x00cb, B:46:0x00cf, B:46:0x00cf, B:48:0x00d5, B:48:0x00d5, B:50:0x00e1, B:50:0x00e1, B:52:0x00f3, B:52:0x00f3, B:54:0x00fc, B:54:0x00fc, B:58:0x0100, B:58:0x0100, B:60:0x010c, B:60:0x010c, B:62:0x0118, B:62:0x0118, B:64:0x0052, B:67:0x005c, B:70:0x0066, B:73:0x0070, B:76:0x007a), top: B:12:0x0025, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle a() {
        JSONObject jSONObject;
        String string;
        String string2;
        int hashCode;
        char c10;
        Bundle bundle = this.f37070c;
        i1 i1Var = this.f37071d;
        if (bundle == null) {
            String string3 = i1Var.t().getString(this.f37068a, null);
            if (string3 != null) {
                try {
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray(string3);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            jSONObject = jSONArray.getJSONObject(i10);
                            string = jSONObject.getString("n");
                            string2 = jSONObject.getString("t");
                            hashCode = string2.hashCode();
                        } catch (NumberFormatException | JSONException unused) {
                            i1Var.zzj().f37404i.a("Error reading value from SharedPreferences. Value dropped");
                        }
                        if (hashCode != 100) {
                            if (hashCode != 108) {
                                if (hashCode != 115) {
                                    if (hashCode != 3352) {
                                        if (hashCode == 3445 && string2.equals("la")) {
                                            c10 = 4;
                                            if (c10 == 0) {
                                                if (c10 != 1) {
                                                    if (c10 != 2) {
                                                        if (c10 != 3) {
                                                            if (c10 != 4) {
                                                                i1Var.zzj().f37404i.b("Unrecognized persisted bundle type. Type", string2);
                                                            } else if (zzpn.zza() && i1Var.e().v(null, b0.H0)) {
                                                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                                int length = jSONArray2.length();
                                                                long[] jArr = new long[length];
                                                                for (int i11 = 0; i11 < length; i11++) {
                                                                    jArr[i11] = jSONArray2.optLong(i11);
                                                                }
                                                                bundle2.putLongArray(string, jArr);
                                                            }
                                                        } else if (zzpn.zza() && i1Var.e().v(null, b0.H0)) {
                                                            JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                                            int length2 = jSONArray3.length();
                                                            int[] iArr = new int[length2];
                                                            for (int i12 = 0; i12 < length2; i12++) {
                                                                iArr[i12] = jSONArray3.optInt(i12);
                                                            }
                                                            bundle2.putIntArray(string, iArr);
                                                        }
                                                    } else {
                                                        bundle2.putLong(string, Long.parseLong(jSONObject.getString("v")));
                                                    }
                                                } else {
                                                    bundle2.putDouble(string, Double.parseDouble(jSONObject.getString("v")));
                                                }
                                            } else {
                                                bundle2.putString(string, jSONObject.getString("v"));
                                            }
                                        }
                                        c10 = 65535;
                                        if (c10 == 0) {
                                        }
                                    } else {
                                        if (string2.equals("ia")) {
                                            c10 = 3;
                                            if (c10 == 0) {
                                            }
                                        }
                                        c10 = 65535;
                                        if (c10 == 0) {
                                        }
                                    }
                                } else {
                                    if (string2.equals("s")) {
                                        c10 = 0;
                                        if (c10 == 0) {
                                        }
                                    }
                                    c10 = 65535;
                                    if (c10 == 0) {
                                    }
                                }
                            } else {
                                if (string2.equals("l")) {
                                    c10 = 2;
                                    if (c10 == 0) {
                                    }
                                }
                                c10 = 65535;
                                if (c10 == 0) {
                                }
                            }
                        } else {
                            if (string2.equals("d")) {
                                c10 = 1;
                                if (c10 == 0) {
                                }
                            }
                            c10 = 65535;
                            if (c10 == 0) {
                            }
                        }
                    }
                    this.f37070c = bundle2;
                } catch (JSONException unused2) {
                    i1Var.zzj().f37404i.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f37070c == null) {
                this.f37070c = this.f37069b;
            }
        }
        if (i1Var.e().v(null, b0.f36804j1)) {
            Bundle bundle3 = this.f37070c;
            com.google.android.gms.common.internal.r.j(bundle3);
            return new Bundle(bundle3);
        }
        Bundle bundle4 = this.f37070c;
        com.google.android.gms.common.internal.r.j(bundle4);
        return bundle4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Bundle bundle) {
        Bundle bundle2;
        int size;
        Object obj;
        Iterator<String> it;
        JSONObject jSONObject;
        Bundle bundle3 = bundle;
        Object obj2 = null;
        i1 i1Var = this.f37071d;
        if (bundle3 == null) {
            bundle3 = new Bundle();
        } else if (i1Var.e().v(null, b0.f36804j1)) {
            bundle2 = new Bundle(bundle3);
            SharedPreferences.Editor edit = i1Var.t().edit();
            size = bundle2.size();
            String str = this.f37068a;
            if (size != 0) {
                edit.remove(str);
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it2 = bundle2.keySet().iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    Object obj3 = bundle2.get(next);
                    if (obj3 != null) {
                        try {
                            jSONObject = new JSONObject();
                            jSONObject.put("n", next);
                        } catch (JSONException e10) {
                            e = e10;
                            obj = obj2;
                            it = it2;
                        }
                        if (zzpn.zza()) {
                            try {
                                it = it2;
                                try {
                                    obj = null;
                                } catch (JSONException e11) {
                                    e = e11;
                                    obj = null;
                                    i1Var.zzj().f37404i.b("Cannot serialize bundle value to SharedPreferences", e);
                                    it2 = it;
                                    obj2 = obj;
                                }
                            } catch (JSONException e12) {
                                e = e12;
                                it = it2;
                            }
                            try {
                            } catch (JSONException e13) {
                                e = e13;
                                i1Var.zzj().f37404i.b("Cannot serialize bundle value to SharedPreferences", e);
                                it2 = it;
                                obj2 = obj;
                            }
                            if (i1Var.e().v(null, b0.H0)) {
                                if (obj3 instanceof String) {
                                    jSONObject.put("v", String.valueOf(obj3));
                                    jSONObject.put("t", "s");
                                } else if (obj3 instanceof Long) {
                                    jSONObject.put("v", String.valueOf(obj3));
                                    jSONObject.put("t", "l");
                                } else if (obj3 instanceof int[]) {
                                    jSONObject.put("v", Arrays.toString((int[]) obj3));
                                    jSONObject.put("t", "ia");
                                } else if (obj3 instanceof long[]) {
                                    jSONObject.put("v", Arrays.toString((long[]) obj3));
                                    jSONObject.put("t", "la");
                                } else if (obj3 instanceof Double) {
                                    jSONObject.put("v", String.valueOf(obj3));
                                    jSONObject.put("t", "d");
                                } else {
                                    i1Var.zzj().f37404i.b("Cannot serialize bundle value to SharedPreferences. Type", obj3.getClass());
                                    it2 = it;
                                    obj2 = obj;
                                }
                                jSONArray.put(jSONObject);
                                it2 = it;
                                obj2 = obj;
                            }
                        } else {
                            it = it2;
                            obj = null;
                        }
                        jSONObject.put("v", String.valueOf(obj3));
                        if (obj3 instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj3 instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj3 instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            i1Var.zzj().f37404i.b("Cannot serialize bundle value to SharedPreferences. Type", obj3.getClass());
                            it2 = it;
                            obj2 = obj;
                        }
                        jSONArray.put(jSONObject);
                        it2 = it;
                        obj2 = obj;
                    }
                }
                edit.putString(str, jSONArray.toString());
            }
            edit.apply();
            this.f37070c = bundle2;
        }
        bundle2 = bundle3;
        SharedPreferences.Editor edit2 = i1Var.t().edit();
        size = bundle2.size();
        String str2 = this.f37068a;
        if (size != 0) {
        }
        edit2.apply();
        this.f37070c = bundle2;
    }
}
