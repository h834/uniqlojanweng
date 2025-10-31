package ch;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import eh.b;
import eh.c;
import eh.d;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RolloutsStateFactory.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final bh.b f7431a;

    /* renamed from: b, reason: collision with root package name */
    public final bh.b f7432b;

    public a(bh.b bVar, bh.b bVar2) {
        this.f7431a = bVar;
        this.f7432b = bVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054 A[Catch: JSONException -> 0x00ae, TRY_ENTER, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00ae, blocks: (B:5:0x0013, B:7:0x002a, B:8:0x003c, B:13:0x0054, B:22:0x0068, B:24:0x0071, B:26:0x007b, B:28:0x007f, B:30:0x0096, B:31:0x009d, B:34:0x009e, B:35:0x00a5, B:37:0x00a6, B:38:0x00ad), top: B:4:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[Catch: JSONException -> 0x00ae, TryCatch #2 {JSONException -> 0x00ae, blocks: (B:5:0x0013, B:7:0x002a, B:8:0x003c, B:13:0x0054, B:22:0x0068, B:24:0x0071, B:26:0x007b, B:28:0x007f, B:30:0x0096, B:31:0x009d, B:34:0x009e, B:35:0x00a5, B:37:0x00a6, B:38:0x00ad), top: B:4:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[SYNTHETIC] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c a(@NonNull bh.c cVar) {
        String string;
        long j10 = cVar.f6787f;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        while (true) {
            JSONArray jSONArray = cVar.f6788g;
            if (i10 < jSONArray.length()) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    String string2 = jSONObject.getString("rolloutId");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                    if (jSONArray2.length() > 1) {
                        Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2));
                    }
                    String optString = jSONArray2.optString(0, "");
                    bh.c c10 = this.f7431a.c();
                    String str = null;
                    if (c10 != null) {
                        try {
                            string = c10.f6783b.getString(optString);
                        } catch (JSONException unused) {
                        }
                        if (string == null) {
                            bh.c c11 = this.f7432b.c();
                            if (c11 != null) {
                                try {
                                    str = c11.f6783b.getString(optString);
                                } catch (JSONException unused2) {
                                }
                            }
                            if (str == null) {
                                string = "";
                            } else {
                                string = str;
                            }
                        }
                        int i11 = d.f12968a;
                        b.a aVar = new b.a();
                        if (string2 == null) {
                            aVar.f12961a = string2;
                            String string3 = jSONObject.getString("variantId");
                            if (string3 != null) {
                                aVar.f12962b = string3;
                                if (optString != null) {
                                    aVar.f12963c = optString;
                                    aVar.f12964d = string;
                                    aVar.f12965e = j10;
                                    aVar.f12966f = (byte) (aVar.f12966f | 1);
                                    hashSet.add(aVar.a());
                                    i10++;
                                } else {
                                    throw new NullPointerException("Null parameterKey");
                                }
                            } else {
                                throw new NullPointerException("Null variantId");
                            }
                        } else {
                            throw new NullPointerException("Null rolloutId");
                        }
                    }
                    string = null;
                    if (string == null) {
                    }
                    int i112 = d.f12968a;
                    b.a aVar2 = new b.a();
                    if (string2 == null) {
                    }
                } catch (JSONException e10) {
                    throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e10);
                }
            } else {
                return new c(hashSet);
            }
        }
    }
}
