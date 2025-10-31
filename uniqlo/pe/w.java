package pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p002firebaseauthapi.zzahp;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class w extends k {

    @NonNull
    public static final Parcelable.Creator<w> CREATOR = new j0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27452a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27453b;

    /* renamed from: c, reason: collision with root package name */
    public final long f27454c;

    /* renamed from: d, reason: collision with root package name */
    public final zzahp f27455d;

    public w(String str, String str2, long j10, zzahp zzahpVar) {
        com.google.android.gms.common.internal.r.f(str);
        this.f27452a = str;
        this.f27453b = str2;
        this.f27454c = j10;
        if (zzahpVar != null) {
            this.f27455d = zzahpVar;
            return;
        }
        throw new NullPointerException("totpInfo cannot be null.");
    }

    @NonNull
    public static w Z(@NonNull JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            long optLong = jSONObject.optLong("enrollmentTimestamp");
            if (jSONObject.opt("totpInfo") != null) {
                return new w(jSONObject.optString("uid"), jSONObject.optString("displayName"), optLong, new zzahp());
            }
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
    }

    @Override // pe.k
    @NonNull
    public final String X() {
        return "totp";
    }

    @Override // pe.k
    public final JSONObject Y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f27452a);
            jSONObject.putOpt("displayName", this.f27453b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f27454c));
            jSONObject.putOpt("totpInfo", this.f27455d);
            return jSONObject;
        } catch (JSONException e10) {
            Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
            throw new zzzh(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27452a, false);
        gb.b.m(parcel, 2, this.f27453b, false);
        gb.b.j(parcel, 3, this.f27454c);
        gb.b.l(parcel, 4, this.f27455d, i10, false);
        gb.b.s(r10, parcel);
    }
}
