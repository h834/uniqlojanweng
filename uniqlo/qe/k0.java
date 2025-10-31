package qe;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f28400a;

    /* renamed from: b, reason: collision with root package name */
    public final ib.a f28401b;

    public k0(Context context, String str) {
        com.google.android.gms.common.internal.r.j(context);
        com.google.android.gms.common.internal.r.f(str);
        this.f28400a = context.getApplicationContext().getSharedPreferences(String.format("com.google.firebase.auth.api.Store.%s", str), 0);
        this.f28401b = new ib.a("StorageHelpers", new String[0]);
    }

    public final g a(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        gb.c cVar;
        h a10;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z10 = jSONObject.getBoolean("anonymous");
            String str = "2";
            String string3 = jSONObject.getString("version");
            if (string3 != null) {
                str = string3;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(i1.X(jSONArray3.getString(i10)));
            }
            g gVar = new g(fe.f.e(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                gVar.e0(zzagl.zzb(string));
            }
            if (!z10) {
                gVar.f28369p = Boolean.FALSE;
            }
            gVar.f28368i = str;
            if (jSONObject.has("userMetadata") && (a10 = h.a(jSONObject.getJSONObject("userMetadata"))) != null) {
                gVar.f28370q = a10;
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i11));
                    String optString = jSONObject2.optString("factorIdKey");
                    if ("phone".equals(optString)) {
                        cVar = pe.t.Z(jSONObject2);
                    } else if (Objects.equals(optString, "totp")) {
                        cVar = pe.w.Z(jSONObject2);
                    } else {
                        cVar = null;
                    }
                    arrayList2.add(cVar);
                }
                gVar.i0(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    arrayList3.add(pe.f0.Y(new JSONObject(jSONArray.getString(i12))));
                }
                gVar.g0(arrayList3);
            }
            return gVar;
        } catch (zzzh e10) {
            e = e10;
            Log.wtf(this.f28401b.f16976a, e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e11) {
            e = e11;
            Log.wtf(this.f28401b.f16976a, e);
            return null;
        } catch (IllegalArgumentException e12) {
            e = e12;
            Log.wtf(this.f28401b.f16976a, e);
            return null;
        } catch (JSONException e13) {
            e = e13;
            Log.wtf(this.f28401b.f16976a, e);
            return null;
        }
    }
}
