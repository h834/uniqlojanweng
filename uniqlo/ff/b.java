package ff;

import ag.x;
import android.text.TextUtils;
import android.util.Log;
import d2.l;
import java.util.HashMap;
import org.json.JSONObject;
import xe.f0;

/* compiled from: DefaultSettingsSpiCall.java */
/* loaded from: classes2.dex */
public final class b implements j {

    /* renamed from: a, reason: collision with root package name */
    public final String f13801a;

    /* renamed from: b, reason: collision with root package name */
    public final ci.b f13802b;

    public b(String str, ci.b bVar) {
        if (str != null) {
            this.f13802b = bVar;
            this.f13801a = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }

    public static void a(cf.a aVar, i iVar) {
        b(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", iVar.f13823a);
        b(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        b(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "19.2.1");
        b(aVar, "Accept", "application/json");
        b(aVar, "X-CRASHLYTICS-DEVICE-MODEL", iVar.f13824b);
        b(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", iVar.f13825c);
        b(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", iVar.f13826d);
        b(aVar, "X-CRASHLYTICS-INSTALLATION-ID", ((xe.c) ((f0) iVar.f13827e).c()).f35552a);
    }

    public static void b(cf.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.f7383c.put(str, str2);
        }
    }

    public static HashMap c(i iVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", iVar.h);
        hashMap.put("display_version", iVar.f13829g);
        hashMap.put("source", Integer.toString(iVar.f13830i));
        String str = iVar.f13828f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject d(l lVar) {
        boolean z10;
        int i10 = lVar.f11327a;
        String f10 = x.f("Settings response code was: ", i10);
        nd.d dVar = nd.d.f24381w;
        dVar.n(f10);
        if (i10 != 200 && i10 != 201 && i10 != 202 && i10 != 203) {
            z10 = false;
        } else {
            z10 = true;
        }
        String str = this.f13801a;
        if (z10) {
            String str2 = (String) lVar.f11328b;
            try {
                return new JSONObject(str2);
            } catch (Exception e10) {
                dVar.o("Failed to parse settings JSON from " + str, e10);
                dVar.o("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i10 + ") from " + str;
        if (!dVar.b(6)) {
            return null;
        }
        Log.e("FirebaseCrashlytics", str3, null);
        return null;
    }
}
