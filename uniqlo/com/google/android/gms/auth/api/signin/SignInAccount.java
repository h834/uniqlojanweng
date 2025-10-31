package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import cb.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public class SignInAccount extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public final String f8468a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f8469b;

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f8470c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f8469b = googleSignInAccount;
        r.g("8.3 and 8.4 SDKs require non-null email", str);
        this.f8468a = str;
        r.g("8.3 and 8.4 SDKs require non-null userId", str2);
        this.f8470c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.m(parcel, 4, this.f8468a, false);
        b.l(parcel, 7, this.f8469b, i10, false);
        b.m(parcel, 8, this.f8470c, false);
        b.s(r10, parcel);
    }
}
