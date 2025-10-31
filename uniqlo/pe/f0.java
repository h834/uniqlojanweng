package pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import com.google.android.gms.internal.p002firebaseauthapi.zzao;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class f0 extends gb.a {
    public static final Parcelable.Creator<f0> CREATOR = new e0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27405a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27406b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27407c;

    public f0(String str, String str2, String str3) {
        this.f27405a = str;
        this.f27406b = str2;
        this.f27407c = str3;
    }

    public static zzal<f0> X(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            zzao zzg = zzal.zzg();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                zzg.zza(new f0(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName")));
            }
            return zzg.zza();
        }
        return zzal.zza(new ArrayList());
    }

    public static final f0 Y(JSONObject jSONObject) {
        return new f0(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27405a, false);
        gb.b.m(parcel, 2, this.f27406b, false);
        gb.b.m(parcel, 3, this.f27407c, false);
        gb.b.s(r10, parcel);
    }
}
