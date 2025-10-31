package ub;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.fido.u2f.api.common.a f32484a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32485b;

    /* renamed from: c, reason: collision with root package name */
    public final String f32486c;

    public a(@NonNull com.google.android.gms.fido.u2f.api.common.a aVar, @NonNull String str, @NonNull String str2) {
        r.j(aVar);
        this.f32484a = aVar;
        this.f32486c = str;
        this.f32485b = str2;
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f32486c;
        if (str == null) {
            if (aVar.f32486c != null) {
                return false;
            }
        } else if (!str.equals(aVar.f32486c)) {
            return false;
        }
        if (!this.f32484a.equals(aVar.f32484a)) {
            return false;
        }
        String str2 = aVar.f32485b;
        String str3 = this.f32485b;
        if (str3 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str3.equals(str2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f32486c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode2 = this.f32484a.hashCode() + ((hashCode + 31) * 31);
        String str2 = this.f32485b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return (hashCode2 * 31) + i10;
    }

    @NonNull
    public final String toString() {
        com.google.android.gms.fido.u2f.api.common.a aVar = this.f32484a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(aVar.f8871b, 11));
            ProtocolVersion protocolVersion = aVar.f8872c;
            if (protocolVersion != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", protocolVersion.toString());
            }
            List list = aVar.f8873d;
            if (list != null) {
                jSONObject.put("transports", list.toString());
            }
            String str = this.f32486c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.f32485b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 2, this.f32484a, i10, false);
        gb.b.m(parcel, 3, this.f32486c, false);
        gb.b.m(parcel, 4, this.f32485b, false);
        gb.b.s(r10, parcel);
    }
}
