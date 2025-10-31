package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import cb.c;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f8433a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8434b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8435c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8436d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8437e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f8438f;

    /* renamed from: i, reason: collision with root package name */
    public String f8439i;

    /* renamed from: p, reason: collision with root package name */
    public final long f8440p;

    /* renamed from: q, reason: collision with root package name */
    public final String f8441q;

    /* renamed from: r, reason: collision with root package name */
    public final List f8442r;

    /* renamed from: s, reason: collision with root package name */
    public final String f8443s;

    /* renamed from: t, reason: collision with root package name */
    public final String f8444t;
    public final HashSet u = new HashSet();

    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, ArrayList arrayList, String str7, String str8) {
        this.f8433a = i10;
        this.f8434b = str;
        this.f8435c = str2;
        this.f8436d = str3;
        this.f8437e = str4;
        this.f8438f = uri;
        this.f8439i = str5;
        this.f8440p = j10;
        this.f8441q = str6;
        this.f8442r = arrayList;
        this.f8443s = str7;
        this.f8444t = str8;
    }

    public static GoogleSignInAccount Y(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        Long valueOf = Long.valueOf(parseLong);
        String string = jSONObject.getString("obfuscatedIdentifier");
        long longValue = valueOf.longValue();
        r.f(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, null, longValue, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        } else {
            str7 = null;
        }
        googleSignInAccount.f8439i = str7;
        return googleSignInAccount;
    }

    @NonNull
    public final HashSet X() {
        HashSet hashSet = new HashSet(this.f8442r);
        hashSet.addAll(this.u);
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f8441q.equals(this.f8441q) || !googleSignInAccount.X().equals(X())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f8441q.hashCode() + 527) * 31) + X().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.f8433a);
        b.m(parcel, 2, this.f8434b, false);
        b.m(parcel, 3, this.f8435c, false);
        b.m(parcel, 4, this.f8436d, false);
        b.m(parcel, 5, this.f8437e, false);
        b.l(parcel, 6, this.f8438f, i10, false);
        b.m(parcel, 7, this.f8439i, false);
        b.j(parcel, 8, this.f8440p);
        b.m(parcel, 9, this.f8441q, false);
        b.q(parcel, 10, this.f8442r, false);
        b.m(parcel, 11, this.f8443s, false);
        b.m(parcel, 12, this.f8444t, false);
        b.s(r10, parcel);
    }
}
