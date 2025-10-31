package fe;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.u;
import java.util.Arrays;
import mb.j;

/* compiled from: FirebaseOptions.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f13794a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13795b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13796c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13797d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13798e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13799f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13800g;

    public h(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        r.l("ApplicationId must be set.", !j.b(str));
        this.f13795b = str;
        this.f13794a = str2;
        this.f13796c = str3;
        this.f13797d = str4;
        this.f13798e = str5;
        this.f13799f = str6;
        this.f13800g = str7;
    }

    public static h a(@NonNull Context context) {
        u uVar = new u(context);
        String a10 = uVar.a("google_app_id");
        if (TextUtils.isEmpty(a10)) {
            return null;
        }
        return new h(a10, uVar.a("google_api_key"), uVar.a("firebase_database_url"), uVar.a("ga_trackingId"), uVar.a("gcm_defaultSenderId"), uVar.a("google_storage_bucket"), uVar.a("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!p.a(this.f13795b, hVar.f13795b) || !p.a(this.f13794a, hVar.f13794a) || !p.a(this.f13796c, hVar.f13796c) || !p.a(this.f13797d, hVar.f13797d) || !p.a(this.f13798e, hVar.f13798e) || !p.a(this.f13799f, hVar.f13799f) || !p.a(this.f13800g, hVar.f13800g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13795b, this.f13794a, this.f13796c, this.f13797d, this.f13798e, this.f13799f, this.f13800g});
    }

    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f13795b, "applicationId");
        aVar.a(this.f13794a, "apiKey");
        aVar.a(this.f13796c, "databaseUrl");
        aVar.a(this.f13798e, "gcmSenderId");
        aVar.a(this.f13799f, "storageBucket");
        aVar.a(this.f13800g, "projectId");
        return aVar.toString();
    }
}
