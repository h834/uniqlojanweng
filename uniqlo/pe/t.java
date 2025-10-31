package pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class t extends k {

    @NonNull
    public static final Parcelable.Creator<t> CREATOR = new h0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27446a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27447b;

    /* renamed from: c, reason: collision with root package name */
    public final long f27448c;

    /* renamed from: d, reason: collision with root package name */
    public final String f27449d;

    public t(long j10, @NonNull String str, String str2, @NonNull String str3) {
        com.google.android.gms.common.internal.r.f(str);
        this.f27446a = str;
        this.f27447b = str2;
        this.f27448c = j10;
        com.google.android.gms.common.internal.r.f(str3);
        this.f27449d = str3;
    }

    @NonNull
    public static t Z(@NonNull JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            return new t(jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optString("phoneNumber"));
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
    }

    @Override // pe.k
    @NonNull
    public final String X() {
        return "phone";
    }

    @Override // pe.k
    public final JSONObject Y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f27446a);
            jSONObject.putOpt("displayName", this.f27447b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f27448c));
            jSONObject.putOpt("phoneNumber", this.f27449d);
            return jSONObject;
        } catch (JSONException e10) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new zzzh(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27446a, false);
        gb.b.m(parcel, 2, this.f27447b, false);
        gb.b.j(parcel, 3, this.f27448c);
        gb.b.m(parcel, 4, this.f27449d, false);
        gb.b.s(r10, parcel);
    }
}
