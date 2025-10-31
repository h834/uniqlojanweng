package pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class o extends c implements Cloneable {

    @NonNull
    public static final Parcelable.Creator<o> CREATOR = new g0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27412a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27413b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27414c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f27415d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27416e;

    public o(String str, String str2, String str3, String str4, boolean z10) {
        boolean z11;
        if ((!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) || (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4))) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.gms.common.internal.r.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", z11);
        this.f27412a = str;
        this.f27413b = str2;
        this.f27414c = str3;
        this.f27415d = z10;
        this.f27416e = str4;
    }

    @Override // pe.c
    @NonNull
    public final String X() {
        return "phone";
    }

    @Override // pe.c
    @NonNull
    public final c Y() {
        return (o) clone();
    }

    @NonNull
    public final Object clone() {
        return new o(this.f27412a, this.f27413b, this.f27414c, this.f27416e, this.f27415d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27412a, false);
        gb.b.m(parcel, 2, this.f27413b, false);
        gb.b.m(parcel, 4, this.f27414c, false);
        gb.b.a(parcel, 5, this.f27415d);
        gb.b.m(parcel, 6, this.f27416e, false);
        gb.b.s(r10, parcel);
    }
}
