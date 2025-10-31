package pe;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class z extends gb.a {

    @NonNull
    public static final Parcelable.Creator<z> CREATOR = new l0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27458a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27459b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f27460c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f27461d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f27462e;

    public z(String str, String str2, boolean z10, boolean z11) {
        Uri parse;
        this.f27458a = str;
        this.f27459b = str2;
        this.f27460c = z10;
        this.f27461d = z11;
        if (TextUtils.isEmpty(str2)) {
            parse = null;
        } else {
            parse = Uri.parse(str2);
        }
        this.f27462e = parse;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f27458a, false);
        gb.b.m(parcel, 3, this.f27459b, false);
        gb.b.a(parcel, 4, this.f27460c);
        gb.b.a(parcel, 5, this.f27461d);
        gb.b.s(r10, parcel);
    }
}
