package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import ya.f;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@Deprecated
/* loaded from: classes.dex */
public final class IdToken extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<IdToken> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f8417a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f8418b;

    public IdToken(@NonNull String str, @NonNull String str2) {
        r.a("account type string cannot be null or empty", !TextUtils.isEmpty(str));
        r.a("id token string cannot be null or empty", !TextUtils.isEmpty(str2));
        this.f8417a = str;
        this.f8418b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdToken)) {
            return false;
        }
        IdToken idToken = (IdToken) obj;
        if (p.a(this.f8417a, idToken.f8417a) && p.a(this.f8418b, idToken.f8418b)) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.m(parcel, 1, this.f8417a, false);
        b.m(parcel, 2, this.f8418b, false);
        b.s(r10, parcel);
    }
}
