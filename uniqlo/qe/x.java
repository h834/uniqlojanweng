package qe;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.p002firebaseauthapi.zzx;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final ib.a f28450a = new ib.a("JSONParser", new String[0]);

    public static ArrayList a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object obj = jSONArray.get(i10);
            if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = c((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    @NonNull
    public static Map<String, Object> b(String str) {
        byte[] decode;
        com.google.android.gms.common.internal.r.f(str);
        List<String> zza = zzx.zza('.').zza((CharSequence) str);
        int size = zza.size();
        ib.a aVar = f28450a;
        if (size < 2) {
            aVar.c(a0.a.k("Invalid idToken ", str), new Object[0]);
            return new HashMap();
        }
        String str2 = zza.get(1);
        try {
            if (str2 == null) {
                decode = null;
            } else {
                decode = Base64.decode(str2, 11);
            }
            w.b d5 = d(new String(decode, Utf8Charset.NAME));
            if (d5 == null) {
                return new HashMap();
            }
            return d5;
        } catch (UnsupportedEncodingException e10) {
            aVar.b(e10, "Unable to decode token", new Object[0]);
            return new HashMap();
        }
    }

    public static w.b c(JSONObject jSONObject) {
        w.b bVar = new w.b();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = c((JSONObject) obj);
            }
            bVar.put(next, obj);
        }
        return bVar;
    }

    public static w.b d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject == JSONObject.NULL) {
                return null;
            }
            return c(jSONObject);
        } catch (Exception e10) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new zzzh(e10);
        }
    }
}
