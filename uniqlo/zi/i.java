package zi;

import okhttp3.MediaType;
import org.json.JSONObject;
import zi.n;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class i {
    public static final MediaType h;

    /* renamed from: a, reason: collision with root package name */
    public final String f38437a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38438b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38439c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38440d;

    /* renamed from: e, reason: collision with root package name */
    public final String f38441e;

    /* renamed from: f, reason: collision with root package name */
    public final String f38442f;

    /* renamed from: g, reason: collision with root package name */
    public final j f38443g;

    static {
        MediaType.f26047d.getClass();
        h = MediaType.Companion.b("application/json; charset=utf-8");
    }

    public i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, n.a aVar) {
        this.f38437a = str3;
        this.f38438b = str4;
        this.f38439c = str5;
        this.f38440d = str6;
        this.f38441e = str7;
        this.f38442f = str8;
        this.f38443g = aVar;
    }

    public static String a(i iVar, JSONObject jSONObject, String str) {
        iVar.getClass();
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }
}
