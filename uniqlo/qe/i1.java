package qe;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p002firebaseauthapi.zzage;
import com.google.android.gms.internal.p002firebaseauthapi.zzagr;
import com.google.android.gms.internal.p002firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class i1 extends gb.a implements pe.y {
    public static final Parcelable.Creator<i1> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f28383a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f28384b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28385c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28386d;

    /* renamed from: e, reason: collision with root package name */
    public final String f28387e;

    /* renamed from: f, reason: collision with root package name */
    public final String f28388f;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f28389i;

    /* renamed from: p, reason: collision with root package name */
    public final String f28390p;

    public i1(zzagr zzagrVar) {
        com.google.android.gms.common.internal.r.j(zzagrVar);
        this.f28383a = zzagrVar.zzd();
        String zzf = zzagrVar.zzf();
        com.google.android.gms.common.internal.r.f(zzf);
        this.f28384b = zzf;
        this.f28385c = zzagrVar.zzb();
        Uri zza = zzagrVar.zza();
        if (zza != null) {
            this.f28386d = zza.toString();
        }
        this.f28387e = zzagrVar.zzc();
        this.f28388f = zzagrVar.zze();
        this.f28389i = false;
        this.f28390p = zzagrVar.zzg();
    }

    public static i1 X(@NonNull String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new i1(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optString("rawUserInfo"), jSONObject.optBoolean("isEmailVerified"));
        } catch (JSONException e10) {
            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
            throw new zzzh(e10);
        }
    }

    @Override // pe.y
    @NonNull
    public final String B() {
        return this.f28384b;
    }

    public final String Y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f28383a);
            jSONObject.putOpt("providerId", this.f28384b);
            jSONObject.putOpt("displayName", this.f28385c);
            jSONObject.putOpt("photoUrl", this.f28386d);
            jSONObject.putOpt("email", this.f28387e);
            jSONObject.putOpt("phoneNumber", this.f28388f);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f28389i));
            jSONObject.putOpt("rawUserInfo", this.f28390p);
            return jSONObject.toString();
        } catch (JSONException e10) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new zzzh(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f28383a, false);
        gb.b.m(parcel, 2, this.f28384b, false);
        gb.b.m(parcel, 3, this.f28385c, false);
        gb.b.m(parcel, 4, this.f28386d, false);
        gb.b.m(parcel, 5, this.f28387e, false);
        gb.b.m(parcel, 6, this.f28388f, false);
        gb.b.a(parcel, 7, this.f28389i);
        gb.b.m(parcel, 8, this.f28390p, false);
        gb.b.s(r10, parcel);
    }

    public i1(zzage zzageVar) {
        com.google.android.gms.common.internal.r.j(zzageVar);
        com.google.android.gms.common.internal.r.f("firebase");
        String zzi = zzageVar.zzi();
        com.google.android.gms.common.internal.r.f(zzi);
        this.f28383a = zzi;
        this.f28384b = "firebase";
        this.f28387e = zzageVar.zzh();
        this.f28385c = zzageVar.zzg();
        Uri zzc = zzageVar.zzc();
        if (zzc != null) {
            this.f28386d = zzc.toString();
        }
        this.f28389i = zzageVar.zzm();
        this.f28390p = null;
        this.f28388f = zzageVar.zzj();
    }

    public i1(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7, boolean z10) {
        this.f28383a = str;
        this.f28384b = str2;
        this.f28387e = str3;
        this.f28388f = str4;
        this.f28385c = str5;
        this.f28386d = str6;
        if (!TextUtils.isEmpty(str6)) {
            Uri.parse(str6);
        }
        this.f28389i = z10;
        this.f28390p = str7;
    }
}
