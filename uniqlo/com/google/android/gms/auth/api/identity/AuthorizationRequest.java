package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import java.util.Arrays;
import java.util.List;
import za.n;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public class AuthorizationRequest extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new n();

    /* renamed from: a, reason: collision with root package name */
    public final List f8419a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8420b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8421c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8422d;

    /* renamed from: e, reason: collision with root package name */
    public final Account f8423e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8424f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8425i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f8426p;

    public AuthorizationRequest(List list, String str, boolean z10, boolean z11, Account account, String str2, String str3, boolean z12) {
        boolean z13;
        if (list != null && !list.isEmpty()) {
            z13 = true;
        } else {
            z13 = false;
        }
        r.a("requestedScopes cannot be null or empty", z13);
        this.f8419a = list;
        this.f8420b = str;
        this.f8421c = z10;
        this.f8422d = z11;
        this.f8423e = account;
        this.f8424f = str2;
        this.f8425i = str3;
        this.f8426p = z12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = this.f8419a;
        if (list.size() != authorizationRequest.f8419a.size() || !list.containsAll(authorizationRequest.f8419a) || this.f8421c != authorizationRequest.f8421c || this.f8426p != authorizationRequest.f8426p || this.f8422d != authorizationRequest.f8422d || !p.a(this.f8420b, authorizationRequest.f8420b) || !p.a(this.f8423e, authorizationRequest.f8423e) || !p.a(this.f8424f, authorizationRequest.f8424f) || !p.a(this.f8425i, authorizationRequest.f8425i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8419a, this.f8420b, Boolean.valueOf(this.f8421c), Boolean.valueOf(this.f8426p), Boolean.valueOf(this.f8422d), this.f8423e, this.f8424f, this.f8425i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.q(parcel, 1, this.f8419a, false);
        b.m(parcel, 2, this.f8420b, false);
        b.a(parcel, 3, this.f8421c);
        b.a(parcel, 4, this.f8422d);
        b.l(parcel, 5, this.f8423e, i10, false);
        b.m(parcel, 6, this.f8424f, false);
        b.m(parcel, 7, this.f8425i, false);
        b.a(parcel, 8, this.f8426p);
        b.s(r10, parcel);
    }
}
