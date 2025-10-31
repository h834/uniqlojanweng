package ve;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* loaded from: classes2.dex */
public final class d implements b, we.b {

    /* renamed from: a, reason: collision with root package name */
    public we.a f33382a;

    @NonNull
    public static String c(@NonNull Bundle bundle, @NonNull String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // ve.b
    public final void a(@NonNull Bundle bundle, @NonNull String str) {
        we.a aVar = this.f33382a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + c(bundle, str));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // we.b
    public final void b(we.a aVar) {
        boolean z10;
        this.f33382a = aVar;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }
}
