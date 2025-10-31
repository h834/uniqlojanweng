package ua;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f32474a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32475b;

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f32476c;

    /* renamed from: d, reason: collision with root package name */
    public final Account f32477d;

    public b(int i10, int i11, String str, Account account) {
        this.f32474a = i10;
        this.f32475b = i11;
        this.f32476c = str;
        if (account == null && !TextUtils.isEmpty(str)) {
            this.f32477d = new Account(str, "com.google");
        } else {
            this.f32477d = account;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f32474a);
        gb.b.g(parcel, 2, this.f32475b);
        gb.b.m(parcel, 3, this.f32476c, false);
        gb.b.l(parcel, 4, this.f32477d, i10, false);
        gb.b.s(r10, parcel);
    }
}
