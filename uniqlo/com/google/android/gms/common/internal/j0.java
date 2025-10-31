package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class j0 extends gb.a {
    public static final Parcelable.Creator<j0> CREATOR = new k0();

    /* renamed from: a, reason: collision with root package name */
    public final int f8745a;

    /* renamed from: b, reason: collision with root package name */
    public final Account f8746b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8747c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f8748d;

    public j0(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f8745a = i10;
        this.f8746b = account;
        this.f8747c = i11;
        this.f8748d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8745a);
        gb.b.l(parcel, 2, this.f8746b, i10, false);
        gb.b.g(parcel, 3, this.f8747c);
        gb.b.l(parcel, 4, this.f8748d, i10, false);
        gb.b.s(r10, parcel);
    }
}
