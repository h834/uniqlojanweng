package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import ya.e;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@Deprecated
/* loaded from: classes.dex */
public final class HintRequest extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<HintRequest> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f8409a;

    /* renamed from: b, reason: collision with root package name */
    public final CredentialPickerConfig f8410b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8411c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8412d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f8413e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8414f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8415i;

    /* renamed from: p, reason: collision with root package name */
    public final String f8416p;

    public HintRequest(int i10, CredentialPickerConfig credentialPickerConfig, boolean z10, boolean z11, String[] strArr, boolean z12, String str, String str2) {
        this.f8409a = i10;
        r.j(credentialPickerConfig);
        this.f8410b = credentialPickerConfig;
        this.f8411c = z10;
        this.f8412d = z11;
        r.j(strArr);
        this.f8413e = strArr;
        if (i10 < 2) {
            this.f8414f = true;
            this.f8415i = null;
            this.f8416p = null;
        } else {
            this.f8414f = z12;
            this.f8415i = str;
            this.f8416p = str2;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.l(parcel, 1, this.f8410b, i10, false);
        b.a(parcel, 2, this.f8411c);
        b.a(parcel, 3, this.f8412d);
        b.n(parcel, 4, this.f8413e, false);
        b.a(parcel, 5, this.f8414f);
        b.m(parcel, 6, this.f8415i, false);
        b.m(parcel, 7, this.f8416p, false);
        b.g(parcel, CloseCodes.NORMAL_CLOSURE, this.f8409a);
        b.s(r10, parcel);
    }
}
